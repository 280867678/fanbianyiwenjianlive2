package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import com.fasterxml.jackson.core.p168io.SerializedString;

/* loaded from: classes4.dex */
public class JsonpCharacterEscapes extends CharacterEscapes {

    /* renamed from: a */
    private static final int[] f13931a = CharacterEscapes.standardAsciiEscapesForJSON();

    /* renamed from: b */
    private static final SerializedString f13932b = new SerializedString("\\u2028");

    /* renamed from: c */
    private static final SerializedString f13933c = new SerializedString("\\u2029");

    /* renamed from: d */
    private static final JsonpCharacterEscapes f13934d = new JsonpCharacterEscapes();
    private static final long serialVersionUID = 1;

    public static JsonpCharacterEscapes instance() {
        return f13934d;
    }

    @Override // com.fasterxml.jackson.core.p168io.CharacterEscapes
    public AbstractC4813i getEscapeSequence(int i) {
        if (i == 8232) {
            return f13932b;
        }
        if (i != 8233) {
            return null;
        }
        return f13933c;
    }

    @Override // com.fasterxml.jackson.core.p168io.CharacterEscapes
    public int[] getEscapeCodesForAscii() {
        return f13931a;
    }
}
