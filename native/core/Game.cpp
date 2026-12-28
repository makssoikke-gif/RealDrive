#include "core/Game.h"

#include <algorithm>

namespace realdrive {
bool Game::initialize() {
    elapsedSeconds_ = 0.0;
    initialized_ = true;
    return true;
}

void Game::update(float deltaSeconds) {
    if (!initialized_) return;
    const float safeDelta = std::clamp(deltaSeconds, 0.0f, 0.05f);
    elapsedSeconds_ += static_cast<double>(safeDelta);
}

void Game::shutdown() {
    initialized_ = false;
    elapsedSeconds_ = 0.0;
}
} // namespace realdrive
