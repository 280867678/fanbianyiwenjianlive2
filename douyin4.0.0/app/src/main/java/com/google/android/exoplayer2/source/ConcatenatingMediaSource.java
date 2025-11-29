package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.source.h */
/* loaded from: classes.dex */
public class ConcatenatingMediaSource extends CompositeMediaSource<C2696e> implements PlayerMessage.AbstractC2883b {

    /* renamed from: a */
    private static final int f18242a = 0;

    /* renamed from: b */
    private static final int f18243b = 1;

    /* renamed from: c */
    private static final int f18244c = 2;

    /* renamed from: d */
    private static final int f18245d = 3;

    /* renamed from: e */
    private static final int f18246e = 4;

    /* renamed from: f */
    private static final int f18247f = 5;

    /* renamed from: g */
    private static final int f18248g = 6;

    /* renamed from: h */
    private final List<C2696e> f18249h;

    /* renamed from: i */
    private final List<C2696e> f18250i;

    /* renamed from: j */
    private final C2696e f18251j;

    /* renamed from: k */
    private final Map<MediaPeriod, C2696e> f18252k;

    /* renamed from: l */
    private final List<C2695d> f18253l;

    /* renamed from: m */
    private final boolean f18254m;

    /* renamed from: n */
    private final Timeline.C2442b f18255n;

    /* renamed from: o */
    private ExoPlayer f18256o;

    /* renamed from: p */
    private boolean f18257p;

    /* renamed from: q */
    private ShuffleOrder f18258q;

    /* renamed from: r */
    private int f18259r;

    /* renamed from: s */
    private int f18260s;

    public ConcatenatingMediaSource() {
        this(false, (ShuffleOrder) new ShuffleOrder.C2762a(0));
    }

    public ConcatenatingMediaSource(boolean z) {
        this(z, new ShuffleOrder.C2762a(0));
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder zVar) {
        this(z, zVar, new MediaSource[0]);
    }

    public ConcatenatingMediaSource(MediaSource... sVarArr) {
        this(false, sVarArr);
    }

    public ConcatenatingMediaSource(boolean z, MediaSource... sVarArr) {
        this(z, new ShuffleOrder.C2762a(0), sVarArr);
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder zVar, MediaSource... sVarArr) {
        for (MediaSource sVar : sVarArr) {
            Assertions.m22991a(sVar);
        }
        this.f18258q = zVar.mo23925a() > 0 ? zVar.mo23918d() : zVar;
        this.f18252k = new IdentityHashMap();
        this.f18249h = new ArrayList();
        this.f18250i = new ArrayList();
        this.f18253l = new ArrayList();
        this.f18251j = new C2696e(null);
        this.f18254m = z;
        this.f18255n = new Timeline.C2442b();
        m24411a((Collection<MediaSource>) Arrays.asList(sVarArr));
    }

