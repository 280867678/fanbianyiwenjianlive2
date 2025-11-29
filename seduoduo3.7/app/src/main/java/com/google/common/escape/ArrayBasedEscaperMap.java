package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class ArrayBasedEscaperMap {

    /* renamed from: a */
    public static final char[][] f25680a = (char[][]) Array.newInstance(char.class, 0, 0);

    /* renamed from: b */
    public final char[][] f25681b;

    public ArrayBasedEscaperMap(char[][] cArr) {
        this.f25681b = cArr;
    }

    /* renamed from: a */
    public static ArrayBasedEscaperMap m17517a(Map<Character, String> map) {
        return new ArrayBasedEscaperMap(m17516b(map));
    }

    @VisibleForTesting
    /* renamed from: b */
    public static char[][] m17516b(Map<Character, String> map) {
        Preconditions.m19035a(map);
        if (map.isEmpty()) {
            return f25680a;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1];
        for (Character ch : map.keySet()) {
            char charValue = ch.charValue();
            cArr[charValue] = map.get(Character.valueOf(charValue)).toCharArray();
        }
        return cArr;
    }

    /* renamed from: a */
    public char[][] m17518a() {
        return this.f25681b;
    }
}
