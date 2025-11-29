package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.view.ViewGroup;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.source.AbstractC6461e;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.C6519k;
import com.google.android.exoplayer2.source.C6530o;
import com.google.android.exoplayer2.source.ads.AbstractC6398b;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class AdsMediaSource extends AbstractC6461e<AbstractC6541s.C6542a> {

    /* renamed from: a */
    private static final String f20038a = "AdsMediaSource";

    /* renamed from: b */
    private final AbstractC6541s f20039b;

    /* renamed from: c */
    private final AbstractC6394d f20040c;

    /* renamed from: d */
    private final AbstractC6398b f20041d;

    /* renamed from: e */
    private final ViewGroup f20042e;
    @AbstractC0209ag

    /* renamed from: f */
    private final Handler f20043f;
    @AbstractC0209ag

    /* renamed from: g */
    private final AbstractC6393c f20044g;

    /* renamed from: h */
    private final Handler f20045h;

    /* renamed from: i */
    private final Map<AbstractC6541s, List<C6519k>> f20046i;

    /* renamed from: j */
    private final AbstractC5959af.C5961a f20047j;

    /* renamed from: k */
    private C6388b f20048k;

    /* renamed from: l */
    private AbstractC5959af f20049l;

    /* renamed from: m */
    private Object f20050m;

    /* renamed from: n */
    private C6395a f20051n;

    /* renamed from: o */
    private AbstractC6541s[][] f20052o;

    /* renamed from: p */
    private long[][] f20053p;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6393c {
        /* renamed from: a */
        void m49551a();

        /* renamed from: a */
        void m49550a(IOException iOException);

        /* renamed from: a */
        void m49549a(RuntimeException runtimeException);

        /* renamed from: b */
        void m49548b();
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$d */
    /* loaded from: classes4.dex */
    public interface AbstractC6394d {
        /* renamed from: a */
        int[] mo48919a();

        /* renamed from: b */
        AbstractC6541s mo48909b(Uri uri);
    }

    /* loaded from: classes4.dex */
    public static final class AdLoadException extends IOException {
        public static final int TYPE_AD = 0;
        public static final int TYPE_AD_GROUP = 1;
        public static final int TYPE_ALL_ADS = 2;
        public static final int TYPE_UNEXPECTED = 3;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$AdLoadException$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6385a {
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
            C6808a.m47822b(this.type == 3);
            return (RuntimeException) getCause();
        }
    }

    public AdsMediaSource(AbstractC6541s sVar, AbstractC6782h.AbstractC6783a aVar, AbstractC6398b bVar, ViewGroup viewGroup) {
        this(sVar, new C6530o.C6534c(aVar), bVar, viewGroup, (Handler) null, (AbstractC6393c) null);
    }

    public AdsMediaSource(AbstractC6541s sVar, AbstractC6394d dVar, AbstractC6398b bVar, ViewGroup viewGroup) {
        this(sVar, dVar, bVar, viewGroup, (Handler) null, (AbstractC6393c) null);
    }

    @Deprecated
    public AdsMediaSource(AbstractC6541s sVar, AbstractC6782h.AbstractC6783a aVar, AbstractC6398b bVar, ViewGroup viewGroup, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6393c cVar) {
        this(sVar, new C6530o.C6534c(aVar), bVar, viewGroup, handler, cVar);
    }

    @Deprecated
    public AdsMediaSource(AbstractC6541s sVar, AbstractC6394d dVar, AbstractC6398b bVar, ViewGroup viewGroup, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6393c cVar) {
        this.f20039b = sVar;
        this.f20040c = dVar;
        this.f20041d = bVar;
        this.f20042e = viewGroup;
        this.f20043f = handler;
        this.f20044g = cVar;
        this.f20045h = new Handler(Looper.getMainLooper());
        this.f20046i = new HashMap();
        this.f20047j = new AbstractC5959af.C5961a();
        this.f20052o = new AbstractC6541s[0];
        this.f20053p = new long[0];
        bVar.m49523a(dVar.mo48919a());
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(final AbstractC6242i iVar, boolean z) {
        super.mo48930a(iVar, z);
        C6808a.m47824a(z);
        final C6388b bVar = new C6388b();
        this.f20048k = bVar;
        m49273a((AdsMediaSource) new AbstractC6541s.C6542a(0), this.f20039b);
        this.f20045h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.1
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f20041d.m49524a(iVar, bVar, AdsMediaSource.this.f20042e);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        if (this.f20051n.f20079g <= 0 || !aVar.m48972a()) {
            C6519k kVar = new C6519k(this.f20039b, aVar, bVar);
            kVar.m49044f();
            return kVar;
        }
        int i = aVar.f20813b;
        int i2 = aVar.f20814c;
        Uri uri = this.f20051n.f20081i[i].f20085b[i2];
        if (this.f20052o[i].length <= i2) {
            AbstractC6541s b = this.f20040c.mo48909b(uri);
            AbstractC6541s[][] sVarArr = this.f20052o;
            int length = sVarArr[i].length;
            if (i2 >= length) {
                int i3 = i2 + 1;
                sVarArr[i] = (AbstractC6541s[]) Arrays.copyOf(sVarArr[i], i3);
                long[][] jArr = this.f20053p;
                jArr[i] = Arrays.copyOf(jArr[i], i3);
                Arrays.fill(this.f20053p[i], length, i3, (long) C6011c.f17743b);
            }
            this.f20052o[i][i2] = b;
            this.f20046i.put(b, new ArrayList());
            m49273a((AdsMediaSource) aVar, b);
        }
        AbstractC6541s sVar = this.f20052o[i][i2];
        C6519k kVar2 = new C6519k(sVar, new AbstractC6541s.C6542a(0, aVar.f20815d), bVar);
        kVar2.m49047a(new C6386a(uri, i, i2));
        List<C6519k> list = this.f20046i.get(sVar);
        if (list == null) {
            kVar2.m49044f();
        } else {
            list.add(kVar2);
        }
        return kVar2;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        C6519k kVar = (C6519k) rVar;
        List<C6519k> list = this.f20046i.get(kVar.f20716a);
        if (list != null) {
            list.remove(kVar);
        }
        kVar.m49043g();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        super.mo48931a();
        this.f20048k.m49552c();
        this.f20048k = null;
        this.f20046i.clear();
        this.f20049l = null;
        this.f20050m = null;
        this.f20051n = null;
        this.f20052o = new AbstractC6541s[0];
        this.f20053p = new long[0];
        this.f20045h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.2
            @Override // java.lang.Runnable
            public void run() {
                AdsMediaSource.this.f20041d.m49526a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48989a(AbstractC6541s.C6542a aVar, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        if (aVar.m48972a()) {
            m49563a(sVar, aVar.f20813b, aVar.f20814c, afVar);
        } else {
            m49562b(afVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0209ag
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AbstractC6541s.C6542a mo49252a(AbstractC6541s.C6542a aVar, AbstractC6541s.C6542a aVar2) {
        return aVar.m48972a() ? aVar : aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m49566a(C6395a aVar) {
        if (this.f20051n == null) {
            this.f20052o = new AbstractC6541s[aVar.f20079g];
            Arrays.fill(this.f20052o, new AbstractC6541s[0]);
            this.f20053p = new long[aVar.f20079g];
            Arrays.fill(this.f20053p, new long[0]);
        }
        this.f20051n = aVar;
        m49559c();
    }

    /* renamed from: b */
    private void m49562b(AbstractC5959af afVar, Object obj) {
        this.f20049l = afVar;
        this.f20050m = obj;
        m49559c();
    }

    /* renamed from: a */
    private void m49563a(AbstractC6541s sVar, int i, int i2, AbstractC5959af afVar) {
        boolean z = true;
        if (afVar.mo48981c() != 1) {
            z = false;
        }
        C6808a.m47824a(z);
        this.f20053p[i][i2] = afVar.m51030a(0, this.f20047j).m51017b();
        if (this.f20046i.containsKey(sVar)) {
            List<C6519k> list = this.f20046i.get(sVar);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).m49044f();
            }
            this.f20046i.remove(sVar);
        }
        m49559c();
    }

    /* renamed from: c */
    private void m49559c() {
        C6395a aVar = this.f20051n;
        if (aVar != null && this.f20049l != null) {
            this.f20051n = aVar.m49543a(this.f20053p);
            m49516a(this.f20051n.f20079g == 0 ? this.f20049l : new C6400c(this.f20049l, this.f20051n), this.f20050m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$b */
    /* loaded from: classes4.dex */
    private final class C6388b implements AbstractC6398b.AbstractC6399a {

        /* renamed from: b */
        private final Handler f20065b = new Handler();

        /* renamed from: c */
        private volatile boolean f20066c;

        public C6388b() {
        }

        /* renamed from: c */
        public void m49552c() {
            this.f20066c = true;
            this.f20065b.removeCallbacksAndMessages(null);
        }

        @Override // com.google.android.exoplayer2.source.ads.AbstractC6398b.AbstractC6399a
        /* renamed from: a */
        public void mo49519a(final C6395a aVar) {
            if (!this.f20066c) {
                this.f20065b.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6388b.this.f20066c) {
                            AdsMediaSource.this.m49566a(aVar);
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AbstractC6398b.AbstractC6399a
        /* renamed from: a */
        public void mo49521a() {
            if (!this.f20066c && AdsMediaSource.this.f20043f != null && AdsMediaSource.this.f20044g != null) {
                AdsMediaSource.this.f20043f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6388b.this.f20066c) {
                            AdsMediaSource.this.f20044g.m49551a();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AbstractC6398b.AbstractC6399a
        /* renamed from: b */
        public void mo49518b() {
            if (!this.f20066c && AdsMediaSource.this.f20043f != null && AdsMediaSource.this.f20044g != null) {
                AdsMediaSource.this.f20043f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C6388b.this.f20066c) {
                            AdsMediaSource.this.f20044g.m49548b();
                        }
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.ads.AbstractC6398b.AbstractC6399a
        /* renamed from: a */
        public void mo49520a(final AdLoadException adLoadException, C6785j jVar) {
            if (!this.f20066c) {
                AdsMediaSource.this.m49515a((AbstractC6541s.C6542a) null).m48860a(jVar, 6, -1L, 0L, 0L, adLoadException, true);
                if (AdsMediaSource.this.f20043f != null && AdsMediaSource.this.f20044g != null) {
                    AdsMediaSource.this.f20043f.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.b.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C6388b.this.f20066c) {
                                return;
                            }
                            if (adLoadException.type == 3) {
                                AdsMediaSource.this.f20044g.m49549a(adLoadException.getRuntimeExceptionForUnexpected());
                            } else {
                                AdsMediaSource.this.f20044g.m49550a(adLoadException);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ads.AdsMediaSource$a */
    /* loaded from: classes4.dex */
    private final class C6386a implements C6519k.AbstractC6520a {

        /* renamed from: b */
        private final Uri f20059b;

        /* renamed from: c */
        private final int f20060c;

        /* renamed from: d */
        private final int f20061d;

        public C6386a(Uri uri, int i, int i2) {
            this.f20059b = uri;
            this.f20060c = i;
            this.f20061d = i2;
        }

        @Override // com.google.android.exoplayer2.source.C6519k.AbstractC6520a
        /* renamed from: a */
        public void mo49042a(AbstractC6541s.C6542a aVar, final IOException iOException) {
            AdsMediaSource.this.m49515a(aVar).m48860a(new C6785j(this.f20059b), 6, -1L, 0L, 0L, AdLoadException.createForAd(iOException), true);
            AdsMediaSource.this.f20045h.post(new Runnable() { // from class: com.google.android.exoplayer2.source.ads.AdsMediaSource.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AdsMediaSource.this.f20041d.m49525a(C6386a.this.f20060c, C6386a.this.f20061d, iOException);
                }
            });
        }
    }
}
