package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ru */
/* loaded from: classes5.dex */
public final class C1833ru implements AbstractC1476hu<Object> {
    public static final C1833ru OooO0Oo = new C1833ru();

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
