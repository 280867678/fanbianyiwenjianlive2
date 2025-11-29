package com.google.android.exoplayer2.upstream.p324n0;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.upstream.n0.c */
/* loaded from: classes.dex */
public interface AbstractC4525c {

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$a */
    /* loaded from: classes.dex */
    public static class C4526a extends IOException {
        public C4526a(String str) {
            super(str);
        }

        public C4526a(String str, Throwable th) {
            super(str, th);
        }

        public C4526a(Throwable th) {
            super(th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC4527b {
        /* renamed from: b */
        void mo15784b(AbstractC4525c abstractC4525c, C4539l c4539l);

        /* renamed from: c */
        void mo15785c(AbstractC4525c abstractC4525c, C4539l c4539l, C4539l c4539l2);

        /* renamed from: d */
        void mo15786d(AbstractC4525c abstractC4525c, C4539l c4539l);
    }

    /* renamed from: a */
    File mo15771a(String str, long j, long j2);

    /* renamed from: b */
    AbstractC4547p mo15772b(String str);

    /* renamed from: c */
    void mo15773c(String str, C4548q c4548q);

    /* renamed from: d */
    void mo15774d(C4539l c4539l);

    /* renamed from: e */
    C4539l mo15775e(String str, long j, long j2);

    /* renamed from: f */
    long mo15776f(String str, long j, long j2);

    /* renamed from: g */
    C4539l mo15777g(String str, long j, long j2);

    /* renamed from: h */
    Set<String> mo15778h();

    /* renamed from: i */
    void mo15779i(File file, long j);

    /* renamed from: j */
    long mo15780j();

    /* renamed from: k */
    void mo15781k(C4539l c4539l);

    /* renamed from: l */
    NavigableSet<C4539l> mo15782l(String str);

    void release();
}
