import { registerWebModule, NativeModule } from 'expo';

import { ReactNativeBroadcasterModuleEvents } from './ReactNativeBroadcaster.types';

class ReactNativeBroadcasterModule extends NativeModule<ReactNativeBroadcasterModuleEvents> {
  PI = Math.PI;
  async setValueAsync(value: string): Promise<void> {
    this.emit('onChange', { value });
  }
  hello() {
    return 'Hello world! 👋';
  }
}

export default registerWebModule(ReactNativeBroadcasterModule, 'ReactNativeBroadcasterModule');
