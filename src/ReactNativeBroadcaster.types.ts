export interface ReactNativeBroadcasterModuleType {
  registerBroadcaster(
    filterName: string,
    actionNames: string,
    eventName: string,
    category?: string
  ): number;

  unregisterBroadcaster(index: number): void;

  sendBroadcast(
    actionName: string,
    putExtra: string,
    value: string,
    category?: string
  ): void;
}
