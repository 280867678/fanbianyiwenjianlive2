package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
public class ConcatenatingMediaSource extends CompositeMediaSource<C2334e> implements PlayerMessage.AbstractC2520b {

    /* renamed from: a */
    private static final int f16216a = 0;

    /* renamed from: b */
    private static final int f16217b = 1;

    /* renamed from: c */
    private static final int f16218c = 2;

    /* renamed from: d */
    private static final int f16219d = 3;

    /* renamed from: e */
    private static final int f16220e = 4;

    /* renamed from: f */
    private static final int f16221f = 5;

    /* renamed from: g */
    private static final int f16222g = 6;

    /* renamed from: h */
    private final List<C2334e> f16223h;

    /* renamed from: i */
    private final List<C2334e> f16224i;

    /* renamed from: j */
    private final C2334e f16225j;

    /* renamed from: k */
    private final Map<MediaPeriod, C2334e> f16226k;

    /* renamed from: l */
    private final List<C2333d> f16227l;

    /* renamed from: m */
    private final boolean f16228m;

    /* renamed from: n */
    private final Timeline.C2080b f16229n;

    /* renamed from: o */
    private ExoPlayer f16230o;

    /* renamed from: p */
    private boolean f16231p;

    /* renamed from: q */
    private ShuffleOrder f16232q;

    /* renamed from: r */
    private int f16233r;

    /* renamed from: s */
    private int f16234s;

    public ConcatenatingMediaSource() {
        this(false, (ShuffleOrder) new ShuffleOrder.C2400a(0));
    }

    public ConcatenatingMediaSource(boolean z) {
        this(z, new ShuffleOrder.C2400a(0));
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder zVar) {
        this(z, zVar, new MediaSource[0]);
    }

    public ConcatenatingMediaSource(MediaSource... sVarArr) {
        this(false, sVarArr);
    }

    public ConcatenatingMediaSource(boolean z, MediaSource... sVarArr) {
        this(z, new ShuffleOrder.C2400a(0), sVarArr);
    }

    public ConcatenatingMediaSource(boolean z, ShuffleOrder zVar, MediaSource... sVarArr) {
        for (MediaSource sVar : sVarArr) {
            Assertions.m20406a(sVar);
        }
        this.f16232q = zVar.mo21340a() > 0 ? zVar.mo21333d() : zVar;
        this.f16226k = new IdentityHashMap();
        this.f16223h = new ArrayList();
        this.f16224i = new ArrayList();
        this.f16227l = new ArrayList();
        this.f16225j = new C2334e(null);
        this.f16228m = z;
        this.f16229n = new Timeline.C2080b();
        m21826a((Collection<MediaSource>) Arrays.asList(sVarArr));
    }

