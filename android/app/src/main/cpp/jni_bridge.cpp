#include <jni.h>
#include <memory>

#include "core/Game.h"

namespace {
std::unique_ptr<realdrive::Game> game;
}

extern "C" JNIEXPORT jboolean JNICALL
Java_com_realdrive_app_GameController_nativeCreate(JNIEnv*, jobject) {
    game = std::make_unique<realdrive::Game>();
    return game->initialize() ? JNI_TRUE : JNI_FALSE;
}

extern "C" JNIEXPORT void JNICALL
Java_com_realdrive_app_GameController_nativeUpdate(JNIEnv*, jobject, jfloat deltaSeconds) {
    if (game) game->update(deltaSeconds);
}

extern "C" JNIEXPORT void JNICALL
Java_com_realdrive_app_GameController_nativeDestroy(JNIEnv*, jobject) {
    if (game) {
        game->shutdown();
        game.reset();
    }
}
