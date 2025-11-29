package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ns */
/* loaded from: classes5.dex */
public class C1687ns {
    public static final <T> AbstractC1615ls<T> OooO00o(EnumC1724os osVar, AbstractC1618lv<? extends T> lvVar) {
        C1907tw.OooO0o0(osVar, "mode");
        C1907tw.OooO0o0(lvVar, "initializer");
        int i = C1651ms.OooO00o[osVar.ordinal()];
        if (i == 1) {
            return new C1939us(lvVar, null, 2, null);
        }
        if (i == 2) {
            return new C1903ts(lvVar);
        }
        if (i == 3) {
            return new C1224at(lvVar);
        }
        throw new C1760ps();
    }

    public static final <T> AbstractC1615ls<T> OooO0O0(AbstractC1618lv<? extends T> lvVar) {
        C1907tw.OooO0o0(lvVar, "initializer");
        return new C1939us(lvVar, null, 2, null);
    }
}
