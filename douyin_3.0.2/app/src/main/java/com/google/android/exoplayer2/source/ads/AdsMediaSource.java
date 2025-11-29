package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.CompositeMediaSource;
import com.google.android.exoplayer2.source.DeferredMediaPeriod;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.C2367a> {

    /* renamed from: a */
    private static final String f15904a = "AdsMediaSource";

    /* renamed from: b */
    private final MediaSource f15905b;

    /* renamed from: c */
    private final AbstractC2294d f15906c;

    /* renamed from: d */
    private final AdsLoader f15907d;

    /* renamed from: e */
    private final ViewGroup f15908e;
    @Nullable

    /* renamed from: f */
    private final Handler f15909f;
    @Nullable

    /* renamed from: g */
    private final AbstractC2293c f15910g;

    /* renamed from: h */
    private final Handler f15911h;

    /* renamed from: i */
    private final Map<MediaSource, List<DeferredMediaPeriod>> f15912i;

    /* renamed from: j */
    private final Timeline.C2079a f15913j;

    /* renamed from: k */
    private C2288b f15914k;

    /* renamed from: l */
    private Timeline f15915l;

    /* renamed from: m */
    private Object f15916m;

    /* renamed from: n */
    private AdPlaybackState f15917n;

    /* renamed from: o */
    private MediaSource[][] f15918o;

    /* renamed from: p */
    private long[][] f15919p;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$c */
    /* loaded from: classes.dex */
    public interface AbstractC2293c {
        /* renamed from: a */
        void m22106a();

        /* renamed from: a */
        void m22105a(IOException iOException);

        /* renamed from: a */
        void m22104a(RuntimeException runtimeException);

        /* renamed from: b */
        void m22103b();
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$d */
    /* loaded from: classes.dex */
    public interface AbstractC2294d {
        /* renamed from: a */
        int[] mo21494a();

        /* renamed from: b */
        MediaSource mo21484b(Uri uri);
    }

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

        private AdLoadException(int i, Exception exc) {
            super(exc);
            this.type = i;
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            Assertions.m20400b(this.type == 3);
            return (RuntimeException) getCause();
        }
    }

    public AdsMediaSource(MediaSource sVar, DataSource.AbstractC2486a aVar, AdsLoader aVar2, ViewGroup viewGroup) {
        this(sVar, new ExtractorMediaSource.C2363c(aVar), aVar2, viewGroup, (Handler) null, (AbstractC2293c) null);
    }

    public AdsMediaSource(MediaSource sVar, AbstractC2294d dVar, AdsLoader aVar, ViewGroup viewGroup) {
        this(sVar, dVar, aVar, viewGroup, (Handler) null, (AbstractC2293c) null);
    }

    @Deprecated
    public AdsMediaSource(MediaSource sVar, DataSource.AbstractC2486a aVar, AdsLoader aVar2, ViewGroup viewGroup, @Nullable Handler handler, @Nullable AbstractC2293c cVar) {
        this(sVar, new ExtractorMediaSource.C2363c(aVar), aVar2, viewGroup, handler, cVar);
    }

    @Deprecated
    public AdsMediaSource(MediaSource sVar, AbstractC2294d dVar, AdsLoader aVar, ViewGroup viewGroup, @Nullable Handler handler, @Nullable AbstractC2293c cVar) {
        this.f15905b = sVar;
        this.f15906c = dVar;
        this.f15907d = aVar;
        this.f15908e = viewGroup;
        this.f15909f = handler;
        this.f15910g = cVar;
        this.f15911h = new Handler(Looper.getMainLooper());
        this.f15912i = new HashMap();
        this.f15913j = new Timeline.C2079a();
        this.f15918o = new MediaSource[0];
        this.f15919p = new long[0];
        aVar.m22099a(dVar.mo21494a());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(final ExoPlayer hVar, boolean z) {
        super.mo21505a(hVar, z);
        Assertions.m20402a(z);
        final C2288b bVar = new C2288b();
        this.f15914k = bVar;
        m21849a((AdsMediaSource) new MediaSource.C2367a(0), this.f15905b);
        this.f15911h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.1
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f15907d.m22100a(hVar, bVar, AdsMediaSource.this.f15908e);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        if (this.f15917n.f15895g <= 0 || !aVar.m21547a()) {
            DeferredMediaPeriod kVar = new DeferredMediaPeriod(this.f15905b, aVar, bVar);
            kVar.m21620f();
            return kVar;
        }
        int i = aVar.f16664b;
        int i2 = aVar.f16665c;
        Uri uri = this.f15917n.f15897i[i].f15901b[i2];
        if (this.f15918o[i].length <= i2) {
            MediaSource b = this.f15906c.mo21484b(uri);
            MediaSource[][] sVarArr = this.f15918o;
            int length = sVarArr[i].length;
            if (i2 >= length) {
                int i3 = i2 + 1;
                sVarArr[i] = (MediaSource[]) Arrays.copyOf(sVarArr[i], i3);
                long[][] jArr = this.f15919p;
                jArr[i] = Arrays.copyOf(jArr[i], i3);
                Arrays.fill(this.f15919p[i], length, i3, (long) C2061C.f13111b);
            }
            this.f15918o[i][i2] = b;
            this.f15912i.put(b, new ArrayList());
            m21849a((AdsMediaSource) aVar, b);
        }
        MediaSource sVar = this.f15918o[i][i2];
        DeferredMediaPeriod kVar2 = new DeferredMediaPeriod(sVar, new MediaSource.C2367a(0, aVar.f16666d), bVar);
        kVar2.m21623a(new C2286a(uri, i, i2));
        List<DeferredMediaPeriod> list = this.f15912i.get(sVar);
        if (list == null) {
            kVar2.m21620f();
        } else {
            list.add(kVar2);
        }
        return kVar2;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        DeferredMediaPeriod kVar = (DeferredMediaPeriod) rVar;
        List<DeferredMediaPeriod> list = this.f15912i.get(kVar.f16567a);
        if (list != null) {
            list.remove(kVar);
        }
        kVar.m21619g();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        super.mo21506a();
        this.f15914k.m22107c();
        this.f15914k = null;
        this.f15912i.clear();
        this.f15915l = null;
        this.f15916m = null;
        this.f15917n = null;
        this.f15918o = new MediaSource[0];
        this.f15919p = new long[0];
        this.f15911h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.2
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f15907d.m22102a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21564a(MediaSource.C2367a aVar, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (aVar.m21547a()) {
            m22118a(sVar, aVar.f16664b, aVar.f16665c, acVar);
        } else {
            m22117b(acVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.C2367a mo21828a(MediaSource.C2367a aVar, MediaSource.C2367a aVar2) {
        return aVar.m21547a() ? aVar : aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22124a(AdPlaybackState adPlaybackState) {
        if (this.f15917n == null) {
            this.f15918o = new MediaSource[adPlaybackState.f15895g];
            Arrays.fill(this.f15918o, new MediaSource[0]);
            this.f15919p = new long[adPlaybackState.f15895g];
            Arrays.fill(this.f15919p, new long[0]);
        }
        this.f15917n = adPlaybackState;
        m22114c();
    }

    /* renamed from: b */
    private void m22117b(Timeline acVar, Object obj) {
        this.f15915l = acVar;
        this.f15916m = obj;
        m22114c();
    }

    /* renamed from: a */
    private void m22118a(MediaSource sVar, int i, int i2, Timeline acVar) {
        boolean z = true;
        if (acVar.mo21556c() != 1) {
            z = false;
        }
        Assertions.m20402a(z);
        this.f15919p[i][i2] = acVar.m23664a(0, this.f15913j).m23651b();
        if (this.f15912i.containsKey(sVar)) {
            List<DeferredMediaPeriod> list = this.f15912i.get(sVar);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).m21620f();
            }
            this.f15912i.remove(sVar);
        }
        m22114c();
    }

    /* renamed from: c */
    private void m22114c() {
        AdPlaybackState adPlaybackState = this.f15917n;
        if (adPlaybackState != null && this.f15915l != null) {
            this.f15917n = adPlaybackState.m22141a(this.f15919p);
            m22092a(this.f15917n.f15895g == 0 ? this.f15915l : new SinglePeriodAdTimeline(this.f15915l, this.f15917n), this.f15916m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$b */
    /* loaded from: classes.dex */
    private final class C2288b implements AdsLoader.AbstractC2295a {

        /* renamed from: b */
        private final Handler f15931b = new Handler();

        /* renamed from: c */
        private volatile boolean f15932c;

        public C2288b() {
        }

        /* renamed from: c */
        public void m22107c() {
            this.f15932c = true;
            this.f15931b.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2295a
        /* renamed from: a */
        public void mo22096a(final AdPlaybackState adPlaybackState) {
            if (!this.f15932c) {
                this.f15931b.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2288b.this.f15932c) {
                            AdsMediaSource.this.m22124a(adPlaybackState);
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2295a
        /* renamed from: a */
        public void mo22097a() {
            if (!this.f15932c && AdsMediaSource.this.f15909f != null && AdsMediaSource.this.f15910g != null) {
                AdsMediaSource.this.f15909f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2288b.this.f15932c) {
                            AdsMediaSource.this.f15910g.m22106a();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2295a
        /* renamed from: b */
        public void mo22094b() {
            if (!this.f15932c && AdsMediaSource.this.f15909f != null && AdsMediaSource.this.f15910g != null) {
                AdsMediaSource.this.f15909f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2288b.this.f15932c) {
                            AdsMediaSource.this.f15910g.m22103b();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2295a
        /* renamed from: a */
        public void mo22095a(final AdLoadException adLoadException, DataSpec dataSpec) {
            if (!this.f15932c) {
                AdsMediaSource.this.m22091a((MediaSource.C2367a) null).m21435a(dataSpec, 6, -1L, 0L, 0L, adLoadException, true);
                if (AdsMediaSource.this.f15909f != null && AdsMediaSource.this.f15910g != null) {
                    AdsMediaSource.this.f15909f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C2288b.this.f15932c) {
                                return;
                            }
                            if (adLoadException.type == 3) {
                                AdsMediaSource.this.f15910g.m22104a(adLoadException.getRuntimeExceptionForUnexpected());
                            } else {
                                AdsMediaSource.this.f15910g.m22105a(adLoadException);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$a */
    /* loaded from: classes.dex */
    private final class C2286a implements DeferredMediaPeriod.AbstractC2353a {

        /* renamed from: b */
        private final Uri f15925b;

        /* renamed from: c */
        private final int f15926c;

        /* renamed from: d */
        private final int f15927d;

        public C2286a(Uri uri, int i, int i2) {
            this.f15925b = uri;
            this.f15926c = i;
            this.f15927d = i2;
        }

        @Override // com.google.android.exoplayer2.source.DeferredMediaPeriod.AbstractC2353a
        /* renamed from: a */
        public void mo21618a(MediaSource.C2367a aVar, final IOException iOException) {
            AdsMediaSource.this.m22091a(aVar).m21435a(new DataSpec(this.f15925b), 6, -1L, 0L, 0L, AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.f15911h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AdsMediaSource.this.f15907d.m22101a(C2286a.this.f15926c, C2286a.this.f15927d, iOException);
                }
            });
        }
    }
}
