package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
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
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.C2729a> {

    /* renamed from: a */
    private static final String f17930a = "AdsMediaSource";

    /* renamed from: b */
    private final MediaSource f17931b;

    /* renamed from: c */
    private final AbstractC2656d f17932c;

    /* renamed from: d */
    private final AdsLoader f17933d;

    /* renamed from: e */
    private final ViewGroup f17934e;
    @Nullable

    /* renamed from: f */
    private final Handler f17935f;
    @Nullable

    /* renamed from: g */
    private final AbstractC2655c f17936g;

    /* renamed from: h */
    private final Handler f17937h;

    /* renamed from: i */
    private final Map<MediaSource, List<DeferredMediaPeriod>> f17938i;

    /* renamed from: j */
    private final Timeline.C2441a f17939j;

    /* renamed from: k */
    private C2650b f17940k;

    /* renamed from: l */
    private Timeline f17941l;

    /* renamed from: m */
    private Object f17942m;

    /* renamed from: n */
    private AdPlaybackState f17943n;

    /* renamed from: o */
    private MediaSource[][] f17944o;

    /* renamed from: p */
    private long[][] f17945p;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$c */
    /* loaded from: classes.dex */
    public interface AbstractC2655c {
        /* renamed from: a */
        void m24691a();

        /* renamed from: a */
        void m24690a(IOException iOException);

        /* renamed from: a */
        void m24689a(RuntimeException runtimeException);

        /* renamed from: b */
        void m24688b();
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$d */
    /* loaded from: classes.dex */
    public interface AbstractC2656d {
        /* renamed from: a */
        int[] mo24079a();

        /* renamed from: b */
        MediaSource mo24069b(Uri uri);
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
            Assertions.m22985b(this.type == 3);
            return (RuntimeException) getCause();
        }
    }

    public AdsMediaSource(MediaSource sVar, DataSource.AbstractC2848a aVar, AdsLoader aVar2, ViewGroup viewGroup) {
        this(sVar, new ExtractorMediaSource.C2725c(aVar), aVar2, viewGroup, (Handler) null, (AbstractC2655c) null);
    }

    public AdsMediaSource(MediaSource sVar, AbstractC2656d dVar, AdsLoader aVar, ViewGroup viewGroup) {
        this(sVar, dVar, aVar, viewGroup, (Handler) null, (AbstractC2655c) null);
    }

    @Deprecated
    public AdsMediaSource(MediaSource sVar, DataSource.AbstractC2848a aVar, AdsLoader aVar2, ViewGroup viewGroup, @Nullable Handler handler, @Nullable AbstractC2655c cVar) {
        this(sVar, new ExtractorMediaSource.C2725c(aVar), aVar2, viewGroup, handler, cVar);
    }

    @Deprecated
    public AdsMediaSource(MediaSource sVar, AbstractC2656d dVar, AdsLoader aVar, ViewGroup viewGroup, @Nullable Handler handler, @Nullable AbstractC2655c cVar) {
        this.f17931b = sVar;
        this.f17932c = dVar;
        this.f17933d = aVar;
        this.f17934e = viewGroup;
        this.f17935f = handler;
        this.f17936g = cVar;
        this.f17937h = new Handler(Looper.getMainLooper());
        this.f17938i = new HashMap();
        this.f17939j = new Timeline.C2441a();
        this.f17944o = new MediaSource[0];
        this.f17945p = new long[0];
        aVar.m24684a(dVar.mo24079a());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24090a(final ExoPlayer hVar, boolean z) {
        super.mo24090a(hVar, z);
        Assertions.m22987a(z);
        final C2650b bVar = new C2650b();
        this.f17940k = bVar;
        m24434a((AdsMediaSource) new MediaSource.C2729a(0), this.f17931b);
        this.f17937h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.1
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f17933d.m24685a(hVar, bVar, AdsMediaSource.this.f17934e);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        if (this.f17943n.f17921g <= 0 || !aVar.m24132a()) {
            DeferredMediaPeriod kVar = new DeferredMediaPeriod(this.f17931b, aVar, bVar);
            kVar.m24205f();
            return kVar;
        }
        int i = aVar.f18690b;
        int i2 = aVar.f18691c;
        Uri uri = this.f17943n.f17923i[i].f17927b[i2];
        if (this.f17944o[i].length <= i2) {
            MediaSource b = this.f17932c.mo24069b(uri);
            MediaSource[][] sVarArr = this.f17944o;
            int length = sVarArr[i].length;
            if (i2 >= length) {
                int i3 = i2 + 1;
                sVarArr[i] = (MediaSource[]) Arrays.copyOf(sVarArr[i], i3);
                long[][] jArr = this.f17945p;
                jArr[i] = Arrays.copyOf(jArr[i], i3);
                Arrays.fill(this.f17945p[i], length, i3, (long) C2423C.f15137b);
            }
            this.f17944o[i][i2] = b;
            this.f17938i.put(b, new ArrayList());
            m24434a((AdsMediaSource) aVar, b);
        }
        MediaSource sVar = this.f17944o[i][i2];
        DeferredMediaPeriod kVar2 = new DeferredMediaPeriod(sVar, new MediaSource.C2729a(0, aVar.f18692d), bVar);
        kVar2.m24208a(new C2648a(uri, i, i2));
        List<DeferredMediaPeriod> list = this.f17938i.get(sVar);
        if (list == null) {
            kVar2.m24205f();
        } else {
            list.add(kVar2);
        }
        return kVar2;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo24089a(MediaPeriod rVar) {
        DeferredMediaPeriod kVar = (DeferredMediaPeriod) rVar;
        List<DeferredMediaPeriod> list = this.f17938i.get(kVar.f18593a);
        if (list != null) {
            list.remove(kVar);
        }
        kVar.m24204g();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo24091a() {
        super.mo24091a();
        this.f17940k.m24692c();
        this.f17940k = null;
        this.f17938i.clear();
        this.f17941l = null;
        this.f17942m = null;
        this.f17943n = null;
        this.f17944o = new MediaSource[0];
        this.f17945p = new long[0];
        this.f17937h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.2
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f17933d.m24687a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24149a(MediaSource.C2729a aVar, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        if (aVar.m24132a()) {
            m24703a(sVar, aVar.f18690b, aVar.f18691c, acVar);
        } else {
            m24702b(acVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.C2729a mo24413a(MediaSource.C2729a aVar, MediaSource.C2729a aVar2) {
        return aVar.m24132a() ? aVar : aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24709a(AdPlaybackState adPlaybackState) {
        if (this.f17943n == null) {
            this.f17944o = new MediaSource[adPlaybackState.f17921g];
            Arrays.fill(this.f17944o, new MediaSource[0]);
            this.f17945p = new long[adPlaybackState.f17921g];
            Arrays.fill(this.f17945p, new long[0]);
        }
        this.f17943n = adPlaybackState;
        m24699c();
    }

    /* renamed from: b */
    private void m24702b(Timeline acVar, Object obj) {
        this.f17941l = acVar;
        this.f17942m = obj;
        m24699c();
    }

    /* renamed from: a */
    private void m24703a(MediaSource sVar, int i, int i2, Timeline acVar) {
        boolean z = true;
        if (acVar.mo24141c() != 1) {
            z = false;
        }
        Assertions.m22987a(z);
        this.f17945p[i][i2] = acVar.m26249a(0, this.f17939j).m26236b();
        if (this.f17938i.containsKey(sVar)) {
            List<DeferredMediaPeriod> list = this.f17938i.get(sVar);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).m24205f();
            }
            this.f17938i.remove(sVar);
        }
        m24699c();
    }

    /* renamed from: c */
    private void m24699c() {
        AdPlaybackState adPlaybackState = this.f17943n;
        if (adPlaybackState != null && this.f17941l != null) {
            this.f17943n = adPlaybackState.m24726a(this.f17945p);
            m24677a(this.f17943n.f17921g == 0 ? this.f17941l : new SinglePeriodAdTimeline(this.f17941l, this.f17943n), this.f17942m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$b */
    /* loaded from: classes.dex */
    private final class C2650b implements AdsLoader.AbstractC2657a {

        /* renamed from: b */
        private final Handler f17957b = new Handler();

        /* renamed from: c */
        private volatile boolean f17958c;

        public C2650b() {
        }

        /* renamed from: c */
        public void m24692c() {
            this.f17958c = true;
            this.f17957b.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2657a
        /* renamed from: a */
        public void mo24681a(final AdPlaybackState adPlaybackState) {
            if (!this.f17958c) {
                this.f17957b.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2650b.this.f17958c) {
                            AdsMediaSource.this.m24709a(adPlaybackState);
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2657a
        /* renamed from: a */
        public void mo24682a() {
            if (!this.f17958c && AdsMediaSource.this.f17935f != null && AdsMediaSource.this.f17936g != null) {
                AdsMediaSource.this.f17935f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2650b.this.f17958c) {
                            AdsMediaSource.this.f17936g.m24691a();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2657a
        /* renamed from: b */
        public void mo24679b() {
            if (!this.f17958c && AdsMediaSource.this.f17935f != null && AdsMediaSource.this.f17936g != null) {
                AdsMediaSource.this.f17935f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2650b.this.f17958c) {
                            AdsMediaSource.this.f17936g.m24688b();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsLoader.AbstractC2657a
        /* renamed from: a */
        public void mo24680a(final AdLoadException adLoadException, DataSpec dataSpec) {
            if (!this.f17958c) {
                AdsMediaSource.this.m24676a((MediaSource.C2729a) null).m24020a(dataSpec, 6, -1L, 0L, 0L, adLoadException, true);
                if (AdsMediaSource.this.f17935f != null && AdsMediaSource.this.f17936g != null) {
                    AdsMediaSource.this.f17935f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C2650b.this.f17958c) {
                                return;
                            }
                            if (adLoadException.type == 3) {
                                AdsMediaSource.this.f17936g.m24689a(adLoadException.getRuntimeExceptionForUnexpected());
                            } else {
                                AdsMediaSource.this.f17936g.m24690a(adLoadException);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$a */
    /* loaded from: classes.dex */
    private final class C2648a implements DeferredMediaPeriod.AbstractC2715a {

        /* renamed from: b */
        private final Uri f17951b;

        /* renamed from: c */
        private final int f17952c;

        /* renamed from: d */
        private final int f17953d;

        public C2648a(Uri uri, int i, int i2) {
            this.f17951b = uri;
            this.f17952c = i;
            this.f17953d = i2;
        }

        @Override // com.google.android.exoplayer2.source.DeferredMediaPeriod.AbstractC2715a
        /* renamed from: a */
        public void mo24203a(MediaSource.C2729a aVar, final IOException iOException) {
            AdsMediaSource.this.m24676a(aVar).m24020a(new DataSpec(this.f17951b), 6, -1L, 0L, 0L, AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.f17937h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AdsMediaSource.this.f17933d.m24686a(C2648a.this.f17952c, C2648a.this.f17953d, iOException);
                }
            });
        }
    }
}
