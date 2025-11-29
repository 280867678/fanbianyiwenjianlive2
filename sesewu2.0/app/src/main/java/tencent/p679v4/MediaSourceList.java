package tencent.p679v4;

import android.os.Handler;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p710w4.AnalyticsCollector;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MaskingMediaPeriod;
import tencent.p804z5.MaskingMediaSource;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.ShuffleOrder;

/* renamed from: tencent.v4.j1 */
/* loaded from: classes.dex */
public final class MediaSourceList {

    /* renamed from: d */
    public final AbstractC5741d f21892d;

    /* renamed from: e */
    public final MediaSourceEventListener.C7138a f21893e;

    /* renamed from: f */
    public final DrmSessionEventListener.C1030a f21894f;

    /* renamed from: j */
    public boolean f21898j;

    /* renamed from: k */
    public TransferListener f21899k;

    /* renamed from: i */
    public ShuffleOrder f21897i = new ShuffleOrder.C7161a(0, new Random());

    /* renamed from: b */
    public final IdentityHashMap<MediaPeriod, C5740c> f21890b = new IdentityHashMap<>();

    /* renamed from: c */
    public final Map<Object, C5740c> f21891c = new HashMap();

    /* renamed from: a */
    public final List<C5740c> f21889a = new ArrayList();

    /* renamed from: g */
    public final HashMap<C5740c, C5739b> f21895g = new HashMap<>();

    /* renamed from: h */
    public final Set<C5740c> f21896h = new HashSet();

    /* compiled from: MediaSourceList.java */
    /* renamed from: tencent.v4.j1$a */
    /* loaded from: classes.dex */
    public final class C5738a implements MediaSourceEventListener, DrmSessionEventListener {

        /* renamed from: a */
        public final C5740c f21900a;

        /* renamed from: b */
        public MediaSourceEventListener.C7138a f21901b;

        /* renamed from: c */
        public DrmSessionEventListener.C1030a f21902c;

