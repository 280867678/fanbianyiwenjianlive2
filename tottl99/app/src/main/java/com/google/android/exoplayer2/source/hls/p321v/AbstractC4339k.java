package com.google.android.exoplayer2.source.hls.p321v;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.AbstractC4299j;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;

/* renamed from: com.google.android.exoplayer2.source.hls.v.k */
/* loaded from: classes.dex */
public interface AbstractC4339k {

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC4340a {
        /* renamed from: a */
        AbstractC4339k mo15269a(AbstractC4299j abstractC4299j, AbstractC4487e0 abstractC4487e0, AbstractC4338j abstractC4338j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4341b {
        /* renamed from: a */
        void mo15216a();

        /* renamed from: f */
        boolean mo15217f(Uri uri, long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$c */
    /* loaded from: classes.dex */
    public static final class C4342c extends IOException {

        /* renamed from: a */
        public final Uri f16488a;

        public C4342c(Uri uri) {
            this.f16488a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$d */
    /* loaded from: classes.dex */
    public static final class C4343d extends IOException {

        /* renamed from: a */
        public final Uri f16489a;

        public C4343d(Uri uri) {
            this.f16489a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$e */
    /* loaded from: classes.dex */
    public interface AbstractC4344e {
        /* renamed from: c */
        void mo15175c(C4327g c4327g);
    }

    /* renamed from: a */
    boolean mo15275a(Uri uri);

    /* renamed from: b */
    void mo15276b(AbstractC4341b abstractC4341b);

    /* renamed from: c */
    void mo15277c(Uri uri);

    /* renamed from: d */
    long mo15278d();

    /* renamed from: e */
    C4324f mo15279e();

    /* renamed from: f */
    void mo15280f(Uri uri, AbstractC2204g0.C2205a c2205a, AbstractC4344e abstractC4344e);

    /* renamed from: g */
    void mo15281g();

    /* renamed from: h */
    void mo15282h(Uri uri);

    /* renamed from: i */
    void mo15283i(AbstractC4341b abstractC4341b);

    boolean isLive();

    /* renamed from: j */
    C4327g mo15285j(Uri uri, boolean z);

    void stop();
}
