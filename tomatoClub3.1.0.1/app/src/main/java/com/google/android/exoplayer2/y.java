package com.google.android.exoplayer2;

import android.support.annotation.Nullable;

/* compiled from: RendererConfiguration.java */
/* loaded from: classes.dex */
public final class y {
    public static final y b = new y(0);
    public final int a;

    public y(int i) {
        this.a = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && y.class == obj.getClass() && this.a == ((y) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
