package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.ads.a;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class AdsMediaSource extends com.google.android.exoplayer2.source.e<s.a> {
    private static final String L0 = "AdsMediaSource";
    @Nullable
    private final Handler A0;
    @Nullable
    private final e B0;
    private final Handler C0;
    private final Map<s, List<k>> D0;
    private final a0.b E0;
    private d F0;
    private a0 G0;
    private Object H0;
    private AdPlaybackState I0;
    private s[][] J0;
    private long[][] K0;
    private final s w0;
    private final f x0;
    private final com.google.android.exoplayer2.source.ads.a y0;
    private final ViewGroup z0;

    /* loaded from: classes.dex */
    public static final class AdLoadException extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Type {
        }

        private AdLoadException(int i, Exception exc) {
            super(exc);
            this.type = i;
        }

        public static AdLoadException createForAd(Exception exc) {
            return new AdLoadException(0, exc);
        }

        public static AdLoadException createForAdGroup(Exception exc, int i) {
            return new AdLoadException(1, new IOException("Failed to load ad group " + i, exc));
        }

        public static AdLoadException createForAllAds(Exception exc) {
            return new AdLoadException(2, exc);
        }

        public static AdLoadException createForUnexpected(RuntimeException runtimeException) {
            return new AdLoadException(3, runtimeException);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            com.google.android.exoplayer2.util.a.b(this.type == 3);
            return (RuntimeException) getCause();
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ g o0;
        final /* synthetic */ d p0;

        a(g gVar, d dVar) {
            this.o0 = gVar;
            this.p0 = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdsMediaSource.this.y0.a(this.o0, this.p0, AdsMediaSource.this.z0);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AdsMediaSource.this.y0.a();
        }
    }

    /* loaded from: classes.dex */
    private final class c implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f5075a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5076b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5077c;

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ IOException o0;

            a(IOException iOException) {
                this.o0 = iOException;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.y0.a(c.this.f5076b, c.this.f5077c, this.o0);
            }
        }

        public c(Uri uri, int i, int i2) {
            this.f5075a = uri;
            this.f5076b = i;
            this.f5077c = i2;
        }

        @Override // com.google.android.exoplayer2.source.k.a
        public void a(s.a aVar, IOException iOException) {
            AdsMediaSource.this.a(aVar).a(new DataSpec(this.f5075a), 6, -1L, 0L, 0L, AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.C0.post(new a(iOException));
        }
    }

    /* loaded from: classes.dex */
    private final class d implements a.AbstractC0195a {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f5079a = new Handler();

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f5080b;

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ AdPlaybackState o0;

            a(AdPlaybackState adPlaybackState) {
                this.o0 = adPlaybackState;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!d.this.f5080b) {
                    AdsMediaSource.this.a(this.o0);
                }
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!d.this.f5080b) {
                    AdsMediaSource.this.B0.a();
                }
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!d.this.f5080b) {
                    AdsMediaSource.this.B0.b();
                }
            }
        }

        /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$d$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0194d implements Runnable {
            final /* synthetic */ AdLoadException o0;

            RunnableC0194d(AdLoadException adLoadException) {
                this.o0 = adLoadException;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f5080b) {
                    return;
                }
                if (this.o0.type == 3) {
                    AdsMediaSource.this.B0.a(this.o0.getRuntimeExceptionForUnexpected());
                } else {
                    AdsMediaSource.this.B0.a(this.o0);
                }
            }
        }

        public d() {
        }

        @Override // com.google.android.exoplayer2.source.ads.a.AbstractC0195a
        public void b() {
            if (!this.f5080b && AdsMediaSource.this.A0 != null && AdsMediaSource.this.B0 != null) {
                AdsMediaSource.this.A0.post(new c());
            }
        }

        public void c() {
            this.f5080b = true;
            this.f5079a.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.a.AbstractC0195a
        public void a(AdPlaybackState adPlaybackState) {
            if (!this.f5080b) {
                this.f5079a.post(new a(adPlaybackState));
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.a.AbstractC0195a
        public void a() {
            if (!this.f5080b && AdsMediaSource.this.A0 != null && AdsMediaSource.this.B0 != null) {
                AdsMediaSource.this.A0.post(new b());
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.a.AbstractC0195a
        public void a(AdLoadException adLoadException, DataSpec dataSpec) {
            if (!this.f5080b) {
                AdsMediaSource.this.a((s.a) null).a(dataSpec, 6, -1L, 0L, 0L, adLoadException, true);
                if (AdsMediaSource.this.A0 != null && AdsMediaSource.this.B0 != null) {
                    AdsMediaSource.this.A0.post(new RunnableC0194d(adLoadException));
                }
            }
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface e {
        void a();

        void a(IOException iOException);

        void a(RuntimeException runtimeException);

        void b();
    }

    /* loaded from: classes.dex */
    public interface f {
        s a(Uri uri);

        int[] a();
    }

    public AdsMediaSource(s sVar, h.a aVar, com.google.android.exoplayer2.source.ads.a aVar2, ViewGroup viewGroup) {
        this(sVar, new o.d(aVar), aVar2, viewGroup, (Handler) null, (e) null);
    }

    private void m() {
        AdPlaybackState adPlaybackState = this.I0;
        if (adPlaybackState != null && this.G0 != null) {
            this.I0 = adPlaybackState.a(this.K0);
            AdPlaybackState adPlaybackState2 = this.I0;
            a(adPlaybackState2.f5067a == 0 ? this.G0 : new com.google.android.exoplayer2.source.ads.b(this.G0, adPlaybackState2), this.H0);
        }
    }

    public AdsMediaSource(s sVar, f fVar, com.google.android.exoplayer2.source.ads.a aVar, ViewGroup viewGroup) {
        this(sVar, fVar, aVar, viewGroup, (Handler) null, (e) null);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void c() {
        super.c();
        this.F0.c();
        this.F0 = null;
        this.D0.clear();
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = new s[0];
        this.K0 = new long[0];
        this.C0.post(new b());
    }

    @Deprecated
    public AdsMediaSource(s sVar, h.a aVar, com.google.android.exoplayer2.source.ads.a aVar2, ViewGroup viewGroup, @Nullable Handler handler, @Nullable e eVar) {
        this(sVar, new o.d(aVar), aVar2, viewGroup, handler, eVar);
    }

    private void b(a0 a0Var, Object obj) {
        this.G0 = a0Var;
        this.H0 = obj;
        m();
    }

    @Deprecated
    public AdsMediaSource(s sVar, f fVar, com.google.android.exoplayer2.source.ads.a aVar, ViewGroup viewGroup, @Nullable Handler handler, @Nullable e eVar) {
        this.w0 = sVar;
        this.x0 = fVar;
        this.y0 = aVar;
        this.z0 = viewGroup;
        this.A0 = handler;
        this.B0 = eVar;
        this.C0 = new Handler(Looper.getMainLooper());
        this.D0 = new HashMap();
        this.E0 = new a0.b();
        this.J0 = new s[0];
        this.K0 = new long[0];
        aVar.a(fVar.a());
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        super.a(gVar, z);
        com.google.android.exoplayer2.util.a.a(z);
        d dVar = new d();
        this.F0 = dVar;
        a((AdsMediaSource) new s.a(0), this.w0);
        this.C0.post(new a(gVar, dVar));
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        if (this.I0.f5067a <= 0 || !aVar.a()) {
            k kVar = new k(this.w0, aVar, bVar);
            kVar.a();
            return kVar;
        }
        int i = aVar.f5282b;
        int i2 = aVar.f5283c;
        Uri uri = this.I0.f5069c[i].f5072b[i2];
        if (this.J0[i].length <= i2) {
            s a2 = this.x0.a(uri);
            s[][] sVarArr = this.J0;
            int length = sVarArr[i].length;
            if (i2 >= length) {
                int i3 = i2 + 1;
                sVarArr[i] = (s[]) Arrays.copyOf(sVarArr[i], i3);
                long[][] jArr = this.K0;
                jArr[i] = Arrays.copyOf(jArr[i], i3);
                Arrays.fill(this.K0[i], length, i3, (long) C.f4435b);
            }
            this.J0[i][i2] = a2;
            this.D0.put(a2, new ArrayList());
            a((AdsMediaSource) aVar, a2);
        }
        s sVar = this.J0[i][i2];
        k kVar2 = new k(sVar, new s.a(0, aVar.f5284d), bVar);
        kVar2.a(new c(uri, i, i2));
        List<k> list = this.D0.get(sVar);
        if (list == null) {
            kVar2.a();
        } else {
            list.add(kVar2);
        }
        return kVar2;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        k kVar = (k) rVar;
        List<k> list = this.D0.get(kVar.o0);
        if (list != null) {
            list.remove(kVar);
        }
        kVar.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(s.a aVar, s sVar, a0 a0Var, @Nullable Object obj) {
        if (aVar.a()) {
            a(sVar, aVar.f5282b, aVar.f5283c, a0Var);
        } else {
            b(a0Var, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public s.a a(s.a aVar, s.a aVar2) {
        return aVar.a() ? aVar : aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdPlaybackState adPlaybackState) {
        if (this.I0 == null) {
            this.J0 = new s[adPlaybackState.f5067a];
            Arrays.fill(this.J0, new s[0]);
            this.K0 = new long[adPlaybackState.f5067a];
            Arrays.fill(this.K0, new long[0]);
        }
        this.I0 = adPlaybackState;
        m();
    }

    private void a(s sVar, int i, int i2, a0 a0Var) {
        boolean z = true;
        if (a0Var.a() != 1) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.a(z);
        this.K0[i][i2] = a0Var.a(0, this.E0).d();
        if (this.D0.containsKey(sVar)) {
            List<k> list = this.D0.get(sVar);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).a();
            }
            this.D0.remove(sVar);
        }
        m();
    }
}
