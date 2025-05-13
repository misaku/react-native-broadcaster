import { requireNativeView } from 'expo';
import * as React from 'react';

import { ReactNativeBroadcasterViewProps } from './ReactNativeBroadcaster.types';

const NativeView: React.ComponentType<ReactNativeBroadcasterViewProps> =
  requireNativeView('ReactNativeBroadcaster');

export default function ReactNativeBroadcasterView(props: ReactNativeBroadcasterViewProps) {
  return <NativeView {...props} />;
}
