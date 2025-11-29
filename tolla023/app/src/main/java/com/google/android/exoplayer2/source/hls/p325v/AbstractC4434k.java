package com.google.android.exoplayer2.source.hls.p325v;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.AbstractC4394j;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import java.io.IOException;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;

/* renamed from: com.google.android.exoplayer2.source.hls.v.k */
/* loaded from: classes.dex */
public interface AbstractC4434k {

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC4435a {
        /* renamed from: a */
        AbstractC4434k mo12665a(AbstractC4394j abstractC4394j, AbstractC4582e0 abstractC4582e0, AbstractC4433j abstractC4433j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4436b {
        /* renamed from: a */
        void mo12664a();

        /* renamed from: f */
        boolean mo12663f(Uri uri, long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$c */
    /* loaded from: classes.dex */
    public static final class C4437c extends IOException {

        /* renamed from: a */
        public final Uri f16674a;

        public C4437c(Uri uri) {
            this.f16674a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$d */
    /* loaded from: classes.dex */
    public static final class C4438d extends IOException {

        /* renamed from: a */
        public final Uri f16675a;

        public C4438d(Uri uri) {
            this.f16675a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$e */
    /* loaded from: classes.dex */
    public interface AbstractC4439e {
        /* renamed from: c */
        void mo12662c(C4422g c4422g);
    }

    /* renamed from: a */
    boolean mo12675a(Uri uri);

    /* renamed from: b */
    void mo12674b(AbstractC4436b abstractC4436b);

    /* renamed from: c */
    void mo12673c(Uri uri);

    /* renamed from: d */
    long mo12672d();

    /* renamed from: e */
    C4419f mo12671e();

    /* renamed from: f */
    void mo12670f(Uri uri, AbstractC2246g0.C2247a c2247a, AbstractC4439e abstractC4439e);

    /* renamed from: g */
    void mo12669g();

    /* renamed from: h */
    void mo12668h(Uri uri);

    /* renamed from: i */
    void mo12667i(AbstractC4436b abstractC4436b);

    boolean isLive();

    /* renamed from: j */
    C4422g mo12666j(Uri uri, boolean z);

    void stop();
}
