package tencent.p056b5;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p056b5.DefaultDrmSession;
import tencent.p056b5.DefaultDrmSessionManager;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.DrmSession;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.ExoMediaDrm;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableSet;
import tencent.p092c9.RegularImmutableList;
import tencent.p679v4.C;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;
import tencent.p774y6.MimeTypes;

/* renamed from: tencent.b5.s */
/* loaded from: classes.dex */
public class DefaultDrmSessionManager implements DrmSessionManager {

    /* renamed from: b */
    public final UUID f5810b;

    /* renamed from: c */
    public final ExoMediaDrm.AbstractC0997c f5811c;

    /* renamed from: d */
    public final MediaDrmCallback f5812d;

    /* renamed from: e */
    public final HashMap<String, String> f5813e;

    /* renamed from: f */
    public final boolean f5814f;

    /* renamed from: g */
    public final int[] f5815g;

    /* renamed from: h */
    public final boolean f5816h;

    /* renamed from: j */
    public final LoadErrorHandlingPolicy f5818j;

    /* renamed from: l */
    public final long f5820l;

    /* renamed from: p */
    public int f5824p;

    /* renamed from: q */
    public ExoMediaDrm f5825q;

    /* renamed from: r */
    public DefaultDrmSession f5826r;

    /* renamed from: s */
    public DefaultDrmSession f5827s;

    /* renamed from: t */
    public Looper f5828t;

    /* renamed from: u */
    public Handler f5829u;

    /* renamed from: w */
    public byte[] f5831w;

    /* renamed from: x */
    public volatile HandlerC1021c f5832x;

    /* renamed from: i */
    public final C1024f f5817i = new C1024f();

    /* renamed from: k */
    public final C1025g f5819k = new C1025g(null);

    /* renamed from: v */
    public int f5830v = 0;

    /* renamed from: m */
    public final List<DefaultDrmSession> f5821m = new ArrayList();

    /* renamed from: n */
    public final Set<C1023e> f5822n = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: o */
    public final Set<DefaultDrmSession> f5823o = Collections.newSetFromMap(new IdentityHashMap());

    /* compiled from: DefaultDrmSessionManager.java */
    /* renamed from: tencent.b5.s$b */
    /* loaded from: classes.dex */
    public class C1020b implements ExoMediaDrm.AbstractC0996b {
        public C1020b(C1019a aVar) {
        }
    }

