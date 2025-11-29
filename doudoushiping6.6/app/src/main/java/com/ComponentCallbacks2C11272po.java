package com;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import arm.be;
import arm.ed;
import arm.jf;
import arm.t6;
import arm.ve;
import arm.we;
import arm.ye;
import com.alipay.sdk.util.C2794j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ۢۖۢۖۖۖۖۢۢۢۢۖۢۢۢۢۖۢۢۢۢۢۢۖۢۢۖۢۢۢ */
/* renamed from: com.po */
/* loaded from: classes6.dex */
public class ComponentCallbacks2C11272po implements ComponentCallbacks2, be {

    /* renamed from: l */
    public static final C12063tF f38562l;

    /* renamed from: m */
    public static final C12063tF f38563m;

    /* renamed from: a */
    public final ComponentCallbacks2C7966jp f38564a;

    /* renamed from: b */
    public final Context f38565b;

    /* renamed from: c */
    public final AbstractC2031S f38566c;

    /* renamed from: d */
    public final C5134fh f38567d;

    /* renamed from: e */
    public final AbstractC3948cO f38568e;

    /* renamed from: f */
    public final C5173gD f38569f = new C5173gD();

    /* renamed from: g */
    public final Runnable f38570g = new RunnableC11269pl(this);

    /* renamed from: h */
    public final Handler f38571h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public final AbstractC3474bO f38572i;

    /* renamed from: j */
    public final CopyOnWriteArrayList<ye<Object>> f38573j;

    /* renamed from: k */
    public C12063tF f38574k;

    static {
        C12063tF tFVar = (C12063tF) new C12063tF().m34278a(Bitmap.class);
        tFVar.f38319t = true;
        f38562l = tFVar;
        C12063tF tFVar2 = (C12063tF) new C12063tF().m34278a(C4366dF.class);
        tFVar2.f38319t = true;
        f38563m = tFVar2;
        C12063tF tFVar3 = (C12063tF) ((C12063tF) C12063tF.m31493b(AbstractC11198ov.f38336b).m34281a(EnumC8499mm.LOW)).m34276a(true);
    }

    public ComponentCallbacks2C11272po(ComponentCallbacks2C7966jp jpVar, AbstractC2031S s, AbstractC3948cO cOVar, Context context) {
        C5134fh fhVar = new C5134fh();
        AbstractC11463rq rqVar = jpVar.f26032g;
        this.f38564a = jpVar;
        this.f38566c = s;
        this.f38568e = cOVar;
        this.f38567d = fhVar;
        this.f38565b = context;
        Context applicationContext = context.getApplicationContext();
        C11271pn pnVar = new C11271pn(this, fhVar);
        if (((C11493sT) rqVar) != null) {
            boolean z = C8570oD.m42121a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
            Log.isLoggable("ConnectivityMonitor", 3);
            this.f38572i = z ? new C11441rU(applicationContext, pnVar) : new C3475bP();
            if (C12065tH.m31482b()) {
                this.f38571h.post(this.f38570g);
            } else {
                s.mo34225b(this);
            }
            s.mo34225b(this.f38572i);
            this.f38573j = new CopyOnWriteArrayList<>(jpVar.f26028c.f26084e);
            m34056a(jpVar.f26028c.m43647a());
            jpVar.m43689a(this);
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public synchronized void m34059a() {
        m34049h();
        this.f38569f.mo33554a();
    }

    /* renamed from: a */
    public void m34058a(jf<?> jfVar) {
        if (jfVar != null) {
            boolean b = m34054b(jfVar);
            AbstractC2398aR c = jfVar.m60334c();
            if (!b && !this.f38564a.m43690a(jfVar) && c != null) {
                jfVar.m60339a(null);
                c.clear();
            }
        }
    }

    /* renamed from: a */
    public synchronized void m34056a(C12063tF tFVar) {
        C12063tF tFVar2 = (C12063tF) tFVar.clone();
        tFVar2.m34288a();
        this.f38574k = tFVar2;
    }

    /* renamed from: b */
    public synchronized void m34055b() {
        m34050g();
        this.f38569f.mo33552b();
    }

    /* renamed from: b */
    public synchronized boolean m34054b(jf<?> jfVar) {
        AbstractC2398aR c = jfVar.m60334c();
        if (c == null) {
            return true;
        }
        if (!this.f38567d.m52493a(c)) {
            return false;
        }
        this.f38569f.f15402a.remove(jfVar);
        jfVar.m60339a(null);
        return true;
    }

    /* renamed from: d */
    public synchronized void m34053d() {
        this.f38569f.mo33551d();
        for (AbstractC3476bQ bQVar : C12065tH.m31484a(this.f38569f.f15402a)) {
            m34058a((jf<?>) bQVar);
        }
        this.f38569f.f15402a.clear();
        C5134fh fhVar = this.f38567d;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(fhVar.f15149a)).iterator();
        while (it2.hasNext()) {
            fhVar.m52493a((AbstractC2398aR) it2.next());
        }
        fhVar.f15150b.clear();
        this.f38566c.mo34226a(this);
        this.f38566c.mo34226a(this.f38572i);
        this.f38571h.removeCallbacks(this.f38570g);
        this.f38564a.m43687b(this);
    }

    /* renamed from: e */
    public t6<ed> m34052e() {
        return new C11197ou(this.f38564a, this, C4366dF.class, this.f38565b).m34267a((ve<?>) f38563m);
    }

    /* renamed from: f */
    public synchronized C12063tF m34051f() {
        return this.f38574k;
    }

    /* renamed from: g */
    public synchronized void m34050g() {
        C5134fh fhVar = this.f38567d;
        fhVar.f15151c = true;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(fhVar.f15149a)).iterator();
        while (it2.hasNext()) {
            we weVar = (AbstractC2398aR) it2.next();
            if (weVar.isRunning()) {
                weVar.pause();
                fhVar.f15150b.add(weVar);
            }
        }
    }

    /* renamed from: h */
    public synchronized void m34049h() {
        C5134fh fhVar = this.f38567d;
        fhVar.f15151c = false;
        Iterator it2 = ((ArrayList) C12065tH.m31484a(fhVar.f15149a)).iterator();
        while (it2.hasNext()) {
            AbstractC2398aR aRVar = (AbstractC2398aR) it2.next();
            if (!aRVar.m67799a() && !aRVar.isRunning()) {
                aRVar.m67796c();
            }
        }
        fhVar.f15150b.clear();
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

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f38567d + ", treeNode=" + this.f38568e + C2794j.f5766d;
    }

    /* renamed from: a */
    public synchronized void m34057a(jf<?> jfVar, we weVar) {
        this.f38569f.f15402a.add(jfVar);
        C5134fh fhVar = this.f38567d;
        fhVar.f15149a.add(weVar);
        if (!fhVar.f15151c) {
            weVar.m67796c();
        } else {
            weVar.clear();
            Log.isLoggable("RequestTracker", 2);
            fhVar.f15150b.add(weVar);
        }
    }
}
