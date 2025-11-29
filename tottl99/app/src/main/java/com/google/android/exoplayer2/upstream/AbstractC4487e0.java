package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;

/* renamed from: com.google.android.exoplayer2.upstream.e0 */
/* loaded from: classes.dex */
public interface AbstractC4487e0 {

    /* renamed from: com.google.android.exoplayer2.upstream.e0$a */
    /* loaded from: classes.dex */
    public static final class C4488a {

        /* renamed from: a */
        public final C2279w f17343a;

        /* renamed from: b */
        public final C2189a0 f17344b;

        /* renamed from: c */
        public final IOException f17345c;

        /* renamed from: d */
        public final int f17346d;

        public C4488a(C2279w c2279w, C2189a0 c2189a0, IOException iOException, int i) {
            this.f17343a = c2279w;
            this.f17344b = c2189a0;
            this.f17345c = iOException;
            this.f17346d = i;
        }
    }

    /* renamed from: a */
    long mo15717a(C4488a c4488a);

    /* renamed from: b */
    void mo15718b(long j);

    /* renamed from: c */
    long mo15719c(C4488a c4488a);

    /* renamed from: d */
    int mo15720d(int i);
}
