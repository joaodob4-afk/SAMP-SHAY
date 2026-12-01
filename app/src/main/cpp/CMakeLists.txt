cmake_minimum_required(VERSION 3.22.1)
project(sampshay_native LANGUAGES CXX)

add_library(
    sampshay_native
    SHARED
    native_client.cpp
)

target_compile_features(sampshay_native PRIVATE cxx_std_17)
target_compile_options(sampshay_native PRIVATE -Wall -Wextra -Werror)
