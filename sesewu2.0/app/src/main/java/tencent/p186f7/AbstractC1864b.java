package tencent.p186f7;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import tencent.p090c7.C1255b;
import tencent.p090c7.C1256c;
import tencent.p090c7.C1257d;
import tencent.p558r7.ServiceConnectionC5073z8;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.b */
/* loaded from: classes.dex */
public abstract class AbstractC1864b<T extends IInterface> {

    /* renamed from: u */
    public static final C1256c[] f8944u = new C1256c[0];

    /* renamed from: a */
    public C1880g0 f8945a;

    /* renamed from: b */
    public final Context f8946b;

    /* renamed from: c */
    public final AbstractC1874e f8947c;

    /* renamed from: d */
    public final C1257d f8948d;

    /* renamed from: e */
    public final Handler f8949e;

    /* renamed from: f */
    public final Object f8950f;

    /* renamed from: g */
    public final Object f8951g;
    @GuardedBy("mServiceBrokerLock")

    /* renamed from: h */
    public AbstractC1881h f8952h;

    /* renamed from: i */
    public AbstractC1867c f8953i;
    @GuardedBy("mLock")

    /* renamed from: j */
    public T f8954j;

    /* renamed from: k */
    public final ArrayList<AbstractC1896t<?>> f8955k;
    @GuardedBy("mLock")

    /* renamed from: l */
    public ServiceConnectionC1898v f8956l;
    @GuardedBy("mLock")

    /* renamed from: m */
    public int f8957m;

    /* renamed from: n */
    public final AbstractC1865a f8958n;

    /* renamed from: o */
    public final AbstractC1866b f8959o;

    /* renamed from: p */
    public final int f8960p;

    /* renamed from: q */
    public final String f8961q;

    /* renamed from: r */
    public C1255b f8962r;

    /* renamed from: s */
    public boolean f8963s;

