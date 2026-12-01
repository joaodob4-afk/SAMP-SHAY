#include <jni.h>

namespace {

constexpr char kBuildStatus[] =
    "Núcleo C++ próprio carregado. Motor GTA e protocolo SA-MP ainda não integrados.";

}  // namespace

extern "C" JNIEXPORT jstring JNICALL
Java_com_shaysamp_mobile_NativeClientBridge_nativeBuildStatus(
    JNIEnv* env,
    jobject /* thiz */) {
    return env->NewStringUTF(kBuildStatus);
}
