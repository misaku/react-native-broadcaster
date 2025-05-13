import { NativeModule, requireNativeModule } from 'expo';

import { ReactNativeBroadcasterModuleEvents } from './ReactNativeBroadcaster.types';

declare class ReactNativeBroadcasterModule extends NativeModule<ReactNativeBroadcasterModuleEvents> {
  PI: number;
  hello(): string;
  setValueAsync(value: string): Promise<void>;
}

// This call loads the native module object from the JSI.
export default requireNativeModule<ReactNativeBroadcasterModule>('ReactNativeBroadcaster');
