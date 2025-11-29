package com.fasterxml.jackson.core.p168io;

import com.fasterxml.jackson.core.AbstractC4813i;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.io.CharacterEscapes */
/* loaded from: classes3.dex */
public abstract class CharacterEscapes implements Serializable {
    public static final int ESCAPE_CUSTOM = -2;
    public static final int ESCAPE_NONE = 0;
    public static final int ESCAPE_STANDARD = -1;

    public abstract int[] getEscapeCodesForAscii();

    public abstract AbstractC4813i getEscapeSequence(int i);

    public static int[] standardAsciiEscapesForJSON() {
        int[] g = C4814a.m54122g();
        return Arrays.copyOf(g, g.length);
    }
}
