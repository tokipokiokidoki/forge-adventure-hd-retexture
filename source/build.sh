#!/bin/sh
# build.sh <game jar> <work dir> <out jar>
set -e; J="$1"; T="$2"; O="$3"; A="$(cd "$(dirname "$0")" && pwd)"; [ -d "/c/Program Files/Java/jdk-17/bin" ] && PATH="/c/Program Files/Java/jdk-17/bin:$PATH"; A="$(cygpath -m "$A" 2>/dev/null || echo "$A")"
mkdir -p "$T/w" "$T/c" "$T/t" "$T/j/patch" "$T/j/hdpack"; X="--add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED"
javac $X -d "$T/t" "$A/build-tool/Weave.java"; java $X -cp "$T/t" Weave "$J" "$T/w"
javac --release 17 -cp "$T/w;$J" -d "$T/c" "$A"/hdpack/*.java "$A/com/badlogic/gdx/graphics/glutils/FileTextureData.java"
G=com/badlogic/gdx/graphics; cp "$T/w/$G/Pixmap.class" "$T/j/patch/Pixmap.bin"; cp "$T/w/$G/GLTexture.class" "$T/j/patch/GLTexture.bin"; cp "$T/c/$G/glutils/FileTextureData.class" "$T/j/patch/glutils_FileTextureData.bin"; cp "$T"/c/hdpack/*.class "$T/j/hdpack/"
printf 'Premain-Class: hdpack.Agent\n' > "$T/mf.txt"; jar cfm "$O" "$T/mf.txt" -C "$T/j" .