    /* compiled from: DefaultDrmSessionManager.java */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: tencent.b5.s$c */
    /* loaded from: classes.dex */
    public class HandlerC1021c extends Handler {
        public HandlerC1021c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr != null) {
                for (DefaultDrmSession rVar : DefaultDrmSessionManager.this.f5821m) {
                    if (Arrays.equals(rVar.f5800t, bArr)) {
                        if (message.what == 2 && rVar.f5785e == 0 && rVar.f5794n == 4) {
                            int i = C6958m0.f26345a;
                            rVar.m9788h(false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: DefaultDrmSessionManager.java */
    /* renamed from: tencent.b5.s$d */
    /* loaded from: classes.dex */
    public static final class C1022d extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C1022d(java.util.UUID r2, tencent.p056b5.DefaultDrmSessionManager.C1019a r3) {
            /*
                r1 = this;
                java.lang.String r2 = java.lang.String.valueOf(r2)
                int r3 = r2.length()
                int r3 = r3 + 29
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>(r3)
                java.lang.String r3 = "Media does not support uuid: "
                r0.append(r3)
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.DefaultDrmSessionManager.C1022d.<init>(java.util.UUID, tencent.b5.s$a):void");
        }
    }

    /* compiled from: DefaultDrmSessionManager.java */
    /* renamed from: tencent.b5.s$e */
    /* loaded from: classes.dex */
    public class C1023e implements DrmSessionManager.AbstractC1033b {

        /* renamed from: b */
        public final DrmSessionEventListener.C1030a f5833b;

        /* renamed from: c */
        public DrmSession f5834c;

        /* renamed from: d */
        public boolean f5835d;

        public C1023e(DrmSessionEventListener.C1030a aVar) {
            this.f5833b = aVar;
        }

        @Override // tencent.p056b5.DrmSessionManager.AbstractC1033b
        public void release() {
            Handler handler = DefaultDrmSessionManager.this.f5829u;
            Objects.requireNonNull(handler);
            C6958m0.m639N(handler, new RunnableC0999d(this));
        }
    }

    /* compiled from: DefaultDrmSessionManager.java */
    /* renamed from: tencent.b5.s$f */
    /* loaded from: classes.dex */
    public class C1024f implements DefaultDrmSession.AbstractC1013a {

        /* renamed from: a */
        public final Set<DefaultDrmSession> f5836a = new HashSet();

        /* renamed from: b */
        public DefaultDrmSession f5837b;

        /* renamed from: a */
        public void m9771a(Exception exc) {
            this.f5837b = null;
            ImmutableList r = ImmutableList.m9427r(this.f5836a);
            this.f5836a.clear();
            AbstractIndexedListIterator s = r.listIterator();
            while (s.hasNext()) {
                ((DefaultDrmSession) s.next()).m9786j(exc);
            }
        }
    }

    /* compiled from: DefaultDrmSessionManager.java */
    /* renamed from: tencent.b5.s$g */
    /* loaded from: classes.dex */
    public class C1025g implements DefaultDrmSession.AbstractC1014b {
        public C1025g(C1019a aVar) {
        }
    }

    public DefaultDrmSessionManager(UUID uuid, ExoMediaDrm.AbstractC0997c cVar, MediaDrmCallback h0Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, LoadErrorHandlingPolicy wVar, long j, C1019a aVar) {
        Objects.requireNonNull(uuid);
        C5817h0.m2457g(!C.f21913b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f5810b = uuid;
        this.f5811c = cVar;
        this.f5812d = h0Var;
        this.f5813e = hashMap;
        this.f5814f = z;
        this.f5815g = iArr;
        this.f5816h = z2;
        this.f5818j = wVar;
        this.f5820l = j;
    }

    /* renamed from: f */
    public static boolean m9778f(DrmSession vVar) {
        DefaultDrmSession rVar = (DefaultDrmSession) vVar;
        if (rVar.f5794n == 1) {
            if (C6958m0.f26345a < 19) {
                return true;
            }
            DrmSession.C1029a f = rVar.mo9759f();
            Objects.requireNonNull(f);
            if (f.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static List<DrmInitData.C1027b> m9775i(DrmInitData uVar, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(uVar.f5844d);
        for (int i = 0; i < uVar.f5844d; i++) {
            DrmInitData.C1027b bVar = uVar.f5841a[i];
            if ((bVar.m9765c(uuid) || (C.f21914c.equals(uuid) && bVar.m9765c(C.f21913b))) && (bVar.f5849e != null || z)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // tencent.p056b5.DrmSessionManager
    /* renamed from: a */
    public DrmSessionManager.AbstractC1033b mo9751a(Looper looper, DrmSessionEventListener.C1030a aVar, final Format y0Var) {
        C5817h0.m2426r(this.f5824p > 0);
        m9774j(looper);
        final C1023e eVar = new C1023e(aVar);
        Handler handler = this.f5829u;
        Objects.requireNonNull(handler);
        handler.post(new Runnable() { // from class: tencent.b5.e
            @Override // java.lang.Runnable
            public final void run() {
                DefaultDrmSessionManager.C1023e eVar2 = DefaultDrmSessionManager.C1023e.this;
                Format y0Var2 = y0Var;
                DefaultDrmSessionManager sVar = DefaultDrmSessionManager.this;
                if (sVar.f5824p != 0 && !eVar2.f5835d) {
                    Looper looper2 = sVar.f5828t;
                    Objects.requireNonNull(looper2);
                    eVar2.f5834c = sVar.m9779d(looper2, eVar2.f5833b, y0Var2, false);
                    DefaultDrmSessionManager.this.f5822n.add(eVar2);
                }
            }
        });
        return eVar;
    }

    @Override // tencent.p056b5.DrmSessionManager
    /* renamed from: b */
    public DrmSession mo9749b(Looper looper, DrmSessionEventListener.C1030a aVar, Format y0Var) {
        C5817h0.m2426r(this.f5824p > 0);
        m9774j(looper);
        return m9779d(looper, aVar, y0Var, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // tencent.p056b5.DrmSessionManager
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Class<? extends tencent.p056b5.ExoMediaCrypto> mo9748c(tencent.p679v4.Format r7) {
        /*
            r6 = this;
            tencent.b5.c0 r0 = r6.f5825q
            java.util.Objects.requireNonNull(r0)
            java.lang.Class r0 = r0.mo9747a()
            tencent.b5.u r1 = r7.f22208o
            r2 = 0
            if (r1 != 0) goto L2a
            java.lang.String r7 = r7.f22205l
            int r7 = tencent.p774y6.MimeTypes.m569i(r7)
            int[] r1 = r6.f5815g
            int r3 = tencent.p774y6.C6958m0.f26345a
        L18:
            int r3 = r1.length
            r4 = -1
            if (r2 >= r3) goto L24
            r3 = r1[r2]
            if (r3 != r7) goto L21
            goto L25
        L21:
            int r2 = r2 + 1
            goto L18
        L24:
            r2 = r4
        L25:
            if (r2 == r4) goto L28
            goto L29
        L28:
            r0 = 0
        L29:
            return r0
        L2a:
            byte[] r7 = r6.f5831w
            r3 = 1
            if (r7 == 0) goto L30
            goto L9d
        L30:
            java.util.UUID r7 = r6.f5810b
            java.util.List r7 = m9775i(r1, r7, r3)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L70
            int r7 = r1.f5844d
            if (r7 != r3) goto L9e
            tencent.b5.u$b[] r7 = r1.f5841a
            r7 = r7[r2]
            java.util.UUID r4 = tencent.p679v4.C.f21913b
            boolean r7 = r7.m9765c(r4)
            if (r7 == 0) goto L9e
            java.util.UUID r7 = r6.f5810b
            java.lang.String r7 = java.lang.String.valueOf(r7)
            int r4 = r7.length()
            int r4 = r4 + 72
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            java.lang.String r4 = "DrmInitData only contains common PSSH SchemeData. Assuming support for: "
            r5.append(r4)
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            java.lang.String r4 = "DefaultDrmSessionMgr"
            android.util.Log.w(r4, r7)
        L70:
            java.lang.String r7 = r1.f5843c
            if (r7 == 0) goto L9d
            java.lang.String r1 = "cenc"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L7d
            goto L9d
        L7d:
            java.lang.String r1 = "cbcs"
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L8c
            int r7 = tencent.p774y6.C6958m0.f26345a
            r1 = 25
            if (r7 < r1) goto L9e
            goto L9d
        L8c:
            java.lang.String r1 = "cbc1"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L9e
            java.lang.String r1 = "cens"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L9d
            goto L9e
        L9d:
            r2 = r3
        L9e:
            if (r2 == 0) goto La1
            goto La3
        La1:
            java.lang.Class<tencent.b5.k0> r0 = tencent.p056b5.UnsupportedMediaCrypto.class
        La3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.DefaultDrmSessionManager.mo9748c(tencent.v4.y0):java.lang.Class");
    }

    /* renamed from: d */
    public final DrmSession m9779d(Looper looper, DrmSessionEventListener.C1030a aVar, Format y0Var, boolean z) {
        List<DrmInitData.C1027b> list;
        if (this.f5832x == null) {
            this.f5832x = new HandlerC1021c(looper);
        }
        DrmInitData uVar = y0Var.f22208o;
        int i = 0;
        DefaultDrmSession rVar = null;
        if (uVar == null) {
            int i2 = MimeTypes.m569i(y0Var.f22205l);
            ExoMediaDrm c0Var = this.f5825q;
            Objects.requireNonNull(c0Var);
            if (FrameworkMediaCrypto.class.equals(c0Var.mo9747a()) && FrameworkMediaCrypto.f5746d) {
                return null;
            }
            int[] iArr = this.f5815g;
            int i3 = C6958m0.f26345a;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                } else if (iArr[i] == i2) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || UnsupportedMediaCrypto.class.equals(c0Var.mo9747a())) {
                return null;
            }
            DefaultDrmSession rVar2 = this.f5826r;
            if (rVar2 == null) {
                AbstractIndexedListIterator<Object> aVar2 = ImmutableList.f6743b;
                DefaultDrmSession h = m9776h(RegularImmutableList.f6711e, true, null, z);
                this.f5821m.add(h);
                this.f5826r = h;
            } else {
                rVar2.mo9763b(null);
            }
            return this.f5826r;
        }
        if (this.f5831w == null) {
            list = m9775i(uVar, this.f5810b, false);
            if (((ArrayList) list).isEmpty()) {
                C1022d dVar = new C1022d(this.f5810b, null);
                Log.m585b("DefaultDrmSessionMgr", "DRM error", dVar);
                if (aVar != null) {
                    aVar.m9754e(dVar);
                }
                return new ErrorStateDrmSession(new DrmSession.C1029a(dVar));
            }
        } else {
            list = null;
        }
        if (this.f5814f) {
            Iterator<DefaultDrmSession> it = this.f5821m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (C6958m0.m628a(next.f5781a, list)) {
                    rVar = next;
                    break;
                }
            }
        } else {
            rVar = this.f5827s;
        }
        if (rVar == null) {
            rVar = m9776h(list, false, aVar, z);
            if (!this.f5814f) {
                this.f5827s = rVar;
            }
            this.f5821m.add(rVar);
        } else {
            rVar.mo9763b(aVar);
        }
        return rVar;
    }

    @Override // tencent.p056b5.DrmSessionManager
    /* renamed from: e */
    public final void mo9750e() {
        int i = this.f5824p;
        this.f5824p = i + 1;
        if (i == 0) {
            if (this.f5825q == null) {
                ExoMediaDrm a = this.f5811c.mo9790a(this.f5810b);
                this.f5825q = a;
                a.mo9743e(new C1020b(null));
            } else if (this.f5820l != -9223372036854775807L) {
                for (int i2 = 0; i2 < this.f5821m.size(); i2++) {
                    this.f5821m.get(i2).mo9763b(null);
                }
            }
        }
    }

    /* renamed from: g */
    public final DefaultDrmSession m9777g(List<DrmInitData.C1027b> list, boolean z, DrmSessionEventListener.C1030a aVar) {
        Objects.requireNonNull(this.f5825q);
        UUID uuid = this.f5810b;
        ExoMediaDrm c0Var = this.f5825q;
        C1024f fVar = this.f5817i;
        C1025g gVar = this.f5819k;
        int i = this.f5830v;
        byte[] bArr = this.f5831w;
        HashMap<String, String> hashMap = this.f5813e;
        MediaDrmCallback h0Var = this.f5812d;
        Looper looper = this.f5828t;
        Objects.requireNonNull(looper);
        DefaultDrmSession rVar = new DefaultDrmSession(uuid, c0Var, fVar, gVar, list, i, this.f5816h | z, z, bArr, hashMap, h0Var, looper, this.f5818j);
        rVar.mo9763b(aVar);
        if (this.f5820l != -9223372036854775807L) {
            rVar.mo9763b(null);
        }
        return rVar;
    }

    /* renamed from: h */
    public final DefaultDrmSession m9776h(List<DrmInitData.C1027b> list, boolean z, DrmSessionEventListener.C1030a aVar, boolean z2) {
        DefaultDrmSession g = m9777g(list, z, aVar);
        if (m9778f(g) && !this.f5823o.isEmpty()) {
            Iterator m = ImmutableSet.m9393q(this.f5823o).iterator();
            while (m.hasNext()) {
                ((DrmSession) m.next()).mo9762c(null);
            }
            g.mo9762c(aVar);
            if (this.f5820l != -9223372036854775807L) {
                g.mo9762c(null);
            }
            g = m9777g(list, z, aVar);
        }
        if (!m9778f(g) || !z2 || this.f5822n.isEmpty()) {
            return g;
        }
        m9772l();
        g.mo9762c(aVar);
        if (this.f5820l != -9223372036854775807L) {
            g.mo9762c(null);
        }
        return m9777g(list, z, aVar);
    }

    @EnsuresNonNull({"this.playbackLooper", "this.playbackHandler"})
    /* renamed from: j */
    public final synchronized void m9774j(Looper looper) {
        Looper looper2 = this.f5828t;
        if (looper2 == null) {
            this.f5828t = looper;
            this.f5829u = new Handler(looper);
        } else {
            C5817h0.m2426r(looper2 == looper);
            Objects.requireNonNull(this.f5829u);
        }
    }

    /* renamed from: k */
    public final void m9773k() {
        if (this.f5825q != null && this.f5824p == 0 && this.f5821m.isEmpty() && this.f5822n.isEmpty()) {
            ExoMediaDrm c0Var = this.f5825q;
            Objects.requireNonNull(c0Var);
            c0Var.release();
            this.f5825q = null;
        }
    }

    /* renamed from: l */
    public final void m9772l() {
        Iterator m = ImmutableSet.m9393q(this.f5822n).iterator();
        while (m.hasNext()) {
            C1023e eVar = (C1023e) m.next();
            Handler handler = DefaultDrmSessionManager.this.f5829u;
            Objects.requireNonNull(handler);
            C6958m0.m639N(handler, new RunnableC0999d(eVar));
        }
    }

    @Override // tencent.p056b5.DrmSessionManager
    public final void release() {
        int i = this.f5824p - 1;
        this.f5824p = i;
        if (i == 0) {
            if (this.f5820l != -9223372036854775807L) {
                ArrayList arrayList = new ArrayList(this.f5821m);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((DefaultDrmSession) arrayList.get(i2)).mo9762c(null);
                }
            }
            m9772l();
            m9773k();
        }
    }
}
