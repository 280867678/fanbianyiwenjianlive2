package tencent.p056b5;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p056b5.DefaultDrmSessionManager;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.DrmSession;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.ExoMediaDrm;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p681v6.C5817h0;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p774y6.AbstractC6957l;
import tencent.p774y6.C6958m0;
import tencent.p774y6.CopyOnWriteMultiset;
import tencent.p774y6.Log;
import tencent.p804z5.LoadEventInfo;

/* renamed from: tencent.b5.r */
/* loaded from: classes.dex */
public class DefaultDrmSession implements DrmSession {

    /* renamed from: a */
    public final List<DrmInitData.C1027b> f5781a;

    /* renamed from: b */
    public final ExoMediaDrm f5782b;

    /* renamed from: c */
    public final AbstractC1013a f5783c;

    /* renamed from: d */
    public final AbstractC1014b f5784d;

    /* renamed from: e */
    public final int f5785e;

    /* renamed from: f */
    public final boolean f5786f;

    /* renamed from: g */
    public final boolean f5787g;

    /* renamed from: h */
    public final HashMap<String, String> f5788h;

    /* renamed from: i */
    public final CopyOnWriteMultiset<DrmSessionEventListener.C1030a> f5789i;

    /* renamed from: j */
    public final LoadErrorHandlingPolicy f5790j;

    /* renamed from: k */
    public final MediaDrmCallback f5791k;

    /* renamed from: l */
    public final UUID f5792l;

    /* renamed from: m */
    public final HandlerC1017e f5793m;

    /* renamed from: n */
    public int f5794n;

    /* renamed from: o */
    public int f5795o;

    /* renamed from: p */
    public HandlerThread f5796p;

    /* renamed from: q */
    public HandlerC1015c f5797q;

    /* renamed from: r */
    public ExoMediaCrypto f5798r;

    /* renamed from: s */
    public DrmSession.C1029a f5799s;

    /* renamed from: t */
    public byte[] f5800t;

    /* renamed from: u */
    public byte[] f5801u;

    /* renamed from: v */
    public ExoMediaDrm.C0995a f5802v;

    /* renamed from: w */
    public ExoMediaDrm.C0998d f5803w;

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: tencent.b5.r$a */
    /* loaded from: classes.dex */
    public interface AbstractC1013a {
    }

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: tencent.b5.r$b */
    /* loaded from: classes.dex */
    public interface AbstractC1014b {
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: tencent.b5.r$c */
    /* loaded from: classes.dex */
    public class HandlerC1015c extends Handler {

        /* renamed from: a */
        public boolean f5804a;

        public HandlerC1015c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public void m9780a(int i, Object obj, boolean z) {
            obtainMessage(i, new C1016d(LoadEventInfo.m221a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable, java.lang.Exception] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r11) {
            /*
                Method dump skipped, instructions count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.DefaultDrmSession.HandlerC1015c.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: tencent.b5.r$d */
    /* loaded from: classes.dex */
    public static final class C1016d {

        /* renamed from: a */
        public final long f5805a;

        /* renamed from: b */
        public final boolean f5806b;

        /* renamed from: c */
        public final long f5807c;

        /* renamed from: d */
        public final Object f5808d;

        /* renamed from: e */
        public int f5809e;

        public C1016d(long j, boolean z, long j2, Object obj) {
            this.f5805a = j;
            this.f5806b = z;
            this.f5807c = j2;
            this.f5808d = obj;
        }
    }

    /* compiled from: DefaultDrmSession.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: tencent.b5.r$e */
    /* loaded from: classes.dex */
    public class HandlerC1017e extends Handler {
        public HandlerC1017e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession rVar = DefaultDrmSession.this;
                if (obj != rVar.f5803w) {
                    return;
                }
                if (rVar.f5794n == 2 || rVar.m9787i()) {
                    rVar.f5803w = null;
                    if (obj2 instanceof Exception) {
                        ((DefaultDrmSessionManager.C1024f) rVar.f5783c).m9771a((Exception) obj2);
                        return;
                    }
                    try {
                        rVar.f5782b.mo9739i((byte[]) obj2);
                        DefaultDrmSessionManager.C1024f fVar = (DefaultDrmSessionManager.C1024f) rVar.f5783c;
                        fVar.f5837b = null;
                        ImmutableList r = ImmutableList.m9427r(fVar.f5836a);
                        fVar.f5836a.clear();
                        AbstractIndexedListIterator s = r.listIterator();
                        while (s.hasNext()) {
                            DefaultDrmSession rVar2 = (DefaultDrmSession) s.next();
                            if (rVar2.m9784l()) {
                                rVar2.m9788h(true);
                            }
                        }
                    } catch (Exception e) {
                        ((DefaultDrmSessionManager.C1024f) rVar.f5783c).m9771a(e);
                    }
                }
            } else if (i == 1) {
                DefaultDrmSession rVar3 = DefaultDrmSession.this;
                if (obj == rVar3.f5802v && rVar3.m9787i()) {
                    rVar3.f5802v = null;
                    if (obj2 instanceof Exception) {
                        rVar3.m9785k((Exception) obj2);
                        return;
                    }
                    try {
                        byte[] bArr = (byte[]) obj2;
                        if (rVar3.f5785e == 3) {
                            ExoMediaDrm c0Var = rVar3.f5782b;
                            byte[] bArr2 = rVar3.f5801u;
                            int i2 = C6958m0.f26345a;
                            c0Var.mo9742f(bArr2, bArr);
                            rVar3.m9789g(C0992a.f5737a);
                            return;
                        }
                        byte[] f = rVar3.f5782b.mo9742f(rVar3.f5800t, bArr);
                        int i3 = rVar3.f5785e;
                        if (!((i3 != 2 && (i3 != 0 || rVar3.f5801u == null)) || f == null || f.length == 0)) {
                            rVar3.f5801u = f;
                        }
                        rVar3.f5794n = 4;
                        rVar3.m9789g(C1011p.f5779a);
                    } catch (Exception e2) {
                        rVar3.m9785k(e2);
                    }
                }
            }
        }
    }

