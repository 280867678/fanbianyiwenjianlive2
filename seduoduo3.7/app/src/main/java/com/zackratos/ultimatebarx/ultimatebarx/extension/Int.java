package com.zackratos.ultimatebarx.ultimatebarx.extension;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.extension.IntKt */
/* loaded from: classes2.dex */
public final class Int {
    /* renamed from: a */
    public static final int m6155a(int i, int i2) {
        return m6154a(i, 0, i2);
    }

    /* renamed from: a */
    public static final int m6154a(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* renamed from: b */
    public static final boolean m6153b(int i, int i2) {
        return i != m6155a(i, i2);
    }
}
