import { WebPlugin } from '@capacitor/core';

import type { AutoNavigationPlugin } from './definitions';

export class AutoNavigationWeb extends WebPlugin implements AutoNavigationPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
