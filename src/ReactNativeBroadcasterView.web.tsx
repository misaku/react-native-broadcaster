import * as React from 'react';

import { ReactNativeBroadcasterViewProps } from './ReactNativeBroadcaster.types';

export default function ReactNativeBroadcasterView(props: ReactNativeBroadcasterViewProps) {
  return (
    <div>
      <iframe
        style={{ flex: 1 }}
        src={props.url}
        onLoad={() => props.onLoad({ nativeEvent: { url: props.url } })}
      />
    </div>
  );
}
