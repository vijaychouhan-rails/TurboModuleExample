import type { TurboModule } from 'react-native';
import { TurboModuleRegistry } from 'react-native';

export interface Spec extends TurboModule {
  scanDevices(): Promise<{ name: string; address: string }[]>;
}

export default TurboModuleRegistry.getEnforcing<Spec>('NativeBluetooth');
