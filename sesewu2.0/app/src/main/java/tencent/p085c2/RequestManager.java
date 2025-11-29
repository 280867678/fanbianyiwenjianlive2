package tencent.p085c2;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tencent.p023a3.Target;
import tencent.p085c2.GlideBuilder;
import tencent.p118d3.C1479j;
import tencent.p179f0.ContextCompat;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p646u2.GifDrawable;
import tencent.p708w2.AbstractC6041l;
import tencent.p708w2.ConnectivityMonitor;
import tencent.p708w2.ConnectivityMonitorFactory;
import tencent.p708w2.DefaultConnectivityMonitor;
import tencent.p708w2.DefaultConnectivityMonitorFactory;
import tencent.p708w2.LifecycleListener;
import tencent.p708w2.NullConnectivityMonitor;
import tencent.p708w2.RequestManagerTreeNode;
import tencent.p708w2.RequestTracker;
import tencent.p708w2.TargetTracker;
import tencent.p801z2.AbstractC7120c;
import tencent.p801z2.RequestListener;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.c2.j */
/* loaded from: classes.dex */
public class RequestManager implements ComponentCallbacks2, LifecycleListener {

    /* renamed from: k */
    public static final RequestOptions f6483k = new RequestOptions().mo433d(Bitmap.class).mo427j();

    /* renamed from: a */
    public final Glide f6484a;

    /* renamed from: b */
    public final Context f6485b;

    /* renamed from: c */
    public final AbstractC6041l f6486c;

    /* renamed from: d */
    public final RequestTracker f6487d;

    /* renamed from: e */
    public final RequestManagerTreeNode f6488e;

    /* renamed from: f */
    public final TargetTracker f6489f = new TargetTracker();

    /* renamed from: g */
    public final Runnable f6490g;

    /* renamed from: h */
    public final ConnectivityMonitor f6491h;

    /* renamed from: i */
    public final CopyOnWriteArrayList<RequestListener<Object>> f6492i;

    /* renamed from: j */
    public RequestOptions f6493j;

    /* compiled from: RequestManager.java */
    /* renamed from: tencent.c2.j$a */
    /* loaded from: classes.dex */
    public class RunnableC1238a implements Runnable {
        public RunnableC1238a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestManager jVar = RequestManager.this;
            jVar.f6486c.mo1922a(jVar);
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: tencent.c2.j$b */
    /* loaded from: classes.dex */
    public class C1239b implements ConnectivityMonitor.AbstractC6039a {

        /* renamed from: a */
        public final RequestTracker f6494a;

        public C1239b(RequestTracker rVar) {
            this.f6494a = rVar;
        }
    }

    static {
        new RequestOptions().mo433d(GifDrawable.class).mo427j();
        new RequestOptions().mo432e(DiskCacheStrategy.f11257c).mo420q(Priority.LOW).mo416u(true);
    }

