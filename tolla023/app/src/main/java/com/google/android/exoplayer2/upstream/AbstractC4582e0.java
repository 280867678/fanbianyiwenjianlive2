package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;

/* renamed from: com.google.android.exoplayer2.upstream.e0 */
/* loaded from: classes.dex */
public interface AbstractC4582e0 {

    /* renamed from: com.google.android.exoplayer2.upstream.e0$a */
    /* loaded from: classes.dex */
    public static final class C4583a {

        /* renamed from: a */
        public final C2321w f17529a;

        /* renamed from: b */
        public final C2231a0 f17530b;

        /* renamed from: c */
        public final IOException f17531c;

        /* renamed from: d */
        public final int f17532d;

        public C4583a(C2321w c2321w, C2231a0 c2231a0, IOException iOException, int i) {
            this.f17529a = c2321w;
            this.f17530b = c2231a0;
            this.f17531c = iOException;
            this.f17532d = i;
        }
    }

    /* renamed from: a */
    long mo11861a(C4583a c4583a);

    /* renamed from: b */
    void mo11860b(long j);

    /* renamed from: c */
    long mo11859c(C4583a c4583a);

    /* renamed from: d */
    int mo11858d(int i);
}
