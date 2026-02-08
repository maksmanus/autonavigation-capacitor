export interface AutoNavigationPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
