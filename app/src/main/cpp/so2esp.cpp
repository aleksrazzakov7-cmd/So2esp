extern "C" {
JNIEXPORT jboolean JNICALL Java_com_swap_so2_Native_init(JNIEnv*, jobject);
JNIEXPORT void JNICALL Java_com_swap_so2_Native_setEsp(JNIEnv*, jobject, jboolean);
JNIEXPORT void JNICALL Java_com_swap_so2_Native_setAim(JNIEnv*, jobject, jboolean);
JNIEXPORT void JNICALL Java_com_swap_so2_Native_setSpeed(JNIEnv*, jobject, jfloat);
JNIEXPORT jfloatArray JNICALL Java_com_swap_so2_Native_getBoxes(JNIEnv*, jobject);
JNIEXPORT void JNICALL Java_com_swap_so2_Native_stop(JNIEnv*, jobject);
}
