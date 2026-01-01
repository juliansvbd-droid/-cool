#!/usr/bin/env sh

# Check if distribution URL has been overridden
if [ -n "$GRADLE_DIST" ]; then
  export GRADLE_OPTS="$GRADLE_OPTS -Dgradle.wrapperUserHome=$GRADLE_DIST"
fi

DIR="$(cd "$(dirname "$0")" && pwd)"

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ] ; then
    if [ -x "$JAVA_HOME/jre/sh/java" ] ; then
        JAVACMD="$JAVA_HOME/jre/sh/java"
    else
        JAVACMD="$JAVA_HOME/bin/java"
    fi
    if [ ! -x "$JAVACMD" ] ; then
        echo "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME" >&2
        exit 1
    fi
else
    JAVACMD="java"
    which java >/dev/null 2>&1 || {
        echo "ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH." >&2
        exit 1
    }
fi

CLASSPATH=$DIR/gradle/wrapper/gradle-wrapper.jar

# Download wrapper jar if missing
if [ ! -f "$CLASSPATH" ]; then
    mkdir -p "$DIR/gradle/wrapper"
    WRAPPER_URL="https://services.gradle.org/distributions/gradle-8.6-wrapper.jar"
    if command -v curl >/dev/null 2>&1; then
        curl -fsSL "$WRAPPER_URL" -o "$CLASSPATH" || {
            echo "ERROR: Failed to download gradle wrapper jar" >&2
            exit 1
        }
    elif command -v wget >/dev/null 2>&1; then
        wget -q "$WRAPPER_URL" -O "$CLASSPATH" || {
            echo "ERROR: Failed to download gradle wrapper jar" >&2
            exit 1
        }
    else
        echo "ERROR: Neither curl nor wget is available to download gradle wrapper jar" >&2
        exit 1
    fi
fi

exec "$JAVACMD" -Xmx64m -Xms64m -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
