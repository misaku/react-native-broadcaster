package expo.modules.broadcaster

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.util.Log
import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

class ReactNativeBroadcasterModule : Module() {
    private var receiverList: ArrayList<BroadcastReceiver> = ArrayList()

    override fun definition() = ModuleDefinition {
        Name("ReactNativeBroadcaster")

        Events("onBroadcastReceived")

        Function("registerBroadcaster") { filterName: String, actionNames: String, eventName: String, category: String ->
            val filter = IntentFilter(filterName).apply {
                addCategory(Intent.CATEGORY_DEFAULT)
                if (category.isNotEmpty()) addCategory(category)
            }

            val receiver = object : BroadcastReceiver() {
                override fun onReceive(context: Context?, intent: Intent?) {
                    Log.d("BroadcasterModule", "Broadcast recebido: ${intent?.action}")
                    if (intent?.action == filterName) {
                        try {
                            val map = mutableMapOf<String, Any?>()
                            for (actionName in actionNames.split(";")) {
                                map[actionName] = intent.getStringExtra(actionName)
                            }

                            sendEvent("onBroadcastReceived", map)
                        } catch (e: Exception) {
                            Log.e("BroadcasterModule", "Erro ao emitir evento: ${e.message}")
                        }
                    }
                }
            }

            appContext.reactContext?.let { context ->
                registerSafeReceiver(context, receiver, filter)
            }

            receiverList.add(receiver)
            receiverList.indexOf(receiver)
        }

        Function("unregisterBroadcaster") { index: Int ->
            if (index in receiverList.indices) {
                appContext.reactContext?.unregisterReceiver(receiverList[index])
                receiverList.removeAt(index)
            }
            true
        }

        Function("sendBroadcast") { actionName: String, putExtra: String, value: String, category: String ->
            val intent = Intent(actionName).apply {
                addCategory(Intent.CATEGORY_DEFAULT)
                if (category.isNotEmpty()) addCategory(category)
                putExtra(putExtra, value)
            }
            Log.d("BroadcasterModule", "Enviando broadcast com ação: $actionName e valor: $value")
            appContext.reactContext?.sendBroadcast(intent)
            true
        }
    }

    private fun registerSafeReceiver(context: Context, receiver: BroadcastReceiver, filter: IntentFilter) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            context.registerReceiver(receiver, filter)
        }
    }
}
