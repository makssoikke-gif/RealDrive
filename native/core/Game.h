#pragma once

namespace realdrive {
class Game final {
public:
    bool initialize();
    void update(float deltaSeconds);
    void shutdown();

private:
    bool initialized_ = false;
    double elapsedSeconds_ = 0.0;
};
} // namespace realdrive
