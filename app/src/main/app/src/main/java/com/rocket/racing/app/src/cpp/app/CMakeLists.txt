cmake_minimum_required(VERSION 3.10.2)
project("rocket_engine_native")

add_library(
    rocket_engine_native
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

find_library(
    gles-lib
    GLESv3
)

target_link_libraries(
    rocket_engine_native
    ${log-lib}
    ${gles-lib}
)
