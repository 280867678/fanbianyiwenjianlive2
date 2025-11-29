package com.google.android.exoplayer2.source.hls.p320v;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.AbstractC4321j;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;

/* renamed from: com.google.android.exoplayer2.source.hls.v.k */
/* loaded from: classes.dex */
public interface AbstractC4361k {

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC4362a {
        /* renamed from: a */
        AbstractC4361k mo11755a(AbstractC4321j abstractC4321j, AbstractC4509e0 abstractC4509e0, AbstractC4360j abstractC4360j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4363b {
        /* renamed from: a */
        void mo11754a();

        /* renamed from: f */
        boolean mo11753f(Uri uri, long j);
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$c */
    /* loaded from: classes.dex */
    public static final class C4364c extends IOException {

        /* renamed from: a */
        public final Uri f16501a;

        public C4364c(Uri uri) {
            this.f16501a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$d */
    /* loaded from: classes.dex */
    public static final class C4365d extends IOException {

        /* renamed from: a */
        public final Uri f16502a;

        public C4365d(Uri uri) {
            this.f16502a = uri;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.k$e */
    /* loaded from: classes.dex */
    public interface AbstractC4366e {
        /* renamed from: c */
        void mo11752c(C4349g c4349g);
    }

    /* renamed from: a */
    boolean mo11765a(Uri uri);

    /* renamed from: b */
    void mo11764b(AbstractC4363b abstractC4363b);

    /* renamed from: c */
    void mo11763c(Uri uri);

    /* renamed from: d */
    long mo11762d();

    /* renamed from: e */
    C4346f mo11761e();

    /* renamed from: f */
    void mo11760f(Uri uri, AbstractC2222g0.C2223a c2223a, AbstractC4366e abstractC4366e);

    /* renamed from: g */
    void mo11759g();

    /* renamed from: h */
    void mo11758h(Uri uri);

    /* renamed from: i */
    void mo11757i(AbstractC4363b abstractC4363b);

    boolean isLive();

    /* renamed from: j */
    C4349g mo11756j(Uri uri, boolean z);

    void stop();
}
