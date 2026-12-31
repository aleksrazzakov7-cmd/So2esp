cmake_minimum_required(VERSION 3.22.1)
project("so2esp")
add_library("so2esp" SHARED so2esp.cpp)
target_link_libraries("so2esp" log android)
