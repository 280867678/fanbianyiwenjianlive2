package com.google.android.exoplayer2.upstream.p328n0;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.upstream.n0.c */
/* loaded from: classes.dex */
public interface AbstractC4620c {

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$a */
    /* loaded from: classes.dex */
    public static class C4621a extends IOException {
        public C4621a(String str) {
            super(str);
        }

        public C4621a(String str, Throwable th) {
            super(str, th);
        }

        public C4621a(Throwable th) {
            super(th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC4622b {
        /* renamed from: b */
        void mo11984b(AbstractC4620c abstractC4620c, C4634l c4634l);

        /* renamed from: c */
        void mo11983c(AbstractC4620c abstractC4620c, C4634l c4634l, C4634l c4634l2);

        /* renamed from: d */
        void mo11982d(AbstractC4620c abstractC4620c, C4634l c4634l);
    }

    /* renamed from: a */
    File mo11970a(String str, long j, long j2);

    /* renamed from: b */
    AbstractC4642p mo11969b(String str);

    /* renamed from: c */
    void mo11968c(String str, C4643q c4643q);

    /* renamed from: d */
    void mo11967d(C4634l c4634l);

    /* renamed from: e */
    C4634l mo11966e(String str, long j, long j2);

    /* renamed from: f */
    long mo11965f(String str, long j, long j2);

    /* renamed from: g */
    C4634l mo11964g(String str, long j, long j2);

    /* renamed from: h */
    Set<String> mo11963h();

    /* renamed from: i */
    void mo11962i(File file, long j);

    /* renamed from: j */
    long mo11961j();

    /* renamed from: k */
    void mo11960k(C4634l c4634l);

    /* renamed from: l */
    NavigableSet<C4634l> mo11959l(String str);

    void release();
}
