// Reexport the native module. On web, it will be resolved to ReactNativeBroadcasterModule.web.ts
// and on native platforms to ReactNativeBroadcasterModule.ts
export { default } from './ReactNativeBroadcasterModule';
export { default as ReactNativeBroadcasterView } from './ReactNativeBroadcasterView';
export * from  './ReactNativeBroadcaster.types';
