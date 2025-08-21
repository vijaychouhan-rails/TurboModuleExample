package com.turbobluetooth

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.Context
import android.util.Log
import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.WritableArray
import com.facebook.react.bridge.WritableMap
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import java.util.concurrent.Executors

import com.nativelocalstorage.NativeBluetoothSpec

class NativeBluetoothModule(reactContext: ReactApplicationContext) :
    NativeBluetoothSpec(reactContext) {

    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private val executor = Executors.newSingleThreadExecutor()

    // override fun getName() = "Bluetooth"
    override fun getName() = NAME


    // Scan nearby devices
    override fun scanDevices(promise: Promise) {
        if (bluetoothAdapter == null) {
            promise.reject("NO_BLUETOOTH", "Device does not support Bluetooth")
            return
        }
        if (!bluetoothAdapter.isEnabled) {
            promise.reject("BLUETOOTH_DISABLED", "Bluetooth is disabled")
            return
        }

        executor.execute {
            val pairedDevices: Set<BluetoothDevice> = bluetoothAdapter.bondedDevices
            // val deviceList = com.facebook.react.bridge.Arguments.createArray()

            for (device in pairedDevices) {
                Log.d("NativeBluetooth", "Paired Device -> Name: ${device.name}, Address: ${device.address}")
            }

            val deviceList = Arguments.createArray()
            
            // val deviceList = pairedDevices.map {
            //     mapOf(
            //         "name" to (it.name ?: "Unknown"),
            //         "address" to it.address
            //     )
            // }
            for (device in pairedDevices) {
                val map = Arguments.createMap()
                map.putString("name", device.name ?: "Unknown")
                map.putString("address", device.address)
                deviceList.pushMap(map)
            }

            promise.resolve(deviceList)
        }
    }

    // Connect to a device
    // override fun connectToDevice(address: String, promise: Promise) {
    //     val device = bluetoothAdapter?.getRemoteDevice(address)
    //     if (device == null) {
    //         promise.reject("DEVICE_NOT_FOUND", "No device with this address")
    //         return
    //     }

    //     executor.execute {
    //         try {
    //             val socket = device.createRfcommSocketToServiceRecord(java.util.UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"))
    //             bluetoothAdapter.cancelDiscovery()
    //             socket.connect()  // blocking call
    //             socket.close()
    //             promise.resolve(true)
    //         } catch (e: Exception) {
    //             promise.reject("CONNECT_ERROR", e.message, e)
    //         }
    //     }
    // }

    companion object {
        const val NAME = "NativeBluetooth"
    }
}
