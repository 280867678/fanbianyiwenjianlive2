package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import java.io.File;

/* renamed from: com.google.android.exoplayer2.upstream.cache.e */
/* loaded from: classes4.dex */
public class C6761e implements Comparable<C6761e> {

    /* renamed from: a */
    public final String f22267a;

    /* renamed from: b */
    public final long f22268b;

    /* renamed from: c */
    public final long f22269c;

    /* renamed from: d */
    public final boolean f22270d;
    @AbstractC0209ag

    /* renamed from: e */
    public final File f22271e;

    /* renamed from: f */
    public final long f22272f;

    public C6761e(String str, long j, long j2) {
        this(str, j, j2, C6011c.f17743b, null);
    }

    public C6761e(String str, long j, long j2, long j3, @AbstractC0209ag File file) {
        this.f22267a = str;
        this.f22268b = j;
        this.f22269c = j2;
        this.f22270d = file != null;
        this.f22271e = file;
        this.f22272f = j3;
    }

    /* renamed from: a */
    public boolean m48034a() {
        return this.f22269c == -1;
    }

    /* renamed from: b */
    public boolean m48032b() {
        return !this.f22270d;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC0208af C6761e eVar) {
        if (!this.f22267a.equals(eVar.f22267a)) {
            return this.f22267a.compareTo(eVar.f22267a);
        }
        long j = this.f22268b - eVar.f22268b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }
}
