#include <jni.h>
#include <string>
#include <GLES3/gl3.h>
#include <android/log.h>

#define LOG_TAG "RocketEngineC++"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

extern "C" {

JNIEXPORT void JNICALL
Java_com_rocket_racing_NativeBridge_initEngine(JNIEnv *env, jobject thiz) {
    LOGI("Initializing Rocket C++ OpenGL ES 3.0 Engine & PBR Shaders...");
}

JNIEXPORT void JNICALL
Java_com_rocket_racing_NativeBridge_startRaceMode(JNIEnv *env, jobject thiz, jstring mapName) {
    const char *nativeMap = env->GetStringUTFChars(mapName, 0);
    LOGI("Starting Race Track with Unique Routes: %s", nativeMap);
    env->ReleaseStringUTFChars(mapName, nativeMap);
}

JNIEXPORT void JNICALL
Java_com_rocket_racing_NativeBridge_onResumeEngine(JNIEnv *env, jobject thiz) {
    LOGI("Resuming 3D Graphics Render Loop (60/120 FPS)...");
}

JNIEXPORT void JNICALL
Java_com_rocket_racing_NativeBridge_onPauseEngine(JNIEnv *env, jobject thiz) {
    LOGI("Pausing Native Engine.");
}

}
