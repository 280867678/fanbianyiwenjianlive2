package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class RenditionKey implements Comparable<RenditionKey> {

    /* renamed from: a */
    public static final int f16464a = 0;

    /* renamed from: b */
    public static final int f16465b = 1;

    /* renamed from: c */
    public static final int f16466c = 2;

    /* renamed from: d */
    public final int f16467d;

    /* renamed from: e */
    public final int f16468e;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Type {
    }

    public RenditionKey(int i, int i2) {
        this.f16467d = i;
        this.f16468e = i2;
    }

    public String toString() {
        return this.f16467d + "." + this.f16468e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RenditionKey renditionKey = (RenditionKey) obj;
        return this.f16467d == renditionKey.f16467d && this.f16468e == renditionKey.f16468e;
    }

    public int hashCode() {
        return (this.f16467d * 31) + this.f16468e;
    }

    /* renamed from: a */
    public int compareTo(@NonNull RenditionKey renditionKey) {
        int i = this.f16467d - renditionKey.f16467d;
        return i == 0 ? this.f16468e - renditionKey.f16468e : i;
    }
}
