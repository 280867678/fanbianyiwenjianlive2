package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.File;

/* compiled from: CacheSpan.java */
/* loaded from: classes.dex */
public class d implements Comparable<d> {
    public final String o0;
    public final long p0;
    public final long q0;
    public final boolean r0;
    @Nullable
    public final File s0;
    public final long t0;

    public d(String str, long j, long j2) {
        this(str, j, j2, C.f4435b, null);
    }

    public boolean a() {
        return !this.r0;
    }

    public boolean b() {
        return this.q0 == -1;
    }

    public d(String str, long j, long j2, long j3, @Nullable File file) {
        this.o0 = str;
        this.p0 = j;
        this.q0 = j2;
        this.r0 = file != null;
        this.s0 = file;
        this.t0 = j3;
    }

    /* renamed from: a */
    public int compareTo(@NonNull d dVar) {
        if (!this.o0.equals(dVar.o0)) {
            return this.o0.compareTo(dVar.o0);
        }
        int i = ((this.p0 - dVar.p0) > 0L ? 1 : ((this.p0 - dVar.p0) == 0L ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        return i < 0 ? -1 : 1;
    }
}
