package com.google.android.exoplayer2.source.hls.playlist;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.f */
/* loaded from: classes4.dex */
public final class C6515f implements Comparable<C6515f> {

    /* renamed from: a */
    public static final int f20711a = 0;

    /* renamed from: b */
    public static final int f20712b = 1;

    /* renamed from: c */
    public static final int f20713c = 2;

    /* renamed from: d */
    public final int f20714d;

    /* renamed from: e */
    public final int f20715e;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.f$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6516a {
    }

    public C6515f(int i, int i2) {
        this.f20714d = i;
        this.f20715e = i2;
    }

    public String toString() {
        return this.f20714d + "." + this.f20715e;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6515f fVar = (C6515f) obj;
        return this.f20714d == fVar.f20714d && this.f20715e == fVar.f20715e;
    }

    public int hashCode() {
        return (this.f20714d * 31) + this.f20715e;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C6515f fVar) {
        int i = this.f20714d - fVar.f20714d;
        return i == 0 ? this.f20715e - fVar.f20715e : i;
    }
}
