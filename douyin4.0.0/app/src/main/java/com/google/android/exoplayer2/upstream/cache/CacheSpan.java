package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.cache.d */
/* loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* renamed from: a */
    public final String f20153a;

    /* renamed from: b */
    public final long f20154b;

    /* renamed from: c */
    public final long f20155c;

    /* renamed from: d */
    public final boolean f20156d;
    @Nullable

    /* renamed from: e */
    public final File f20157e;

    /* renamed from: f */
    public final long f20158f;

    public CacheSpan(String str, long j, long j2) {
        this(str, j, j2, C2423C.f15137b, null);
    }

    public CacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        this.f20153a = str;
        this.f20154b = j;
        this.f20155c = j2;
        this.f20156d = file != null;
        this.f20157e = file;
        this.f20158f = j3;
    }

    /* renamed from: a */
    public boolean m23188a() {
        return this.f20155c == -1;
    }

    /* renamed from: b */
    public boolean m23186b() {
        return !this.f20156d;
    }

    /* renamed from: a */
    public int compareTo(@NonNull CacheSpan dVar) {
        if (!this.f20153a.equals(dVar.f20153a)) {
            return this.f20153a.compareTo(dVar.f20153a);
        }
        int i = ((this.f20154b - dVar.f20154b) > 0L ? 1 : ((this.f20154b - dVar.f20154b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }
}