    /* renamed from: t */
    public AtomicInteger f8964t;

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.f7.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1865a {
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.f7.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1866b {
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.f7.b$c */
    /* loaded from: classes.dex */
    public interface AbstractC1867c {
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.f7.b$d */
    /* loaded from: classes.dex */
    public class C1868d implements AbstractC1867c {
        public C1868d() {
        }

        /* renamed from: a */
        public final void m8674a(C1255b bVar) {
            Throwable e;
            if (bVar.f6596b == 0) {
                AbstractC1864b bVar2 = AbstractC1864b.this;
                Objects.requireNonNull(bVar2);
                Set emptySet = Collections.emptySet();
                Bundle bundle = new Bundle();
                C1872d dVar = new C1872d(bVar2.f8960p, null);
                dVar.f8980d = bVar2.f8946b.getPackageName();
                dVar.f8983g = bundle;
                if (emptySet != null) {
                    dVar.f8982f = (Scope[]) emptySet.toArray(new Scope[emptySet.size()]);
                }
                C1256c[] cVarArr = AbstractC1864b.f8944u;
                dVar.f8985i = cVarArr;
                dVar.f8986j = cVarArr;
                try {
                    synchronized (bVar2.f8951g) {
                        AbstractC1881h hVar = bVar2.f8952h;
                        if (hVar != null) {
                            hVar.mo8665s(new BinderC1897u(bVar2, bVar2.f8964t.get()), dVar);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    }
                } catch (DeadObjectException e2) {
                    Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
                    Handler handler = bVar2.f8949e;
                    handler.sendMessage(handler.obtainMessage(6, bVar2.f8964t.get(), 3));
                } catch (RemoteException e3) {
                    e = e3;
                    Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                    int i = bVar2.f8964t.get();
                    Handler handler2 = bVar2.f8949e;
                    handler2.sendMessage(handler2.obtainMessage(1, i, -1, new C1899w(bVar2, 8, null, null)));
                } catch (SecurityException e4) {
                    throw e4;
                } catch (RuntimeException e5) {
                    e = e5;
                    Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                    int i2 = bVar2.f8964t.get();
                    Handler handler22 = bVar2.f8949e;
                    handler22.sendMessage(handler22.obtainMessage(1, i2, -1, new C1899w(bVar2, 8, null, null)));
                }
            } else {
                AbstractC1866b bVar3 = AbstractC1864b.this.f8959o;
                if (bVar3 != null) {
                    ((ServiceConnectionC5073z8) bVar3).m3884a(bVar);
                }
            }
        }
    }

    public AbstractC1864b(Context context, Looper looper, int i, AbstractC1865a aVar, AbstractC1866b bVar, String str) {
        synchronized (AbstractC1874e.f8998a) {
            if (AbstractC1874e.f8999b == null) {
                AbstractC1874e.f8999b = new C1878f0(context.getApplicationContext(), context.getMainLooper());
            }
        }
        C1878f0 f0Var = AbstractC1874e.f8999b;
        C1257d dVar = C1257d.f6603b;
        Objects.requireNonNull(aVar, "null reference");
        Objects.requireNonNull(bVar, "null reference");
        this.f8950f = new Object();
        this.f8951g = new Object();
        this.f8955k = new ArrayList<>();
        this.f8957m = 1;
        this.f8962r = null;
        this.f8963s = false;
        this.f8964t = new AtomicInteger(0);
        C5817h0.m2430p(context, "Context must not be null");
        this.f8946b = context;
        C5817h0.m2430p(looper, "Looper must not be null");
        C5817h0.m2430p(f0Var, "Supervisor must not be null");
        this.f8947c = f0Var;
        C5817h0.m2430p(dVar, "API availability must not be null");
        this.f8948d = dVar;
        this.f8949e = new HandlerC1895s(this, looper);
        this.f8960p = i;
        this.f8958n = aVar;
        this.f8959o = bVar;
        this.f8961q = null;
    }

    /* renamed from: f */
    public static /* bridge */ /* synthetic */ void m8678f(AbstractC1864b bVar, int i) {
        int i2;
        int i3;
        synchronized (bVar.f8950f) {
            i2 = bVar.f8957m;
        }
        if (i2 == 3) {
            bVar.f8963s = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = bVar.f8949e;
        handler.sendMessage(handler.obtainMessage(i3, bVar.f8964t.get(), 16));
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ boolean m8677g(AbstractC1864b bVar, int i, int i2, IInterface iInterface) {
        synchronized (bVar.f8950f) {
            if (bVar.f8957m != i) {
                return false;
            }
            bVar.m8675i(i2, iInterface);
            return true;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        	at java.util.BitSet.or(BitSet.java:940)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:711)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:790)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* renamed from: h */
    public static /* bridge */ /* synthetic */ boolean m8676h(tencent.p186f7.AbstractC1864b r2) {
        /*
            boolean r2 = r2.f8963s
            r0 = 0
            if (r2 == 0) goto L6
            goto L1b
        L6:
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IMeasurementService"
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto Lf
            goto L1b
        Lf:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L17
            goto L1b
        L17:
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L1b
            r0 = 1
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p186f7.AbstractC1864b.m8676h(tencent.f7.b):boolean");
    }

    /* renamed from: a */
    public void m8683a() {
        int a = this.f8948d.m9499a(this.f8946b, 12451000);
        if (a != 0) {
            m8675i(1, null);
            C1868d dVar = new C1868d();
            C5817h0.m2430p(dVar, "Connection progress callbacks cannot be null.");
            this.f8953i = dVar;
            Handler handler = this.f8949e;
            handler.sendMessage(handler.obtainMessage(3, this.f8964t.get(), a, null));
            return;
        }
        C1868d dVar2 = new C1868d();
        C5817h0.m2430p(dVar2, "Connection progress callbacks cannot be null.");
        this.f8953i = dVar2;
        m8675i(2, null);
    }

    /* renamed from: b */
    public final T m8682b() {
        T t;
        synchronized (this.f8950f) {
            try {
                if (this.f8957m == 5) {
                    throw new DeadObjectException();
                } else if (m8681c()) {
                    t = this.f8954j;
                    C5817h0.m2430p(t, "Client is connected but service is null");
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    /* renamed from: c */
    public boolean m8681c() {
        boolean z;
        synchronized (this.f8950f) {
            z = this.f8957m == 4;
        }
        return z;
    }

    /* renamed from: d */
    public boolean m8680d() {
        boolean z;
        synchronized (this.f8950f) {
            int i = this.f8957m;
            z = true;
            if (!(i == 2 || i == 3)) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: e */
    public final String m8679e() {
        String str = this.f8961q;
        return str == null ? this.f8946b.getClass().getName() : str;
    }

    /* renamed from: i */
    public final void m8675i(int i, T t) {
        C5817h0.m2454h((i == 4) == (t != null));
        synchronized (this.f8950f) {
            try {
                this.f8957m = i;
                this.f8954j = t;
                if (i == 1) {
                    ServiceConnectionC1898v vVar = this.f8956l;
                    if (vVar != null) {
                        AbstractC1874e eVar = this.f8947c;
                        Objects.requireNonNull(this.f8945a);
                        Objects.requireNonNull(this.f8945a);
                        String e = m8679e();
                        Objects.requireNonNull(this.f8945a);
                        eVar.m8671a("com.google.android.gms.measurement.START", "com.google.android.gms", 4225, vVar, e, false);
                        this.f8956l = null;
                    }
                } else if (i == 2 || i == 3) {
                    ServiceConnectionC1898v vVar2 = this.f8956l;
                    if (!(vVar2 == null || this.f8945a == null)) {
                        StringBuilder sb = new StringBuilder("com.google.android.gms.measurement.START".length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append("com.google.android.gms.measurement.START");
                        sb.append(" on ");
                        sb.append("com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        AbstractC1874e eVar2 = this.f8947c;
                        Objects.requireNonNull(this.f8945a);
                        Objects.requireNonNull(this.f8945a);
                        String e2 = m8679e();
                        Objects.requireNonNull(this.f8945a);
                        eVar2.m8671a("com.google.android.gms.measurement.START", "com.google.android.gms", 4225, vVar2, e2, false);
                        this.f8964t.incrementAndGet();
                    }
                    ServiceConnectionC1898v vVar3 = new ServiceConnectionC1898v(this, this.f8964t.get());
                    this.f8956l = vVar3;
                    Object obj = AbstractC1874e.f8998a;
                    C1880g0 g0Var = new C1880g0("com.google.android.gms", "com.google.android.gms.measurement.START", 4225, false);
                    this.f8945a = g0Var;
                    AbstractC1874e eVar3 = this.f8947c;
                    Objects.requireNonNull(g0Var);
                    String e3 = m8679e();
                    Objects.requireNonNull(this.f8945a);
                    if (!eVar3.mo8670b(new C1871c0("com.google.android.gms.measurement.START", "com.google.android.gms", 4225, false), vVar3, e3, null)) {
                        Objects.requireNonNull(this.f8945a);
                        StringBuilder sb2 = new StringBuilder("com.google.android.gms.measurement.START".length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append("com.google.android.gms.measurement.START");
                        sb2.append(" on ");
                        sb2.append("com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = this.f8964t.get();
                        Handler handler = this.f8949e;
                        handler.sendMessage(handler.obtainMessage(7, i2, -1, new C1900x(this, 16)));
                    }
                } else if (i == 4) {
                    Objects.requireNonNull(t, "null reference");
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
