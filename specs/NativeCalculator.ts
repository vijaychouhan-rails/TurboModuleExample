import type { TurboModule } from 'react-native';
import { TurboModuleRegistry } from 'react-native';

export interface Spec extends TurboModule {
  add(num1: number, num2: number): Promise<number>;
  subtract(num1: number, num2: number): number;
  multiply(num1: number, num2: number): number;
}

export default TurboModuleRegistry.getEnforcing<Spec>('NativeCalculator');
