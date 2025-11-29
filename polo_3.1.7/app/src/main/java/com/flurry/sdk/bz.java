package com.flurry.sdk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.flurry.android.FlurryConfigListener;
import com.flurry.sdk.bx;
import com.flurry.sdk.cc;
import com.flurry.sdk.ex;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class bz extends f {

    /* renamed from: b  reason: collision with root package name */
    public static volatile bz f1737b;
    public static final Object k = new Object();
    public static cl p;

    /* renamed from: a  reason: collision with root package name */
    public ca f1738a;

    /* renamed from: d  reason: collision with root package name */
    public bw f1739d;

    /* renamed from: e  reason: collision with root package name */
    public ce f1740e;

    /* renamed from: f  reason: collision with root package name */
    public ck f1741f;

    /* renamed from: g  reason: collision with root package name */
    public cq f1742g;

    /* renamed from: h  reason: collision with root package name */
    public Handler f1743h;

    /* renamed from: i  reason: collision with root package name */
    public final Map<FlurryConfigListener, Pair<cg, WeakReference<Handler>>> f1744i;
    public final Map<cg, Pair<Boolean, Boolean>> j;
    public volatile boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public a o;

    /* renamed from: com.flurry.sdk.bz$6  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1754a = new int[a.values().length];

        static {
            try {
                f1754a[a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1754a[a.Complete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1754a[a.CompleteNoChange.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1754a[a.Fail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum a {
        Complete("Complete", 3),
        CompleteNoChange("No Change", 2),
        Fail("Fail", 1),
        None("None", 0);
        

        /* renamed from: e  reason: collision with root package name */
        public int f1760e;

        /* renamed from: f  reason: collision with root package name */
        public String f1761f;

        a(String str, int i2) {
            this.f1761f = str;
            this.f1760e = i2;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f1761f;
        }
    }

    public bz() {
        this((byte) 0);
    }

    public final bw c() {
        if (this.f1739d == null) {
            g();
            this.f1739d = new bw(this.f1740e, this.f1741f);
        }
        return this.f1739d;
    }

    public final String toString() {
        g();
        ArrayList arrayList = new ArrayList();
        List<cj> e2 = e();
        if (e2 == null || e2.isEmpty()) {
            return "No variants were found!";
        }
        for (cj cjVar : e2) {
            arrayList.add(cjVar.toString());
        }
        return TextUtils.join(",", arrayList);
    }

    public bz(byte b2) {
        super("ConfigManager", ex.a(ex.a.CONFIG));
        this.f1744i = new ConcurrentHashMap();
        this.j = new HashMap();
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = a.None;
        p = null;
        for (cg cgVar : cg.b()) {
            Map<cg, Pair<Boolean, Boolean>> map = this.j;
            Boolean bool = Boolean.FALSE;
            map.put(cgVar, new Pair<>(bool, bool));
        }
        this.f1740e = new ce();
        this.f1741f = new ck();
        this.f1738a = new ca();
        this.f1742g = new cq();
        this.f1743h = new Handler(Looper.getMainLooper());
        runAsync(new eb() { // from class: com.flurry.sdk.bz.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                try {
                    try {
                        String b3 = cr.b(b.a());
                        cy.a("ConfigManager", "Cached Data: ".concat(String.valueOf(b3)));
                        if (b3 != null) {
                            String d2 = bz.this.f1738a.d();
                            ca caVar = bz.this.f1738a;
                            String str = null;
                            if (caVar.f1762a != null) {
                                str = caVar.f1762a.getString("lastRSA", null);
                            }
                            if (cr.a(d2, b3, str)) {
                                ck ckVar = bz.this.f1741f;
                                if (b3 != null) {
                                    try {
                                        ckVar.a(cb.a(new JSONObject(b3)));
                                    } catch (Exception e2) {
                                        cy.a("VariantsManager", "Cached variants parsing error: ", e2);
                                    }
                                }
                                if (bz.b() != null) {
                                    bz.b();
                                    cl.a(ckVar);
                                }
                            } else {
                                cy.b("ConfigManager", "Incorrect signature for cache.");
                                cr.c(b.a());
                                bz.this.f1738a.c();
                            }
                        }
                        bz.c(bz.this);
                        if (bz.this.f1741f.e() > 0) {
                            for (cg cgVar2 : bz.this.f1741f.d()) {
                                bz.this.j.put(cgVar2, new Pair(Boolean.TRUE, Boolean.FALSE));
                                bz.this.a(cgVar2, true);
                            }
                        }
                    } catch (Throwable th) {
                        bz.c(bz.this);
                        if (bz.this.f1741f.e() > 0) {
                            for (cg cgVar3 : bz.this.f1741f.d()) {
                                bz.this.j.put(cgVar3, new Pair(Boolean.TRUE, Boolean.FALSE));
                                bz.this.a(cgVar3, true);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    cy.a("ConfigManager", "Exception!", e3);
                    bz.c(bz.this);
                    if (bz.this.f1741f.e() > 0) {
                        for (cg cgVar4 : bz.this.f1741f.d()) {
                            bz.this.j.put(cgVar4, new Pair(Boolean.TRUE, Boolean.FALSE));
                            bz.this.a(cgVar4, true);
                        }
                    }
                }
            }
        });
    }

    public static cl b() {
        return p;
    }

    public static synchronized bz f() {
        bz bzVar;
        synchronized (bz.class) {
            if (f1737b == null) {
                f1737b = new bz((byte) 0);
            }
            bzVar = f1737b;
        }
        return bzVar;
    }

    private void g() {
        synchronized (k) {
            while (!this.l) {
                try {
                    k.wait();
                } catch (InterruptedException e2) {
                    cy.a("ConfigManager", "Interrupted Exception!", e2);
                }
            }
        }
    }

    public final void d() {
        if (this.m) {
            cy.a(3, "ConfigManager", "Preventing re-entry...");
            return;
        }
        this.m = true;
        cy.a(3, "ConfigManager", "Fetch started");
        for (bx bxVar : cd.a(cq.a(b.a(), "https://cfg.flurry.com/sdk/v1/config"), new bx.a() { // from class: com.flurry.sdk.bz.2
            @Override // com.flurry.sdk.bx.a
            public final void a(cc ccVar, boolean z) {
                a aVar;
                if (!z) {
                    bz.this.m = false;
                }
                cc.a aVar2 = ccVar.f1770d;
                if (aVar2 == cc.a.SUCCEED) {
                    cy.a("ConfigManager", "Fetch succeeded.");
                    aVar = a.Complete;
                    bz.this.n = true;
                    for (cg cgVar : cg.b()) {
                        boolean z2 = false;
                        if (bz.this.j.containsKey(cgVar)) {
                            z2 = ((Boolean) ((Pair) bz.this.j.get(cgVar)).first).booleanValue();
                        }
                        bz.this.j.put(cgVar, new Pair(Boolean.valueOf(z2), Boolean.FALSE));
                    }
                } else if (aVar2 == cc.a.NO_CHANGE) {
                    cy.a("ConfigManager", "Fetch finished.");
                    aVar = a.CompleteNoChange;
                } else {
                    cy.a("ConfigManager", "Error occured while fetching: ".concat(String.valueOf(ccVar)));
                    aVar = a.Fail;
                }
                if (bz.this.o.f1760e <= aVar.f1760e) {
                    bz.this.o = aVar;
                }
                bz.b(bz.this, aVar);
            }
        }, this.f1738a, this.f1741f)) {
            bxVar.a();
        }
    }

    public final List<cj> e() {
        ck ckVar = this.f1741f;
        if (ckVar != null) {
            return ckVar.b();
        }
        return null;
    }

    public static /* synthetic */ void b(bz bzVar, final a aVar) {
        synchronized (bzVar.f1744i) {
            for (Map.Entry<FlurryConfigListener, Pair<cg, WeakReference<Handler>>> entry : bzVar.f1744i.entrySet()) {
                final FlurryConfigListener key = entry.getKey();
                Handler handler = (Handler) ((WeakReference) entry.getValue().second).get();
                eb ebVar = new eb() { // from class: com.flurry.sdk.bz.3
                    @Override // com.flurry.sdk.eb
                    public final void a() {
                        int i2 = AnonymousClass6.f1754a[aVar.ordinal()];
                        if (i2 == 2) {
                            key.onFetchSuccess();
                        } else if (i2 == 3) {
                            key.onFetchNoChange();
                        } else if (i2 == 4) {
                            key.onFetchError(bz.this.m);
                        }
                    }
                };
                if (handler == null) {
                    bzVar.f1743h.post(ebVar);
                } else {
                    handler.post(ebVar);
                }
            }
        }
    }

    public static synchronized bz a() {
        bz f2;
        synchronized (bz.class) {
            f2 = f();
        }
        return f2;
    }

    public static /* synthetic */ void c(bz bzVar) {
        synchronized (k) {
            bzVar.l = true;
            k.notifyAll();
        }
    }

    public final void a(FlurryConfigListener flurryConfigListener, cg cgVar, Handler handler) {
        if (flurryConfigListener != null) {
            synchronized (this.f1744i) {
                if (this.f1744i.containsKey(flurryConfigListener)) {
                    cy.a(5, "ConfigManager", "The listener is already registered");
                    return;
                }
                this.f1744i.put(flurryConfigListener, new Pair<>(cgVar, new WeakReference(handler)));
                int i2 = AnonymousClass6.f1754a[this.o.ordinal()];
                boolean z = true;
                if (i2 != 1) {
                    if (i2 == 2) {
                        flurryConfigListener.onFetchSuccess();
                    } else if (i2 == 3) {
                        flurryConfigListener.onFetchNoChange();
                    } else if (i2 == 4) {
                        flurryConfigListener.onFetchError(this.m);
                    }
                }
                if (this.j.containsKey(cgVar)) {
                    Pair<Boolean, Boolean> pair = this.j.get(cgVar);
                    if (((Boolean) pair.first).booleanValue() || ((Boolean) pair.second).booleanValue()) {
                        if (((Boolean) pair.second).booleanValue()) {
                            z = false;
                        }
                        flurryConfigListener.onActivateComplete(z);
                    }
                } else {
                    Map<cg, Pair<Boolean, Boolean>> map = this.j;
                    Boolean bool = Boolean.FALSE;
                    map.put(cgVar, new Pair<>(bool, bool));
                }
            }
        }
    }

    public final void a(FlurryConfigListener flurryConfigListener) {
        if (flurryConfigListener != null) {
            synchronized (this.f1744i) {
                this.f1744i.remove(flurryConfigListener);
            }
        }
    }

    public final void a(cg cgVar, final boolean z) {
        synchronized (this.f1744i) {
            for (Map.Entry<FlurryConfigListener, Pair<cg, WeakReference<Handler>>> entry : this.f1744i.entrySet()) {
                if (cgVar == null || cgVar == entry.getValue().first) {
                    final FlurryConfigListener key = entry.getKey();
                    Handler handler = (Handler) ((WeakReference) entry.getValue().second).get();
                    eb ebVar = new eb() { // from class: com.flurry.sdk.bz.4
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                            key.onActivateComplete(z);
                        }
                    };
                    if (handler == null) {
                        this.f1743h.post(ebVar);
                    } else {
                        handler.post(ebVar);
                    }
                }
            }
        }
    }

    public final boolean a(cg cgVar) {
        if (!this.n) {
            return false;
        }
        boolean z = true;
        if (cgVar == null) {
            boolean z2 = false;
            for (Map.Entry<cg, Pair<Boolean, Boolean>> entry : this.j.entrySet()) {
                Pair<Boolean, Boolean> value = entry.getValue();
                if (!((Boolean) value.second).booleanValue()) {
                    entry.setValue(new Pair<>(value.first, Boolean.TRUE));
                    z2 = true;
                }
            }
            z = z2;
        } else {
            Pair<Boolean, Boolean> pair = this.j.get(cgVar);
            if (pair == null || !((Boolean) pair.second).booleanValue()) {
                this.j.put(cgVar, new Pair<>(Boolean.valueOf(pair == null ? false : ((Boolean) pair.first).booleanValue()), Boolean.TRUE));
            } else {
                z = false;
            }
        }
        if (!z) {
            return z;
        }
        this.f1741f.a(cgVar);
        a(cgVar, false);
        return z;
    }
}
