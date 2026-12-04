#!/bin/sh

for dir in /tmp/.X11-unix /tmp/.ICE-unix; do
    mkdir -p "$dir"
    chown root:wheel "$dir"
    chmod 1777 "$dir"
done
