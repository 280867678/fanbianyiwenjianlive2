package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.cache.d */
/* loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* renamed from: a */
    public final String f18127a;

    /* renamed from: b */
    public final long f18128b;

    /* renamed from: c */
    public final long f18129c;

    /* renamed from: d */
    public final boolean f18130d;
    @Nullable

    /* renamed from: e */
    public final File f18131e;

    /* renamed from: f */
    public final long f18132f;

    public CacheSpan(String str, long j, long j2) {
        this(str, j, j2, C2061C.f13111b, null);
    }

    public CacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        this.f18127a = str;
        this.f18128b = j;
        this.f18129c = j2;
        this.f18130d = file != null;
        this.f18131e = file;
        this.f18132f = j3;
    }

    /* renamed from: a */
    public boolean m20603a() {
        return this.f18129c == -1;
    }

    /* renamed from: b */
    public boolean m20601b() {
        return !this.f18130d;
    }

    /* renamed from: a */
    public int compareTo(@NonNull CacheSpan dVar) {
        if (!this.f18127a.equals(dVar.f18127a)) {
            return this.f18127a.compareTo(dVar.f18127a);
        }
        int i = ((this.f18128b - dVar.f18128b) > 0L ? 1 : ((this.f18128b - dVar.f18128b) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }
}
