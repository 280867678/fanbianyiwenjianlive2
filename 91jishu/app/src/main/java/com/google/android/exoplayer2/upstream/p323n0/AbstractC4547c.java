package com.google.android.exoplayer2.upstream.p323n0;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.upstream.n0.c */
/* loaded from: classes.dex */
public interface AbstractC4547c {

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$a */
    /* loaded from: classes.dex */
    public static class C4548a extends IOException {
        public C4548a(String str) {
            super(str);
        }

        public C4548a(String str, Throwable th) {
            super(str, th);
        }

        public C4548a(Throwable th) {
            super(th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC4549b {
        /* renamed from: b */
        void mo11074b(AbstractC4547c abstractC4547c, C4561l c4561l);

        /* renamed from: c */
        void mo11073c(AbstractC4547c abstractC4547c, C4561l c4561l, C4561l c4561l2);

        /* renamed from: d */
        void mo11072d(AbstractC4547c abstractC4547c, C4561l c4561l);
    }

    /* renamed from: a */
    File mo11060a(String str, long j, long j2);

    /* renamed from: b */
    AbstractC4569p mo11059b(String str);

    /* renamed from: c */
    void mo11058c(String str, C4570q c4570q);

    /* renamed from: d */
    void mo11057d(C4561l c4561l);

    /* renamed from: e */
    C4561l mo11056e(String str, long j, long j2);

    /* renamed from: f */
    long mo11055f(String str, long j, long j2);

    /* renamed from: g */
    C4561l mo11054g(String str, long j, long j2);

    /* renamed from: h */
    Set<String> mo11053h();

    /* renamed from: i */
    void mo11052i(File file, long j);

    /* renamed from: j */
    long mo11051j();

    /* renamed from: k */
    void mo11050k(C4561l c4561l);

    /* renamed from: l */
    NavigableSet<C4561l> mo11049l(String str);

    void release();
}
