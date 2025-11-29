package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class RenditionKey implements Comparable<RenditionKey> {
    public static final int q0 = 0;
    public static final int r0 = 1;
    public static final int s0 = 2;
    public final int o0;
    public final int p0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Type {
    }

    public RenditionKey(int i, int i2) {
        this.o0 = i;
        this.p0 = i2;
    }

    /* renamed from: a */
    public int compareTo(@NonNull RenditionKey renditionKey) {
        int i = this.o0 - renditionKey.o0;
        return i == 0 ? this.p0 - renditionKey.p0 : i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RenditionKey.class != obj.getClass()) {
            return false;
        }
        RenditionKey renditionKey = (RenditionKey) obj;
        return this.o0 == renditionKey.o0 && this.p0 == renditionKey.p0;
    }

    public int hashCode() {
        return (this.o0 * 31) + this.p0;
    }

    public String toString() {
        return this.o0 + "." + this.p0;
    }
}
