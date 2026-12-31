package com.swap.so2

object Native {
    init { System.loadLibrary("so2esp") }
    external fun init(): Boolean
    external fun setEsp(v: Boolean)
    external fun setAim(v: Boolean)
    external fun setSpeed(v: Float)
    external fun getBoxes(): FloatArray
    external fun stop()
}
