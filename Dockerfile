FROM ubuntu:latest
LABEL authors="tyler"

ENTRYPOINT ["top", "-b"]