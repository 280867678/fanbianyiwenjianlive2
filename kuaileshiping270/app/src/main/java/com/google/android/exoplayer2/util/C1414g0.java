package com.google.android.exoplayer2.util;

import java.util.Comparator;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1414g0 implements Comparator {
    public static final /* synthetic */ C1414g0 OooO0Oo = new C1414g0();

    private /* synthetic */ C1414g0() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        return compareTo;
    }
}