        public C5738a(C5740c cVar) {
            this.f21901b = MediaSourceList.this.f21893e;
            this.f21902c = MediaSourceList.this.f21894f;
            this.f21900a = cVar;
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: a */
        public void mo246a(int i, AbstractC7134d0.C7135a aVar) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9757b();
            }
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: b */
        public void mo245b(int i, AbstractC7134d0.C7135a aVar, Exception exc) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9754e(exc);
            }
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: c */
        public void mo244c(int i, AbstractC7134d0.C7135a aVar) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9758a();
            }
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: d */
        public void mo243d(int i, AbstractC7134d0.C7135a aVar, int i2) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9755d(i2);
            }
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: e */
        public void mo242e(int i, AbstractC7134d0.C7135a aVar) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9753f();
            }
        }

        @Override // tencent.p056b5.DrmSessionEventListener
        /* renamed from: f */
        public void mo241f(int i, AbstractC7134d0.C7135a aVar) {
            if (m2790g(i, aVar)) {
                this.f21902c.m9756c();
            }
        }

        /* renamed from: g */
        public final boolean m2790g(int i, AbstractC7134d0.C7135a aVar) {
            AbstractC7134d0.C7135a aVar2 = null;
            if (aVar != null) {
                C5740c cVar = this.f21900a;
                int i2 = 0;
                while (true) {
                    if (i2 >= cVar.f21908c.size()) {
                        break;
                    } else if (cVar.f21908c.get(i2).f27002d == aVar.f27002d) {
                        aVar2 = aVar.m358b(Pair.create(cVar.f21907b, aVar.f26999a));
                        break;
                    } else {
                        i2++;
                    }
                }
                if (aVar2 == null) {
                    return false;
                }
            }
            int i3 = i + this.f21900a.f21909d;
            MediaSourceEventListener.C7138a aVar3 = this.f21901b;
            if (aVar3.f27011a != i3 || !C6958m0.m628a(aVar3.f27012b, aVar2)) {
                this.f21901b = MediaSourceList.this.f21893e.m339r(i3, aVar2, 0L);
            }
            DrmSessionEventListener.C1030a aVar4 = this.f21902c;
            if (aVar4.f5850a == i3 && C6958m0.m628a(aVar4.f5851b, aVar2)) {
                return true;
            }
            this.f21902c = MediaSourceList.this.f21894f.m9752g(i3, aVar2);
            return true;
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onDownstreamFormatChanged(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
            if (m2790g(i, aVar)) {
                this.f21901b.m354c(a0Var);
            }
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadCanceled(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            if (m2790g(i, aVar)) {
                this.f21901b.m351f(xVar, a0Var);
            }
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadCompleted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            if (m2790g(i, aVar)) {
                this.f21901b.m348i(xVar, a0Var);
            }
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadError(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
            if (m2790g(i, aVar)) {
                this.f21901b.m345l(xVar, a0Var, iOException, z);
            }
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onLoadStarted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
            if (m2790g(i, aVar)) {
                this.f21901b.m342o(xVar, a0Var);
            }
        }

        @Override // tencent.p804z5.MediaSourceEventListener
        public void onUpstreamDiscarded(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
            if (m2790g(i, aVar)) {
                this.f21901b.m340q(a0Var);
            }
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: tencent.v4.j1$b */
    /* loaded from: classes.dex */
    public static final class C5739b {

        /* renamed from: a */
        public final AbstractC7134d0 f21903a;

        /* renamed from: b */
        public final AbstractC7134d0.AbstractC7136b f21904b;

        /* renamed from: c */
        public final C5738a f21905c;

        public C5739b(AbstractC7134d0 d0Var, AbstractC7134d0.AbstractC7136b bVar, C5738a aVar) {
            this.f21903a = d0Var;
            this.f21904b = bVar;
            this.f21905c = aVar;
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: tencent.v4.j1$c */
    /* loaded from: classes.dex */
    public static final class C5740c implements MediaSourceInfoHolder {

        /* renamed from: a */
        public final MaskingMediaSource f21906a;

        /* renamed from: d */
        public int f21909d;

        /* renamed from: e */
        public boolean f21910e;

        /* renamed from: c */
        public final List<AbstractC7134d0.C7135a> f21908c = new ArrayList();

        /* renamed from: b */
        public final Object f21907b = new Object();

        public C5740c(AbstractC7134d0 d0Var, boolean z) {
            this.f21906a = new MaskingMediaSource(d0Var, z);
        }

        @Override // tencent.p679v4.MediaSourceInfoHolder
        /* renamed from: a */
        public Object mo2718a() {
            return this.f21907b;
        }

        @Override // tencent.p679v4.MediaSourceInfoHolder
        /* renamed from: b */
        public Timeline mo2717b() {
            return this.f21906a.f27235n;
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: tencent.v4.j1$d */
    /* loaded from: classes.dex */
    public interface AbstractC5741d {
    }

    public MediaSourceList(AbstractC5741d dVar, AnalyticsCollector f1Var, Handler handler) {
        this.f21892d = dVar;
        MediaSourceEventListener.C7138a aVar = new MediaSourceEventListener.C7138a();
        this.f21893e = aVar;
        DrmSessionEventListener.C1030a aVar2 = new DrmSessionEventListener.C1030a();
        this.f21894f = aVar2;
        if (f1Var != null) {
            aVar.f27013c.add(new MediaSourceEventListener.C7138a.C7139a(handler, f1Var));
            aVar2.f5852c.add(new DrmSessionEventListener.C1030a.C1031a(handler, f1Var));
        }
    }

    /* renamed from: a */
    public Timeline m2799a(int i, List<C5740c> list, ShuffleOrder n0Var) {
        if (!list.isEmpty()) {
            this.f21897i = n0Var;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                C5740c cVar = list.get(i2 - i);
                if (i2 > 0) {
                    C5740c cVar2 = this.f21889a.get(i2 - 1);
                    MaskingMediaSource.C7168a aVar = cVar2.f21906a.f27235n;
                    cVar.f21909d = aVar.mo191p() + cVar2.f21909d;
                    cVar.f21910e = false;
                    cVar.f21908c.clear();
                } else {
                    cVar.f21909d = 0;
                    cVar.f21910e = false;
                    cVar.f21908c.clear();
                }
                m2798b(i2, cVar.f21906a.f27235n.mo191p());
                this.f21889a.add(i2, cVar);
                this.f21891c.put(cVar.f21907b, cVar);
                if (this.f21898j) {
                    m2793g(cVar);
                    if (this.f21890b.isEmpty()) {
                        this.f21896h.add(cVar);
                    } else {
                        C5739b bVar = this.f21895g.get(cVar);
                        if (bVar != null) {
                            bVar.f21903a.mo267q(bVar.f21904b);
                        }
                    }
                }
            }
        }
        return m2797c();
    }

    /* renamed from: b */
    public final void m2798b(int i, int i2) {
        while (i < this.f21889a.size()) {
            this.f21889a.get(i).f21909d += i2;
            i++;
        }
    }

    /* renamed from: c */
    public Timeline m2797c() {
        if (this.f21889a.isEmpty()) {
            return Timeline.f22261a;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.f21889a.size(); i2++) {
            C5740c cVar = this.f21889a.get(i2);
            cVar.f21909d = i;
            i += cVar.f21906a.f27235n.mo191p();
        }
        return new PlaylistTimeline(this.f21889a, this.f21897i);
    }

    /* renamed from: d */
    public final void m2796d() {
        Iterator<C5740c> it = this.f21896h.iterator();
        while (it.hasNext()) {
            C5740c next = it.next();
            if (next.f21908c.isEmpty()) {
                C5739b bVar = this.f21895g.get(next);
                if (bVar != null) {
                    bVar.f21903a.mo267q(bVar.f21904b);
                }
                it.remove();
            }
        }
    }

    /* renamed from: e */
    public int m2795e() {
        return this.f21889a.size();
    }

    /* renamed from: f */
    public final void m2794f(C5740c cVar) {
        if (cVar.f21910e && cVar.f21908c.isEmpty()) {
            C5739b remove = this.f21895g.remove(cVar);
            Objects.requireNonNull(remove);
            remove.f21903a.mo270j(remove.f21904b);
            remove.f21903a.mo268n(remove.f21905c);
            remove.f21903a.mo273c(remove.f21905c);
            this.f21896h.remove(cVar);
        }
    }

    /* renamed from: g */
    public final void m2793g(C5740c cVar) {
        MaskingMediaSource zVar = cVar.f21906a;
        AbstractC7134d0.AbstractC7136b b0Var = new AbstractC7134d0.AbstractC7136b() { // from class: tencent.v4.b0
            @Override // tencent.p804z5.AbstractC7134d0.AbstractC7136b
            /* renamed from: a */
            public final void mo357a(AbstractC7134d0 d0Var, Timeline z1Var) {
                ((SystemHandlerWrapper) ((C5768v0) MediaSourceList.this.f21892d).f22076g).m669e(22);
            }
        };
        C5738a aVar = new C5738a(cVar);
        this.f21895g.put(cVar, new C5739b(zVar, b0Var, aVar));
        Handler handler = new Handler(C6958m0.m609t(), null);
        Objects.requireNonNull(zVar);
        MediaSourceEventListener.C7138a aVar2 = zVar.f27162c;
        Objects.requireNonNull(aVar2);
        aVar2.f27013c.add(new MediaSourceEventListener.C7138a.C7139a(handler, aVar));
        Handler handler2 = new Handler(C6958m0.m609t(), null);
        DrmSessionEventListener.C1030a aVar3 = zVar.f27163d;
        Objects.requireNonNull(aVar3);
        aVar3.f5852c.add(new DrmSessionEventListener.C1030a.C1031a(handler2, aVar));
        zVar.mo272h(b0Var, this.f21899k);
    }

    /* renamed from: h */
    public void m2792h(MediaPeriod b0Var) {
        C5740c remove = this.f21890b.remove(b0Var);
        Objects.requireNonNull(remove);
        remove.f21906a.mo200f(b0Var);
        remove.f21908c.remove(((MaskingMediaPeriod) b0Var).f27224a);
        if (!this.f21890b.isEmpty()) {
            m2796d();
        }
        m2794f(remove);
    }

    /* renamed from: i */
    public final void m2791i(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C5740c remove = this.f21889a.remove(i3);
            this.f21891c.remove(remove.f21907b);
            m2798b(i3, -remove.f21906a.f27235n.mo191p());
            remove.f21910e = true;
            if (this.f21898j) {
                m2794f(remove);
            }
        }
    }
}