    /* renamed from: a */
    public final synchronized void m21831a(MediaSource sVar) {
        m21840a(this.f16223h.size(), sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21830a(MediaSource sVar, @Nullable Runnable runnable) {
        m21840a(this.f16223h.size(), sVar, runnable);
    }

    /* renamed from: a */
    public final synchronized void m21841a(int i, MediaSource sVar) {
        m21840a(i, sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21840a(int i, MediaSource sVar, @Nullable Runnable runnable) {
        Assertions.m20406a(sVar);
        C2334e eVar = new C2334e(sVar);
        this.f16223h.add(i, eVar);
        if (this.f16230o != null) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(0).m20013a(new C2335f(i, eVar, runnable)).m20003i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m21826a(Collection<MediaSource> collection) {
        m21837a(this.f16223h.size(), collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21825a(Collection<MediaSource> collection, @Nullable Runnable runnable) {
        m21837a(this.f16223h.size(), collection, runnable);
    }

    /* renamed from: a */
    public final synchronized void m21838a(int i, Collection<MediaSource> collection) {
        m21837a(i, collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21837a(int i, Collection<MediaSource> collection, @Nullable Runnable runnable) {
        for (MediaSource sVar : collection) {
            Assertions.m20406a(sVar);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (MediaSource sVar2 : collection) {
            arrayList.add(new C2334e(sVar2));
        }
        this.f16223h.addAll(i, arrayList);
        if (this.f16230o != null && !collection.isEmpty()) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(1).m20013a(new C2335f(i, arrayList, runnable)).m20003i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m21846a(int i) {
        m21839a(i, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21839a(int i, @Nullable Runnable runnable) {
        this.f16223h.remove(i);
        if (this.f16230o != null) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(2).m20013a(new C2335f(i, null, runnable)).m20003i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m21845a(int i, int i2) {
        m21843a(i, i2, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21843a(int i, int i2, @Nullable Runnable runnable) {
        if (i != i2) {
            this.f16223h.add(i2, this.f16223h.remove(i));
            if (this.f16230o != null) {
                this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(3).m20013a(new C2335f(i, Integer.valueOf(i2), runnable)).m20003i();
            } else if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m21821c() {
        m21827a((Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m21827a(@Nullable Runnable runnable) {
        this.f16223h.clear();
        if (this.f16230o != null) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(4).m20013a(runnable != null ? new C2333d(runnable) : null).m20003i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: d */
    public final synchronized int m21819d() {
        return this.f16223h.size();
    }

    /* renamed from: b */
    public final synchronized MediaSource m21824b(int i) {
        return this.f16223h.get(i).f16248a;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public final synchronized void mo21505a(ExoPlayer hVar, boolean z) {
        super.mo21505a(hVar, z);
        this.f16230o = hVar;
        if (this.f16223h.isEmpty()) {
            m21817e();
        } else {
            this.f16232q = this.f16232q.mo21338a(0, this.f16223h.size());
            m21822b(0, this.f16223h);
            m21836a((C2333d) null);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        C2334e eVar = this.f16224i.get(m21818d(aVar.f16663a));
        DeferredMediaPeriod kVar = new DeferredMediaPeriod(eVar.f16248a, aVar.m21546a(aVar.f16663a - eVar.f16253f), bVar);
        this.f16226k.put(kVar, eVar);
        eVar.f16256i.add(kVar);
        if (eVar.f16254g) {
            kVar.m21620f();
        }
        return kVar;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public final void mo21504a(MediaPeriod rVar) {
        C2334e remove = this.f16226k.remove(rVar);
        ((DeferredMediaPeriod) rVar).m21619g();
        remove.f16256i.remove(rVar);
        if (remove.f16256i.isEmpty() && remove.f16255h) {
            m21851a((ConcatenatingMediaSource) remove);
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public final void mo21506a() {
        super.mo21506a();
        this.f16224i.clear();
        this.f16230o = null;
        this.f16232q = this.f16232q.mo21333d();
        this.f16233r = 0;
        this.f16234s = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo21564a(C2334e eVar, MediaSource sVar, Timeline acVar, @Nullable Object obj) {
        m21834a(eVar, acVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.C2367a mo21828a(C2334e eVar, MediaSource.C2367a aVar) {
        for (int i = 0; i < eVar.f16256i.size(); i++) {
            if (eVar.f16256i.get(i).f16568b.f16666d == aVar.f16666d) {
                return aVar.m21546a(aVar.f16663a + eVar.f16253f);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo21829a(C2334e eVar, int i) {
        return i + eVar.f16252e;
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public final void mo19998a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 0:
                C2335f fVar = (C2335f) obj;
                this.f16232q = this.f16232q.mo21338a(fVar.f16257a, 1);
                m21842a(fVar.f16257a, (C2334e) fVar.f16258b);
                m21836a(fVar.f16259c);
                return;
            case 1:
                C2335f fVar2 = (C2335f) obj;
                this.f16232q = this.f16232q.mo21338a(fVar2.f16257a, ((Collection) fVar2.f16258b).size());
                m21822b(fVar2.f16257a, (Collection) fVar2.f16258b);
                m21836a(fVar2.f16259c);
                return;
            case 2:
                C2335f fVar3 = (C2335f) obj;
                this.f16232q = this.f16232q.mo21334c(fVar3.f16257a);
                m21820c(fVar3.f16257a);
                m21836a(fVar3.f16259c);
                return;
            case 3:
                C2335f fVar4 = (C2335f) obj;
                this.f16232q = this.f16232q.mo21334c(fVar4.f16257a);
                this.f16232q = this.f16232q.mo21338a(((Integer) fVar4.f16258b).intValue(), 1);
                m21823b(fVar4.f16257a, ((Integer) fVar4.f16258b).intValue());
                m21836a(fVar4.f16259c);
                return;
            case 4:
                m21816f();
                m21836a((C2333d) obj);
                return;
            case 5:
                m21817e();
                return;
            case 6:
                List list = (List) obj;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((C2333d) list.get(i2)).m21813a();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m21836a(@Nullable C2333d dVar) {
        if (!this.f16231p) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(5).m20003i();
            this.f16231p = true;
        }
        if (dVar != null) {
            this.f16227l.add(dVar);
        }
    }

    /* renamed from: e */
    private void m21817e() {
        this.f16231p = false;
        List emptyList = this.f16227l.isEmpty() ? Collections.emptyList() : new ArrayList(this.f16227l);
        this.f16227l.clear();
        m22092a(new C2330a(this.f16224i, this.f16233r, this.f16234s, this.f16232q, this.f16228m), (Object) null);
        if (!emptyList.isEmpty()) {
            this.f16230o.mo22736a((PlayerMessage.AbstractC2520b) this).m20017a(6).m20013a(emptyList).m20003i();
        }
    }

    /* renamed from: a */
    private void m21842a(int i, C2334e eVar) {
        if (i > 0) {
            C2334e eVar2 = this.f16224i.get(i - 1);
            eVar.m21812a(i, eVar2.f16252e + eVar2.f16250c.mo21559b(), eVar2.f16253f + eVar2.f16250c.mo21556c());
        } else {
            eVar.m21812a(i, 0, 0);
        }
        m21844a(i, 1, eVar.f16250c.mo21559b(), eVar.f16250c.mo21556c());
        this.f16224i.add(i, eVar);
        m21849a((ConcatenatingMediaSource) eVar, eVar.f16248a);
    }

    /* renamed from: b */
    private void m21822b(int i, Collection<C2334e> collection) {
        for (C2334e eVar : collection) {
            i++;
            m21842a(i, eVar);
        }
    }

    /* renamed from: a */
    private void m21834a(C2334e eVar, Timeline acVar) {
        if (eVar != null) {
            C2331b bVar = eVar.f16250c;
            if (bVar.m21814d() != acVar) {
                int b = acVar.mo21559b() - bVar.mo21559b();
                int c = acVar.mo21556c() - bVar.mo21556c();
                if (!(b == 0 && c == 0)) {
                    m21844a(eVar.f16251d + 1, 0, b, c);
                }
                eVar.f16250c = bVar.m21815a(acVar);
                if (!eVar.f16254g && !acVar.m23665a()) {
                    acVar.m23662a(0, this.f16229n);
                    long f = this.f16229n.m23634f() + this.f16229n.m23638b();
                    for (int i = 0; i < eVar.f16256i.size(); i++) {
                        DeferredMediaPeriod kVar = eVar.f16256i.get(i);
                        kVar.m21621d(f);
                        kVar.m21620f();
                    }
                    eVar.f16254g = true;
                }
                m21836a((C2333d) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: f */
    private void m21816f() {
        for (int size = this.f16224i.size() - 1; size >= 0; size--) {
            m21820c(size);
        }
    }

    /* renamed from: c */
    private void m21820c(int i) {
        C2334e remove = this.f16224i.remove(i);
        C2331b bVar = remove.f16250c;
        m21844a(i, -1, -bVar.mo21559b(), -bVar.mo21556c());
        remove.f16255h = true;
        if (remove.f16256i.isEmpty()) {
            m21851a((ConcatenatingMediaSource) remove);
        }
    }

    /* renamed from: b */
    private void m21823b(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = this.f16224i.get(min).f16252e;
        int i4 = this.f16224i.get(min).f16253f;
        List<C2334e> list = this.f16224i;
        list.add(i2, list.remove(i));
        while (min <= max) {
            C2334e eVar = this.f16224i.get(min);
            eVar.f16252e = i3;
            eVar.f16253f = i4;
            i3 += eVar.f16250c.mo21559b();
            i4 += eVar.f16250c.mo21556c();
            min++;
        }
    }

    /* renamed from: a */
    private void m21844a(int i, int i2, int i3, int i4) {
        this.f16233r += i3;
        this.f16234s += i4;
        while (i < this.f16224i.size()) {
            this.f16224i.get(i).f16251d += i2;
            this.f16224i.get(i).f16252e += i3;
            this.f16224i.get(i).f16253f += i4;
            i++;
        }
    }

    /* renamed from: d */
    private int m21818d(int i) {
        C2334e eVar = this.f16225j;
        eVar.f16253f = i;
        int binarySearch = Collections.binarySearch(this.f16224i, eVar);
        if (binarySearch < 0) {
            return (-binarySearch) - 2;
        }
        while (binarySearch < this.f16224i.size() - 1) {
            int i2 = binarySearch + 1;
            if (this.f16224i.get(i2).f16253f != i) {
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
    public static final class C2334e implements Comparable<C2334e> {

        /* renamed from: a */
        public final MediaSource f16248a;

        /* renamed from: d */
        public int f16251d;

        /* renamed from: e */
        public int f16252e;

        /* renamed from: f */
        public int f16253f;

        /* renamed from: g */
        public boolean f16254g;

        /* renamed from: h */
        public boolean f16255h;

        /* renamed from: c */
        public C2331b f16250c = new C2331b();

        /* renamed from: i */
        public List<DeferredMediaPeriod> f16256i = new ArrayList();

        /* renamed from: b */
        public final Object f16249b = new Object();

        public C2334e(MediaSource sVar) {
            this.f16248a = sVar;
        }

        /* renamed from: a */
        public void m21812a(int i, int i2, int i3) {
            this.f16251d = i;
            this.f16252e = i2;
            this.f16253f = i3;
            this.f16254g = false;
            this.f16255h = false;
            this.f16256i.clear();
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2334e eVar) {
            return this.f16253f - eVar.f16253f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$d */
    /* loaded from: classes.dex */
    public static final class C2333d {

        /* renamed from: a */
        public final Handler f16246a;

        /* renamed from: b */
        public final Runnable f16247b;

        public C2333d(Runnable runnable) {
            this.f16247b = runnable;
            this.f16246a = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        }

        /* renamed from: a */
        public void m21813a() {
            this.f16246a.post(this.f16247b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$f */
    /* loaded from: classes.dex */
    public static final class C2335f<T> {

        /* renamed from: a */
        public final int f16257a;

        /* renamed from: b */
        public final T f16258b;
        @Nullable

        /* renamed from: c */
        public final C2333d f16259c;

        public C2335f(int i, T t, @Nullable Runnable runnable) {
            this.f16257a = i;
            this.f16259c = runnable != null ? new C2333d(runnable) : null;
            this.f16258b = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$a */
    /* loaded from: classes.dex */
    public static final class C2330a extends AbstractConcatenatedTimeline {

        /* renamed from: b */
        private final int f16235b;

        /* renamed from: c */
        private final int f16236c;

        /* renamed from: d */
        private final int[] f16237d;

        /* renamed from: e */
        private final int[] f16238e;

        /* renamed from: f */
        private final Timeline[] f16239f;

        /* renamed from: g */
        private final Object[] f16240g;

        /* renamed from: h */
        private final HashMap<Object, Integer> f16241h = new HashMap<>();

        public C2330a(Collection<C2334e> collection, int i, int i2, ShuffleOrder zVar, boolean z) {
            super(z, zVar);
            this.f16235b = i;
            this.f16236c = i2;
            int size = collection.size();
            this.f16237d = new int[size];
            this.f16238e = new int[size];
            this.f16239f = new Timeline[size];
            this.f16240g = new Object[size];
            int i3 = 0;
            for (C2334e eVar : collection) {
                this.f16239f[i3] = eVar.f16250c;
                this.f16237d[i3] = eVar.f16253f;
                this.f16238e[i3] = eVar.f16252e;
                this.f16240g[i3] = eVar.f16249b;
                HashMap<Object, Integer> hashMap = this.f16241h;
                Object obj = this.f16240g[i3];
                i3++;
                hashMap.put(obj, Integer.valueOf(i3));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: a */
        protected int mo21560a(int i) {
            return C2493ab.m20356a(this.f16237d, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo21558b(int i) {
            return C2493ab.m20356a(this.f16238e, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: b */
        protected int mo21557b(Object obj) {
            Integer num = this.f16241h.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: c */
        protected Timeline mo21555c(int i) {
            return this.f16239f[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: d */
        protected int mo21554d(int i) {
            return this.f16237d[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: e */
        protected int mo21553e(int i) {
            return this.f16238e[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractConcatenatedTimeline
        /* renamed from: f */
        protected Object mo21552f(int i) {
            return this.f16240g[i];
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21559b() {
            return this.f16235b;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo21556c() {
            return this.f16236c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$b */
    /* loaded from: classes.dex */
    public static final class C2331b extends ForwardingTimeline {

        /* renamed from: c */
        private static final Object f16242c = new Object();

        /* renamed from: d */
        private static final Timeline.C2079a f16243d = new Timeline.C2079a();

        /* renamed from: e */
        private static final C2332c f16244e = new C2332c();

        /* renamed from: f */
        private final Object f16245f;

        public C2331b() {
            this(f16244e, null);
        }

        private C2331b(Timeline acVar, Object obj) {
            super(acVar);
            this.f16245f = obj;
        }

        /* renamed from: a */
        public C2331b m21815a(Timeline acVar) {
            return new C2331b(acVar, (this.f16245f != null || acVar.mo21556c() <= 0) ? this.f16245f : acVar.mo21569a(0, f16243d, true).f13288b);
        }

        /* renamed from: d */
        public Timeline m21814d() {
            return this.f16655b;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
            this.f16655b.mo21569a(i, aVar, z);
            if (C2493ab.m20370a(aVar.f13288b, this.f16245f)) {
                aVar.f13288b = f16242c;
            }
            return aVar;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo21567a(Object obj) {
            Timeline acVar = this.f16655b;
            if (f16242c.equals(obj)) {
                obj = this.f16245f;
            }
            return acVar.mo21567a(obj);
        }
    }

    /* compiled from: ConcatenatingMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.h$c */
    /* loaded from: classes.dex */
    private static final class C2332c extends Timeline {
        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo21567a(Object obj) {
            return obj == null ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21559b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo21556c() {
            return 1;
        }

        private C2332c() {
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2080b mo21568a(int i, Timeline.C2080b bVar, boolean z, long j) {
            long j2 = 0;
            if (j > 0) {
                j2 = C2061C.f13111b;
            }
            return bVar.m23639a(null, C2061C.f13111b, C2061C.f13111b, false, true, j2, C2061C.f13111b, 0, 0, 0L);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.C2079a mo21569a(int i, Timeline.C2079a aVar, boolean z) {
            return aVar.m23653a(null, null, 0, C2061C.f13111b, 0L);
        }
    }
}