    /* renamed from: a */
    public final synchronized void m24416a(MediaSource sVar) {
        m24425a(this.f18249h.size(), sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24415a(MediaSource sVar, @Nullable Runnable runnable) {
        m24425a(this.f18249h.size(), sVar, runnable);
    }

    /* renamed from: a */
    public final synchronized void m24426a(int i, MediaSource sVar) {
        m24425a(i, sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24425a(int i, MediaSource sVar, @Nullable Runnable runnable) {
        Assertions.m22991a(sVar);
        C2696e eVar = new C2696e(sVar);
        this.f18249h.add(i, eVar);
        if (this.f18256o != null) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(0).m22598a(new C2697f(i, eVar, runnable)).m22588i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m24411a(Collection<MediaSource> collection) {
        m24422a(this.f18249h.size(), collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24410a(Collection<MediaSource> collection, @Nullable Runnable runnable) {
        m24422a(this.f18249h.size(), collection, runnable);
    }

    /* renamed from: a */
    public final synchronized void m24423a(int i, Collection<MediaSource> collection) {
        m24422a(i, collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24422a(int i, Collection<MediaSource> collection, @Nullable Runnable runnable) {
        for (MediaSource sVar : collection) {
            Assertions.m22991a(sVar);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (MediaSource sVar2 : collection) {
            arrayList.add(new C2696e(sVar2));
        }
        this.f18249h.addAll(i, arrayList);
        if (this.f18256o != null && !collection.isEmpty()) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(1).m22598a(new C2697f(i, arrayList, runnable)).m22588i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m24431a(int i) {
        m24424a(i, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24424a(int i, @Nullable Runnable runnable) {
        this.f18249h.remove(i);
        if (this.f18256o != null) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(2).m22598a(new C2697f(i, null, runnable)).m22588i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m24430a(int i, int i2) {
        m24428a(i, i2, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24428a(int i, int i2, @Nullable Runnable runnable) {
        if (i != i2) {
            this.f18249h.add(i2, this.f18249h.remove(i));
            if (this.f18256o != null) {
                this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(3).m22598a(new C2697f(i, Integer.valueOf(i2), runnable)).m22588i();
            } else if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m24406c() {
        m24412a((Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m24412a(@Nullable Runnable runnable) {
        this.f18249h.clear();
        if (this.f18256o != null) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(4).m22598a(runnable != null ? new C2695d(runnable) : null).m22588i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: d */
    public final synchronized int m24404d() {
        return this.f18249h.size();
    }

    /* renamed from: b */
    public final synchronized MediaSource m24409b(int i) {
        return this.f18249h.get(i).f18274a;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public final synchronized void mo24090a(ExoPlayer hVar, boolean z) {
        super.mo24090a(hVar, z);
        this.f18256o = hVar;
        if (this.f18249h.isEmpty()) {
            m24402e();
        } else {
            this.f18258q = this.f18258q.mo23923a(0, this.f18249h.size());
            m24407b(0, this.f18249h);
            m24421a((C2695d) null);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final MediaPeriod mo24088a(MediaSource.C2729a aVar, Allocator bVar) {
        C2696e eVar = this.f18250i.get(m24403d(aVar.f18689a));
        DeferredMediaPeriod kVar = new DeferredMediaPeriod(eVar.f18274a, aVar.m24131a(aVar.f18689a - eVar.f18279f), bVar);
        this.f18252k.put(kVar, eVar);
        eVar.f18282i.add(kVar);
        if (eVar.f18280g) {
            kVar.m24205f();
        }
        return kVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo24089a(MediaPeriod rVar) {
        C2696e remove = this.f18252k.remove(rVar);
        ((DeferredMediaPeriod) rVar).m24204g();
        remove.f18282i.remove(rVar);
        if (remove.f18282i.isEmpty() && remove.f18281h) {
            m24436a((ConcatenatingMediaSource) remove);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public final void mo24091a() {
        super.mo24091a();
        this.f18250i.clear();
        this.f18256o = null;
        this.f18258q = this.f18258q.mo23918d();
        this.f18259r = 0;
        this.f18260s = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo24149a(C2696e eVar, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        m24419a(eVar, acVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.C2729a mo24413a(C2696e eVar, MediaSource.C2729a aVar) {
        for (int i = 0; i < eVar.f18282i.size(); i++) {
            if (eVar.f18282i.get(i).f18594b.f18692d == aVar.f18692d) {
                return aVar.m24131a(aVar.f18689a + eVar.f18279f);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo24414a(C2696e eVar, int i) {
        return i + eVar.f18278e;
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public final void mo22583a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 0:
                C2697f fVar = (C2697f) obj;
                this.f18258q = this.f18258q.mo23923a(fVar.f18283a, 1);
                m24427a(fVar.f18283a, (C2696e) fVar.f18284b);
                m24421a(fVar.f18285c);
                return;
            case 1:
                C2697f fVar2 = (C2697f) obj;
                this.f18258q = this.f18258q.mo23923a(fVar2.f18283a, ((Collection) fVar2.f18284b).size());
                m24407b(fVar2.f18283a, (Collection) fVar2.f18284b);
                m24421a(fVar2.f18285c);
                return;
            case 2:
                C2697f fVar3 = (C2697f) obj;
                this.f18258q = this.f18258q.mo23919c(fVar3.f18283a);
                m24405c(fVar3.f18283a);
                m24421a(fVar3.f18285c);
                return;
            case 3:
                C2697f fVar4 = (C2697f) obj;
                this.f18258q = this.f18258q.mo23919c(fVar4.f18283a);
                this.f18258q = this.f18258q.mo23923a(((Integer) fVar4.f18284b).intValue(), 1);
                m24408b(fVar4.f18283a, ((Integer) fVar4.f18284b).intValue());
                m24421a(fVar4.f18285c);
                return;
            case 4:
                m24401f();
                m24421a((C2695d) obj);
                return;
            case 5:
                m24402e();
                return;
            case 6:
                List list = (List) obj;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((C2695d) list.get(i2)).m24398a();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m24421a(@Nullable C2695d dVar) {
        if (!this.f18257p) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(5).m22588i();
            this.f18257p = true;
        }
        if (dVar != null) {
            this.f18253l.add(dVar);
        }
    }

    /* renamed from: e */
    private void m24402e() {
        this.f18257p = false;
        List emptyList = this.f18253l.isEmpty() ? Collections.emptyList() : new ArrayList(this.f18253l);
        this.f18253l.clear();
        m24677a(new C2692a(this.f18250i, this.f18259r, this.f18260s, this.f18258q, this.f18254m), (Object) null);
        if (!emptyList.isEmpty()) {
            this.f18256o.mo25321a((PlayerMessage.AbstractC2883b) this).m22602a(6).m22598a(emptyList).m22588i();
        }
    }

    /* renamed from: a */
    private void m24427a(int i, C2696e eVar) {
        if (i > 0) {
            C2696e eVar2 = this.f18250i.get(i - 1);
            eVar.m24397a(i, eVar2.f18278e + eVar2.f18276c.mo24144b(), eVar2.f18279f + eVar2.f18276c.mo24141c());
        } else {
            eVar.m24397a(i, 0, 0);
        }
        m24429a(i, 1, eVar.f18276c.mo24144b(), eVar.f18276c.mo24141c());
        this.f18250i.add(i, eVar);
        m24434a((ConcatenatingMediaSource) eVar, eVar.f18274a);
    }

    /* renamed from: b */
    private void m24407b(int i, Collection<C2696e> collection) {
        for (C2696e eVar : collection) {
            i++;
            m24427a(i, eVar);
        }
    }

    /* renamed from: a */
    private void m24419a(C2696e eVar, Timeline acVar) {
        if (eVar != null) {
            C2693b bVar = eVar.f18276c;
            if (bVar.m24399d() != acVar) {
                int b = acVar.mo24144b() - bVar.mo24144b();
                int c = acVar.mo24141c() - bVar.mo24141c();
                if (!(b == 0 && c == 0)) {
                    m24429a(eVar.f18277d + 1, 0, b, c);
                }
                eVar.f18276c = bVar.m24400a(acVar);
                if (!eVar.f18280g && !acVar.m26250a()) {
                    acVar.m26247a(0, this.f18255n);
                    long f = this.f18255n.m26219f() + this.f18255n.m26223b();
                    for (int i = 0; i < eVar.f18282i.size(); i++) {
                        DeferredMediaPeriod kVar = eVar.f18282i.get(i);
                        kVar.m24206d(f);
                        kVar.m24205f();
                    }
                    eVar.f18280g = true;
                }
                m24421a((C2695d) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: f */
    private void m24401f() {
        for (int size = this.f18250i.size() - 1; size >= 0; size--) {
            m24405c(size);
        }
    }

    /* renamed from: c */
    private void m24405c(int i) {
        C2696e remove = this.f18250i.remove(i);
        C2693b bVar = remove.f18276c;
        m24429a(i, -1, -bVar.mo24144b(), -bVar.mo24141c());
        remove.f18281h = true;
        if (remove.f18282i.isEmpty()) {
            m24436a((ConcatenatingMediaSource) remove);
        }
    }

    /* renamed from: b */
    private void m24408b(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = this.f18250i.get(min).f18278e;
        int i4 = this.f18250i.get(min).f18279f;
        List<C2696e> list = this.f18250i;
        list.add(i2, list.remove(i));
        while (min <= max) {
            C2696e eVar = this.f18250i.get(min);
            eVar.f18278e = i3;
            eVar.f18279f = i4;
            i3 += eVar.f18276c.mo24144b();
            i4 += eVar.f18276c.mo24141c();
            min++;
        }
    }

    /* renamed from: a */
    private void m24429a(int i, int i2, int i3, int i4) {
        this.f18259r += i3;
        this.f18260s += i4;
        while (i < this.f18250i.size()) {
            this.f18250i.get(i).f18277d += i2;
            this.f18250i.get(i).f18278e += i3;
            this.f18250i.get(i).f18279f += i4;
            i++;
        }
    }

    /* renamed from: d */
    private int m24403d(int i) {
        C2696e eVar = this.f18251j;
        eVar.f18279f = i;
        int binarySearch = Collections.binarySearch(this.f18250i, eVar);
        if (binarySearch < 0) {
            return (-binarySearch) - 2;
        }
        while (binarySearch < this.f18250i.size() - 1) {
            int i2 = binarySearch + 1;
            if (this.f18250i.get(i2).f18279f != i) {
                break;
            }
            binarySearch = i2;
        }
        return binarySearch;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$e */
    /* loaded from: classes.dex */
    public static final class C2696e implements Comparable<C2696e> {

        /* renamed from: a */
        public final MediaSource f18274a;

        /* renamed from: d */
        public int f18277d;

        /* renamed from: e */
        public int f18278e;

        /* renamed from: f */
        public int f18279f;

        /* renamed from: g */
        public boolean f18280g;

        /* renamed from: h */
        public boolean f18281h;

        /* renamed from: c */
        public C2693b f18276c = new C2693b();

        /* renamed from: i */
        public List<DeferredMediaPeriod> f18282i = new ArrayList();

        /* renamed from: b */
        public final Object f18275b = new Object();

        public C2696e(MediaSource sVar) {
            this.f18274a = sVar;
        }

        /* renamed from: a */
        public void m24397a(int i, int i2, int i3) {
            this.f18277d = i;
            this.f18278e = i2;
            this.f18279f = i3;
            this.f18280g = false;
            this.f18281h = false;
            this.f18282i.clear();
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2696e eVar) {
            return this.f18279f - eVar.f18279f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$d */
    /* loaded from: classes.dex */
    public static final class C2695d {

        /* renamed from: a */
        public final Handler f18272a;

        /* renamed from: b */
        public final Runnable f18273b;

        public C2695d(Runnable runnable) {
            this.f18273b = runnable;
            this.f18272a = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        }

        /* renamed from: a */
        public void m24398a() {
            this.f18272a.post(this.f18273b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$f */
    /* loaded from: classes.dex */
    public static final class C2697f<T> {

        /* renamed from: a */
        public final int f18283a;

        /* renamed from: b */
        public final T f18284b;
        @Nullable

        /* renamed from: c */
        public final C2695d f18285c;

        public C2697f(int i, T t, @Nullable Runnable runnable) {
            this.f18283a = i;
            this.f18285c = runnable != null ? new C2695d(runnable) : null;
            this.f18284b = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$a */
    /* loaded from: classes.dex */
    public static final class C2692a extends AbstractConcatenatedTimeline {

        /* renamed from: b */
        private final int f18261b;

        /* renamed from: c */
        private final int f18262c;

        /* renamed from: d */
        private final int[] f18263d;

        /* renamed from: e */
        private final int[] f18264e;

        /* renamed from: f */
        private final Timeline[] f18265f;

        /* renamed from: g */
        private final Object[] f18266g;

        /* renamed from: h */
        private final HashMap<Object, Integer> f18267h = new HashMap<>();

        public C2692a(Collection<C2696e> collection, int i, int i2, ShuffleOrder zVar, boolean z) {
            super(z, zVar);
            this.f18261b = i;
            this.f18262c = i2;
            int size = collection.size();
            this.f18263d = new int[size];
            this.f18264e = new int[size];
            this.f18265f = new Timeline[size];
            this.f18266g = new Object[size];
            int i3 = 0;
            for (C2696e eVar : collection) {
                this.f18265f[i3] = eVar.f18276c;
                this.f18263d[i3] = eVar.f18279f;
                this.f18264e[i3] = eVar.f18278e;
                this.f18266g[i3] = eVar.f18275b;
                HashMap<Object, Integer> hashMap = this.f18267h;
                Object obj = this.f18266g[i3];
                i3++;
                hashMap.put(obj, Integer.valueOf(i3));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: a */
        protected int mo24145a(int i) {
            return C2855ab.m22941a(this.f18263d, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo24143b(int i) {
            return C2855ab.m22941a(this.f18264e, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo24142b(Object obj) {
            Integer num = this.f18267h.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: c */
        protected Timeline mo24140c(int i) {
            return this.f18265f[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: d */
        protected int mo24139d(int i) {
            return this.f18263d[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: e */
        protected int mo24138e(int i) {
            return this.f18264e[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: f */
        protected Object mo24137f(int i) {
            return this.f18266g[i];
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24144b() {
            return this.f18261b;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo24141c() {
            return this.f18262c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$b */
    /* loaded from: classes.dex */
    public static final class C2693b extends ForwardingTimeline {

        /* renamed from: c */
        private static final Object f18268c = new Object();

        /* renamed from: d */
        private static final Timeline.C2441a f18269d = new Timeline.C2441a();

        /* renamed from: e */
        private static final C2694c f18270e = new C2694c();

        /* renamed from: f */
        private final Object f18271f;

        public C2693b() {
            this(f18270e, null);
        }

        private C2693b(Timeline acVar, Object obj) {
            super(acVar);
            this.f18271f = obj;
        }

        /* renamed from: a */
        public C2693b m24400a(Timeline acVar) {
            return new C2693b(acVar, (this.f18271f != null || acVar.mo24141c() <= 0) ? this.f18271f : acVar.mo24154a(0, f18269d, true).f15314b);
        }

        /* renamed from: d */
        public Timeline m24399d() {
            return this.f18681b;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
            this.f18681b.mo24154a(i, aVar, z);
            if (C2855ab.m22955a(aVar.f15314b, this.f18271f)) {
                aVar.f15314b = f18268c;
            }
            return aVar;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo24152a(Object obj) {
            Timeline acVar = this.f18681b;
            if (f18268c.equals(obj)) {
                obj = this.f18271f;
            }
            return acVar.mo24152a(obj);
        }
    }

    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$c */
    /* loaded from: classes.dex */
    private static final class C2694c extends Timeline {
        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo24152a(Object obj) {
            return obj == null ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24144b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo24141c() {
            return 1;
        }

        private C2694c() {
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2442b mo24153a(int i, Timeline.C2442b bVar, boolean z, long j) {
            long j2 = 0;
            if (j > 0) {
                j2 = C2423C.f15137b;
            }
            return bVar.m26224a(null, C2423C.f15137b, C2423C.f15137b, false, true, j2, C2423C.f15137b, 0, 0, 0L);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2441a mo24154a(int i, Timeline.C2441a aVar, boolean z) {
            return aVar.m26238a(null, null, 0, C2423C.f15137b, 0L);
        }
    }
}
