import React, { use, useEffect, useState } from 'react';
import {
  SafeAreaView,
  StyleSheet,
  Text,
  TextInput,
  Button,
  View,
  Alert,
} from 'react-native';

import NativeLocalStorage from './specs/NativeLocalStorage';
import NativeMath from './specs/NativeMath';
import NativeCalculator from './specs/NativeCalculator';
import NativeBluetooth from './specs/NativeBluetooth';

const EMPTY = '<empty>';

function App(): React.JSX.Element {
  const [value, setValue] = React.useState<string | null>(null);
  const [devices, setDevices] = useState<{ name: string; address: string }[]>(
    [],
  );

  const [editingValue, setEditingValue] = React.useState<string | null>(null);

  React.useEffect(() => {
    const storedValue = NativeLocalStorage?.getItem('myKey');
    setValue(storedValue ?? '');
  }, []);

  function saveValue() {
    NativeLocalStorage?.setItem(editingValue ?? EMPTY, 'myKey');
    setValue(editingValue);
  }

  function clearAll() {
    NativeLocalStorage?.clear();
    setValue('');
  }

  function deleteValue() {
    NativeLocalStorage?.removeItem('myKey');
    setValue('');
  }

  const scan = async () => {
    try {
      const list = await NativeBluetooth.scanDevices();
      setDevices(list);
    } catch (e) {
      Alert.alert(
        'Error',
        'Failed to scan Bluetooth devices. Please check your permissions.',
      );
      console.error(e);
    }
  };

  const number = 7;
  const squared = NativeMath.square(number);

  const subtract = NativeCalculator.subtract(10, 4);
  const multiply = NativeCalculator.multiply(6, 7);

  useEffect(() => {
    NativeCalculator.add(50, 30)
      .then(result => {
        console.log('Addition Result:', result);
      })
      .catch(error => {
        console.error('Error in addition:', error);
      });
  }, []);

  return (
    <View style={{ flex: 1, justifyContent: 'center', alignItems: 'center' }}>
      <Text>
        Square of {number} is {squared}
      </Text>
      <Text>Subs {subtract}</Text>
      <Text>Mult {multiply}</Text>

      <Button title="Scan Bluetooth Devices" onPress={scan} />
      {devices.map(d => (
        <View key={d.address} style={{ marginTop: 10 }}>
          <Text>
            {d.name} ({d.address})
          </Text>
          {/* <Button title="Connect" onPress={() => connect(d.address)} /> */}
        </View>
      ))}
    </View>
  );

  // return (
  //   <SafeAreaView style={{ flex: 1 }}>
  //     <Text style={styles.text}>
  //       Current stored value is: {value ?? 'No Value'}
  //     </Text>
  //     <TextInput
  //       placeholder="Enter the text you want to store"
  //       style={styles.textInput}
  //       onChangeText={setEditingValue}
  //     />
  //     <Button title="Save" onPress={saveValue} />
  //     <Button title="Delete" onPress={deleteValue} />
  //     <Button title="Clear" onPress={clearAll} />

  //   </SafeAreaView>
  // );
}

const styles = StyleSheet.create({
  text: {
    margin: 10,
    fontSize: 20,
  },
  textInput: {
    margin: 10,
    height: 40,
    borderColor: 'black',
    borderWidth: 1,
    paddingLeft: 5,
    paddingRight: 5,
    borderRadius: 5,
  },
});

export default App;
