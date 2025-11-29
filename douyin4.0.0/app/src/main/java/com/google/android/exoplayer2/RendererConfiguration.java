package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.y */
/* loaded from: classes.dex */
public final class RendererConfiguration {

    /* renamed from: a */
    public static final RendererConfiguration f20695a = new RendererConfiguration(0);

    /* renamed from: b */
    public final int f20696b;

    public RendererConfiguration(int i) {
        this.f20696b = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f20696b == ((RendererConfiguration) obj).f20696b;
    }

    public int hashCode() {
        return this.f20696b;
    }
}
