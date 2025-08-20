package com.nativecalculator

import android.os.Handler
import android.os.Looper

import com.facebook.react.bridge.ReactApplicationContext
import com.nativelocalstorage.NativeCalculatorSpec
import com.facebook.react.bridge.Promise


class NativeCalculatorModule(reactContext: ReactApplicationContext) : NativeCalculatorSpec(reactContext) {

  override fun getName() = NAME

  private val handler = Handler(Looper.getMainLooper()) // used for delay

  override fun add(num1: Double, num2: Double, promise: Promise) {
    handler.postDelayed({
      try {
        val result = num1 + num2
        promise.resolve(result)
      } catch (e: Exception) {
        promise.reject("Error", e)
      }
    }, 5000) // Simulating a delay for demonstration purposes
  }

  override fun subtract(num1: Double, num2: Double): Double {
    return num1 - num2
  }

  override fun multiply(num1: Double, num2: Double): Double {
    return num1 * num2
  }

  companion object {
    const val NAME = "NativeCalculator"
  }
}
