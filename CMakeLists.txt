cmake_minimum_required(VERSION 3.22.1)
project(RealDrive LANGUAGES C CXX)

set(CMAKE_CXX_STANDARD 20)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CXX_EXTENSIONS OFF)
set(CMAKE_POSITION_INDEPENDENT_CODE ON)

add_library(realdrive SHARED
    native/core/Game.cpp
    android/app/src/main/cpp/jni_bridge.cpp
)

target_include_directories(realdrive PRIVATE native)
target_compile_definitions(realdrive PRIVATE REALDRIVE_ANDROID=1)
target_compile_options(realdrive PRIVATE -Wall -Wextra -Wpedantic)

find_library(log-lib log)
find_library(android-lib android)
target_link_libraries(realdrive PRIVATE ${log-lib} ${android-lib})
