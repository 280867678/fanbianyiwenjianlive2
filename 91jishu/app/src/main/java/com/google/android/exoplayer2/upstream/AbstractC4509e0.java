package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;

/* renamed from: com.google.android.exoplayer2.upstream.e0 */
/* loaded from: classes.dex */
public interface AbstractC4509e0 {

    /* renamed from: com.google.android.exoplayer2.upstream.e0$a */
    /* loaded from: classes.dex */
    public static final class C4510a {

        /* renamed from: a */
        public final C2297w f17356a;

        /* renamed from: b */
        public final C2207a0 f17357b;

        /* renamed from: c */
        public final IOException f17358c;

        /* renamed from: d */
        public final int f17359d;

        public C4510a(C2297w c2297w, C2207a0 c2207a0, IOException iOException, int i) {
            this.f17356a = c2297w;
            this.f17357b = c2207a0;
            this.f17358c = iOException;
            this.f17359d = i;
        }
    }

    /* renamed from: a */
    long mo10951a(C4510a c4510a);

    /* renamed from: b */
    void mo10950b(long j);

    /* renamed from: c */
    long mo10949c(C4510a c4510a);

    /* renamed from: d */
    int mo10948d(int i);
}
