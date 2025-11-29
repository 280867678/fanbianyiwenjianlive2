package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.y */
/* loaded from: classes.dex */
public final class RendererConfiguration {

    /* renamed from: a */
    public static final RendererConfiguration f18669a = new RendererConfiguration(0);

    /* renamed from: b */
    public final int f18670b;

    public RendererConfiguration(int i) {
        this.f18670b = i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f18670b == ((RendererConfiguration) obj).f18670b;
    }

    public int hashCode() {
        return this.f18670b;
    }
}
