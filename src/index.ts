import { registerPlugin } from '@capacitor/core';

import type { AutoNavigationPlugin } from './definitions';

const AutoNavigation = registerPlugin<AutoNavigationPlugin>('AutoNavigation', {
  web: () => import('./web').then((m) => new m.AutoNavigationWeb()),
});

export * from './definitions';
export { AutoNavigation };
