package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import java.io.File;

/* loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* renamed from: a */
    public final String f19350a;

    /* renamed from: b */
    public final long f19351b;

    /* renamed from: c */
    public final long f19352c;

    /* renamed from: d */
    public final boolean f19353d;
    @Nullable

    /* renamed from: e */
    public final File f19354e;

    /* renamed from: f */
    public final long f19355f;

    public CacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        this.f19350a = str;
        this.f19351b = j;
        this.f19352c = j2;
        this.f19353d = file != null;
        this.f19354e = file;
        this.f19355f = j3;
    }

    /* renamed from: a */
    public boolean m25861a() {
        return !this.f19353d;
    }

    /* renamed from: c */
    public boolean m25859c() {
        return this.f19352c == -1;
    }

    public String toString() {
        long j = this.f19351b;
        long j2 = this.f19352c;
        StringBuilder sb = new StringBuilder(44);
        sb.append("[");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: a */
    public int compareTo(CacheSpan cacheSpan) {
        if (!this.f19350a.equals(cacheSpan.f19350a)) {
            return this.f19350a.compareTo(cacheSpan.f19350a);
        }
        int i = ((this.f19351b - cacheSpan.f19351b) > 0L ? 1 : ((this.f19351b - cacheSpan.f19351b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }
}