    public RequestManager(Glide cVar, AbstractC6041l lVar, RequestManagerTreeNode qVar, Context context) {
        ConnectivityMonitor cVar2;
        RequestOptions fVar;
        RequestTracker rVar = new RequestTracker();
        ConnectivityMonitorFactory dVar = cVar.f6423g;
        RunnableC1238a aVar = new RunnableC1238a();
        this.f6490g = aVar;
        this.f6484a = cVar;
        this.f6486c = lVar;
        this.f6488e = qVar;
        this.f6487d = rVar;
        this.f6485b = context;
        Context applicationContext = context.getApplicationContext();
        C1239b bVar = new C1239b(rVar);
        Objects.requireNonNull((DefaultConnectivityMonitorFactory) dVar);
        boolean z = ContextCompat.m8849a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        if (z) {
            cVar2 = new DefaultConnectivityMonitor(applicationContext, bVar);
        } else {
            cVar2 = new NullConnectivityMonitor();
        }
        this.f6491h = cVar2;
        if (C1479j.m9249h()) {
            C1479j.m9251f().post(aVar);
        } else {
            lVar.mo1922a(this);
        }
        lVar.mo1922a(cVar2);
        this.f6492i = new CopyOnWriteArrayList<>(cVar.f6419c.f6446e);
        GlideContext eVar = cVar.f6419c;
        synchronized (eVar) {
            if (eVar.f6451j == null) {
                Objects.requireNonNull((GlideBuilder.C1226a) eVar.f6445d);
                RequestOptions fVar2 = new RequestOptions();
                fVar2.f26862t = true;
                eVar.f6451j = fVar2;
            }
            fVar = eVar.f6451j;
        }
        mo8285s(fVar);
        synchronized (cVar.f6424h) {
            if (!cVar.f6424h.contains(this)) {
                cVar.f6424h.add(this);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: d */
    public synchronized void mo1905d() {
        m9531q();
        this.f6489f.mo1905d();
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: i */
    public synchronized void mo1904i() {
        m9530r();
        this.f6489f.mo1904i();
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: k */
    public synchronized void mo1903k() {
        this.f6489f.mo1903k();
        for (Target<?> hVar : C1479j.m9252e(this.f6489f.f23237a)) {
            m9532o(hVar);
        }
        this.f6489f.f23237a.clear();
        RequestTracker rVar = this.f6487d;
        Iterator it = ((ArrayList) C1479j.m9252e(rVar.f23228a)).iterator();
        while (it.hasNext()) {
            rVar.m1909a((AbstractC7120c) it.next());
        }
        rVar.f23229b.clear();
        this.f6486c.mo1921b(this);
        this.f6486c.mo1921b(this.f6491h);
        C1479j.m9251f().removeCallbacks(this.f6490g);
        Glide cVar = this.f6484a;
        synchronized (cVar.f6424h) {
            if (cVar.f6424h.contains(this)) {
                cVar.f6424h.remove(this);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }

    /* renamed from: l */
    public <ResourceType> C1236i<ResourceType> mo8289l(Class<ResourceType> cls) {
        return new C1236i<>(this.f6484a, this, cls, this.f6485b);
    }

    /* renamed from: m */
    public C1236i<Bitmap> mo8288m() {
        return mo8289l(Bitmap.class).mo436a(f6483k);
    }

    /* renamed from: n */
    public C1236i<Drawable> mo8287n() {
        return mo8289l(Drawable.class);
    }

    /* renamed from: o */
    public void m9532o(Target<?> hVar) {
        boolean z;
        if (hVar != null) {
            boolean t = m9529t(hVar);
            AbstractC7120c f = hVar.mo9920f();
            if (!t) {
                Glide cVar = this.f6484a;
                synchronized (cVar.f6424h) {
                    Iterator<RequestManager> it = cVar.f6424h.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().m9529t(hVar)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z && f != null) {
                    hVar.mo9918j(null);
                    f.clear();
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
    }

    /* renamed from: p */
    public C1236i<Drawable> mo8286p(String str) {
        return mo8287n().mo8291I(str);
    }

    /* renamed from: q */
    public synchronized void m9531q() {
        RequestTracker rVar = this.f6487d;
        rVar.f23230c = true;
        Iterator it = ((ArrayList) C1479j.m9252e(rVar.f23228a)).iterator();
        while (it.hasNext()) {
            AbstractC7120c cVar = (AbstractC7120c) it.next();
            if (cVar.isRunning()) {
                cVar.pause();
                rVar.f23229b.add(cVar);
            }
        }
    }

    /* renamed from: r */
    public synchronized void m9530r() {
        RequestTracker rVar = this.f6487d;
        rVar.f23230c = false;
        Iterator it = ((ArrayList) C1479j.m9252e(rVar.f23228a)).iterator();
        while (it.hasNext()) {
            AbstractC7120c cVar = (AbstractC7120c) it.next();
            if (!cVar.mo385j() && !cVar.isRunning()) {
                cVar.mo387h();
            }
        }
        rVar.f23229b.clear();
    }

    /* renamed from: s */
    public synchronized void mo8285s(RequestOptions fVar) {
        this.f6493j = fVar.clone().mo435b();
    }

    /* renamed from: t */
    public synchronized boolean m9529t(Target<?> hVar) {
        AbstractC7120c f = hVar.mo9920f();
        if (f == null) {
            return true;
        }
        if (!this.f6487d.m1909a(f)) {
            return false;
        }
        this.f6489f.f23237a.remove(hVar);
        hVar.mo9918j(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f6487d + ", treeNode=" + this.f6488e + "}";
    }
}
