package com.nativemath

import com.facebook.react.bridge.ReactApplicationContext
import com.nativelocalstorage.NativeMathSpec

class NativeMathModule(reactContext: ReactApplicationContext) : NativeMathSpec(reactContext) {

  override fun getName() = NAME

  override fun square(num: Double): Double {
    return num * num
  }

  companion object {
    const val NAME = "NativeMath"
  }
}