    /* compiled from: DefaultDrmSession.java */
    /* renamed from: tencent.b5.r$f */
    /* loaded from: classes.dex */
    public static final class C1018f extends IOException {
        public C1018f(Throwable th) {
            super(th);
        }
    }

    public DefaultDrmSession(UUID uuid, ExoMediaDrm c0Var, AbstractC1013a aVar, AbstractC1014b bVar, List<DrmInitData.C1027b> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback h0Var, Looper looper, LoadErrorHandlingPolicy wVar) {
        if (i == 1 || i == 3) {
            Objects.requireNonNull(bArr);
        }
        this.f5792l = uuid;
        this.f5783c = aVar;
        this.f5784d = bVar;
        this.f5782b = c0Var;
        this.f5785e = i;
        this.f5786f = z;
        this.f5787g = z2;
        if (bArr != null) {
            this.f5801u = bArr;
            this.f5781a = null;
        } else {
            Objects.requireNonNull(list);
            this.f5781a = Collections.unmodifiableList(list);
        }
        this.f5788h = hashMap;
        this.f5791k = h0Var;
        this.f5789i = new CopyOnWriteMultiset<>();
        this.f5790j = wVar;
        this.f5794n = 2;
        this.f5793m = new HandlerC1017e(looper);
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: a */
    public boolean mo9764a() {
        return this.f5786f;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: b */
    public void mo9763b(DrmSessionEventListener.C1030a aVar) {
        boolean z = false;
        C5817h0.m2426r(this.f5795o >= 0);
        if (aVar != null) {
            CopyOnWriteMultiset<DrmSessionEventListener.C1030a> mVar = this.f5789i;
            synchronized (mVar.f26341a) {
                ArrayList arrayList = new ArrayList(mVar.f26344d);
                arrayList.add(aVar);
                mVar.f26344d = Collections.unmodifiableList(arrayList);
                Integer num = mVar.f26342b.get(aVar);
                if (num == null) {
                    HashSet hashSet = new HashSet(mVar.f26343c);
                    hashSet.add(aVar);
                    mVar.f26343c = Collections.unmodifiableSet(hashSet);
                }
                mVar.f26342b.put(aVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.f5795o + 1;
        this.f5795o = i;
        if (i == 1) {
            if (this.f5794n == 2) {
                z = true;
            }
            C5817h0.m2426r(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f5796p = handlerThread;
            handlerThread.start();
            this.f5797q = new HandlerC1015c(this.f5796p.getLooper());
            if (m9784l()) {
                m9788h(true);
            }
        } else if (aVar != null && m9787i() && this.f5789i.m653f(aVar) == 1) {
            aVar.m9755d(this.f5794n);
        }
        DefaultDrmSessionManager.C1025g gVar = (DefaultDrmSessionManager.C1025g) this.f5784d;
        DefaultDrmSessionManager sVar = DefaultDrmSessionManager.this;
        if (sVar.f5820l != -9223372036854775807L) {
            sVar.f5823o.remove(this);
            Handler handler = DefaultDrmSessionManager.this.f5829u;
            Objects.requireNonNull(handler);
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: c */
    public void mo9762c(DrmSessionEventListener.C1030a aVar) {
        C5817h0.m2426r(this.f5795o > 0);
        int i = this.f5795o - 1;
        this.f5795o = i;
        if (i == 0) {
            this.f5794n = 0;
            HandlerC1017e eVar = this.f5793m;
            int i2 = C6958m0.f26345a;
            eVar.removeCallbacksAndMessages(null);
            HandlerC1015c cVar = this.f5797q;
            synchronized (cVar) {
                cVar.removeCallbacksAndMessages(null);
                cVar.f5804a = true;
            }
            this.f5797q = null;
            this.f5796p.quit();
            this.f5796p = null;
            this.f5798r = null;
            this.f5799s = null;
            this.f5802v = null;
            this.f5803w = null;
            byte[] bArr = this.f5800t;
            if (bArr != null) {
                this.f5782b.mo9744d(bArr);
                this.f5800t = null;
            }
        }
        if (aVar != null) {
            CopyOnWriteMultiset<DrmSessionEventListener.C1030a> mVar = this.f5789i;
            synchronized (mVar.f26341a) {
                Integer num = mVar.f26342b.get(aVar);
                if (num != null) {
                    ArrayList arrayList = new ArrayList(mVar.f26344d);
                    arrayList.remove(aVar);
                    mVar.f26344d = Collections.unmodifiableList(arrayList);
                    if (num.intValue() == 1) {
                        mVar.f26342b.remove(aVar);
                        HashSet hashSet = new HashSet(mVar.f26343c);
                        hashSet.remove(aVar);
                        mVar.f26343c = Collections.unmodifiableSet(hashSet);
                    } else {
                        mVar.f26342b.put(aVar, Integer.valueOf(num.intValue() - 1));
                    }
                }
            }
            if (this.f5789i.m653f(aVar) == 0) {
                aVar.m9753f();
            }
        }
        AbstractC1014b bVar = this.f5784d;
        int i3 = this.f5795o;
        DefaultDrmSessionManager.C1025g gVar = (DefaultDrmSessionManager.C1025g) bVar;
        if (i3 == 1) {
            DefaultDrmSessionManager sVar = DefaultDrmSessionManager.this;
            if (sVar.f5824p > 0 && sVar.f5820l != -9223372036854775807L) {
                sVar.f5823o.add(this);
                Handler handler = DefaultDrmSessionManager.this.f5829u;
                Objects.requireNonNull(handler);
                handler.postAtTime(new Runnable() { // from class: tencent.b5.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultDrmSession.this.mo9762c(null);
                    }
                }, this, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f5820l);
                DefaultDrmSessionManager.this.m9773k();
            }
        }
        if (i3 == 0) {
            DefaultDrmSessionManager.this.f5821m.remove(this);
            DefaultDrmSessionManager sVar2 = DefaultDrmSessionManager.this;
            if (sVar2.f5826r == this) {
                sVar2.f5826r = null;
            }
            if (sVar2.f5827s == this) {
                sVar2.f5827s = null;
            }
            DefaultDrmSessionManager.C1024f fVar = sVar2.f5817i;
            fVar.f5836a.remove(this);
            if (fVar.f5837b == this) {
                fVar.f5837b = null;
                if (!fVar.f5836a.isEmpty()) {
                    DefaultDrmSession next = fVar.f5836a.iterator().next();
                    fVar.f5837b = next;
                    next.m9782n();
                }
            }
            DefaultDrmSessionManager sVar3 = DefaultDrmSessionManager.this;
            if (sVar3.f5820l != -9223372036854775807L) {
                Handler handler2 = sVar3.f5829u;
                Objects.requireNonNull(handler2);
                handler2.removeCallbacksAndMessages(this);
                DefaultDrmSessionManager.this.f5823o.remove(this);
            }
        }
        DefaultDrmSessionManager.this.m9773k();
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: d */
    public final UUID mo9761d() {
        return this.f5792l;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: e */
    public final ExoMediaCrypto mo9760e() {
        return this.f5798r;
    }

    @Override // tencent.p056b5.DrmSession
    /* renamed from: f */
    public final DrmSession.C1029a mo9759f() {
        if (this.f5794n == 1) {
            return this.f5799s;
        }
        return null;
    }

    /* renamed from: g */
    public final void m9789g(AbstractC6957l<DrmSessionEventListener.C1030a> lVar) {
        Set<DrmSessionEventListener.C1030a> set;
        CopyOnWriteMultiset<DrmSessionEventListener.C1030a> mVar = this.f5789i;
        synchronized (mVar.f26341a) {
            set = mVar.f26343c;
        }
        for (DrmSessionEventListener.C1030a aVar : set) {
            lVar.accept(aVar);
        }
    }

    @Override // tencent.p056b5.DrmSession
    public final int getState() {
        return this.f5794n;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:36|63|37|(6:39|41|65|42|(1:44)|45)|40|41|65|42|(0)|45) */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098 A[Catch: NumberFormatException -> 0x009c, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x009c, blocks: (B:42:0x0090, B:44:0x0098), top: B:65:0x0090 }] */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"sessionId"})
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9788h(boolean r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.DefaultDrmSession.m9788h(boolean):void");
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: i */
    public final boolean m9787i() {
        int i = this.f5794n;
        return i == 3 || i == 4;
    }

    /* renamed from: j */
    public final void m9786j(final Exception exc) {
        this.f5799s = new DrmSession.C1029a(exc);
        Log.m585b("DefaultDrmSession", "DRM session error", exc);
        m9789g(new AbstractC6957l() { // from class: tencent.b5.b
            @Override // tencent.p774y6.AbstractC6957l
            public final void accept(Object obj) {
                ((DrmSessionEventListener.C1030a) obj).m9754e(exc);
            }
        });
        if (this.f5794n != 4) {
            this.f5794n = 1;
        }
    }

    /* renamed from: k */
    public final void m9785k(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            DefaultDrmSessionManager.C1024f fVar = (DefaultDrmSessionManager.C1024f) this.f5783c;
            fVar.f5836a.add(this);
            if (fVar.f5837b == null) {
                fVar.f5837b = this;
                m9782n();
                return;
            }
            return;
        }
        m9786j(exc);
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    /* renamed from: l */
    public final boolean m9784l() {
        if (m9787i()) {
            return true;
        }
        try {
            byte[] k = this.f5782b.mo9737k();
            this.f5800t = k;
            this.f5798r = this.f5782b.mo9741g(k);
            this.f5794n = 3;
            m9789g(new AbstractC6957l() { // from class: tencent.b5.c
                @Override // tencent.p774y6.AbstractC6957l
                public final void accept(Object obj) {
                    ((DrmSessionEventListener.C1030a) obj).m9755d(r1);
                }
            });
            Objects.requireNonNull(this.f5800t);
            return true;
        } catch (NotProvisionedException unused) {
            DefaultDrmSessionManager.C1024f fVar = (DefaultDrmSessionManager.C1024f) this.f5783c;
            fVar.f5836a.add(this);
            if (fVar.f5837b != null) {
                return false;
            }
            fVar.f5837b = this;
            m9782n();
            return false;
        } catch (Exception e) {
            m9786j(e);
            return false;
        }
    }

    /* renamed from: m */
    public final void m9783m(byte[] bArr, int i, boolean z) {
        try {
            ExoMediaDrm.C0995a j = this.f5782b.mo9738j(bArr, this.f5781a, i, this.f5788h);
            this.f5802v = j;
            HandlerC1015c cVar = this.f5797q;
            int i2 = C6958m0.f26345a;
            Objects.requireNonNull(j);
            cVar.m9780a(1, j, z);
        } catch (Exception e) {
            m9785k(e);
        }
    }

    /* renamed from: n */
    public void m9782n() {
        ExoMediaDrm.C0998d h = this.f5782b.mo9740h();
        this.f5803w = h;
        HandlerC1015c cVar = this.f5797q;
        int i = C6958m0.f26345a;
        Objects.requireNonNull(h);
        cVar.m9780a(0, h, true);
    }

    /* renamed from: o */
    public Map<String, String> m9781o() {
        byte[] bArr = this.f5800t;
        if (bArr == null) {
            return null;
        }
        return this.f5782b.mo9745c(bArr);
    }
}
