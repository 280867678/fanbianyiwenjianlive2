package com.flurry.sdk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.flurry.android.FlurryConfigListener;
import com.flurry.sdk.AbstractC1103bx;
import com.flurry.sdk.C1120cc;
import com.flurry.sdk.C1222ex;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.bz */
/* loaded from: classes.dex */
public final class C1109bz extends C1232f {

    /* renamed from: b */
    public static volatile C1109bz f2509b;

    /* renamed from: k */
    public static final Object f2510k = new Object();

    /* renamed from: p */
    public static C1132cl f2511p;

    /* renamed from: a */
    public C1118ca f2512a;

    /* renamed from: d */
    public C1102bw f2513d;

    /* renamed from: e */
    public C1123ce f2514e;

    /* renamed from: f */
    public C1131ck f2515f;

    /* renamed from: g */
    public C1137cq f2516g;

    /* renamed from: h */
    public Handler f2517h;

    /* renamed from: i */
    public final Map<FlurryConfigListener, Pair<C1125cg, WeakReference<Handler>>> f2518i;

    /* renamed from: j */
    public final Map<C1125cg, Pair<Boolean, Boolean>> f2519j;

    /* renamed from: l */
    public volatile boolean f2520l;

    /* renamed from: m */
    public volatile boolean f2521m;

    /* renamed from: n */
    public volatile boolean f2522n;

    /* renamed from: o */
    public EnumC1116a f2523o;

    /* renamed from: com.flurry.sdk.bz$6 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C11156 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2533a = new int[EnumC1116a.values().length];

        static {
            try {
                f2533a[EnumC1116a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2533a[EnumC1116a.Complete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2533a[EnumC1116a.CompleteNoChange.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2533a[EnumC1116a.Fail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.flurry.sdk.bz$a */
    /* loaded from: classes.dex */
    public enum EnumC1116a {
        Complete("Complete", 3),
        CompleteNoChange("No Change", 2),
        Fail("Fail", 1),
        None("None", 0);
        

        /* renamed from: e */
        public int f2539e;

        /* renamed from: f */
        public String f2540f;

        EnumC1116a(String str, int i) {
            this.f2540f = str;
            this.f2539e = i;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.f2540f;
        }
    }

    public C1109bz() {
        this((byte) 0);
    }

    /* renamed from: c */
    public final C1102bw m19713c() {
        if (this.f2513d == null) {
            m19705g();
            this.f2513d = new C1102bw(this.f2514e, this.f2515f);
        }
        return this.f2513d;
    }

    public final String toString() {
        m19705g();
        ArrayList arrayList = new ArrayList();
        List<C1130cj> e = m19709e();
        if (e == null || e.isEmpty()) {
            return "No variants were found!";
        }
        for (C1130cj cjVar : e) {
            arrayList.add(cjVar.toString());
        }
        return TextUtils.join(",", arrayList);
    }

    public C1109bz(byte b) {
        super("ConfigManager", C1222ex.m19477a(C1222ex.EnumC1224a.CONFIG));
        this.f2518i = new ConcurrentHashMap();
        this.f2519j = new HashMap();
        this.f2520l = false;
        this.f2521m = false;
        this.f2522n = false;
        this.f2523o = EnumC1116a.None;
        f2511p = null;
        for (C1125cg cgVar : C1125cg.m19677b()) {
            Map<C1125cg, Pair<Boolean, Boolean>> map = this.f2519j;
            Boolean bool = Boolean.FALSE;
            map.put(cgVar, new Pair<>(bool, bool));
        }
        this.f2514e = new C1123ce();
        this.f2515f = new C1131ck();
        this.f2512a = new C1118ca();
        this.f2516g = new C1137cq();
        this.f2517h = new Handler(Looper.getMainLooper());
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bz.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                try {
                    try {
                        String b2 = C1138cr.m19628b(C1038b.m19815a());
                        C1150cy.m19607a("ConfigManager", "Cached Data: ".concat(String.valueOf(b2)));
                        if (b2 != null) {
                            String d = C1109bz.this.f2512a.m19696d();
                            C1118ca caVar = C1109bz.this.f2512a;
                            String str = null;
                            if (caVar.f2541a != null) {
                                str = caVar.f2541a.getString("lastRSA", null);
                            }
                            if (C1138cr.m19630a(d, b2, str)) {
                                C1131ck ckVar = C1109bz.this.f2515f;
                                if (b2 != null) {
                                    try {
                                        ckVar.m19664a(C1119cb.m19689a(new JSONObject(b2)));
                                    } catch (Exception e) {
                                        C1150cy.m19606a("VariantsManager", "Cached variants parsing error: ", e);
                                    }
                                }
                                if (C1109bz.m19716b() != null) {
                                    C1109bz.m19716b();
                                    C1132cl.m19647a(ckVar);
                                }
                            } else {
                                C1150cy.m19601b("ConfigManager", "Incorrect signature for cache.");
                                C1138cr.m19625c(C1038b.m19815a());
                                C1109bz.this.f2512a.m19697c();
                            }
                        }
                        C1109bz.m19712c(C1109bz.this);
                        if (C1109bz.this.f2515f.m19650e() > 0) {
                            for (C1125cg cgVar2 : C1109bz.this.f2515f.m19651d()) {
                                C1109bz.this.f2519j.put(cgVar2, new Pair(Boolean.TRUE, Boolean.FALSE));
                                C1109bz.this.m19717a(cgVar2, true);
                            }
                        }
                    } catch (Throwable th) {
                        C1109bz.m19712c(C1109bz.this);
                        if (C1109bz.this.f2515f.m19650e() > 0) {
                            for (C1125cg cgVar3 : C1109bz.this.f2515f.m19651d()) {
                                C1109bz.this.f2519j.put(cgVar3, new Pair(Boolean.TRUE, Boolean.FALSE));
                                C1109bz.this.m19717a(cgVar3, true);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    C1150cy.m19606a("ConfigManager", "Exception!", e2);
                    C1109bz.m19712c(C1109bz.this);
                    if (C1109bz.this.f2515f.m19650e() > 0) {
                        for (C1125cg cgVar4 : C1109bz.this.f2515f.m19651d()) {
                            C1109bz.this.f2519j.put(cgVar4, new Pair(Boolean.TRUE, Boolean.FALSE));
                            C1109bz.this.m19717a(cgVar4, true);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public static C1132cl m19716b() {
        return f2511p;
    }

    /* renamed from: f */
    public static synchronized C1109bz m19707f() {
        C1109bz bzVar;
        synchronized (C1109bz.class) {
            if (f2509b == null) {
                f2509b = new C1109bz((byte) 0);
            }
            bzVar = f2509b;
        }
        return bzVar;
    }

    /* renamed from: g */
    private void m19705g() {
        synchronized (f2510k) {
            while (!this.f2520l) {
                try {
                    f2510k.wait();
                } catch (InterruptedException e) {
                    C1150cy.m19606a("ConfigManager", "Interrupted Exception!", e);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m19711d() {
        if (this.f2521m) {
            C1150cy.m19609a(3, "ConfigManager", "Preventing re-entry...");
            return;
        }
        this.f2521m = true;
        C1150cy.m19609a(3, "ConfigManager", "Fetch started");
        for (AbstractC1103bx bxVar : C1122cd.m19686a(C1137cq.m19635a(C1038b.m19815a(), "https://cfg.flurry.com/sdk/v1/config"), new AbstractC1103bx.AbstractC1106a() { // from class: com.flurry.sdk.bz.2
            @Override // com.flurry.sdk.AbstractC1103bx.AbstractC1106a
            /* renamed from: a */
            public final void mo19703a(C1120cc ccVar, boolean z) {
                EnumC1116a aVar;
                if (!z) {
                    C1109bz.this.f2521m = false;
                }
                C1120cc.EnumC1121a aVar2 = ccVar.f2549d;
                if (aVar2 == C1120cc.EnumC1121a.SUCCEED) {
                    C1150cy.m19607a("ConfigManager", "Fetch succeeded.");
                    aVar = EnumC1116a.Complete;
                    C1109bz.this.f2522n = true;
                    for (C1125cg cgVar : C1125cg.m19677b()) {
                        boolean z2 = false;
                        if (C1109bz.this.f2519j.containsKey(cgVar)) {
                            z2 = ((Boolean) ((Pair) C1109bz.this.f2519j.get(cgVar)).first).booleanValue();
                        }
                        C1109bz.this.f2519j.put(cgVar, new Pair(Boolean.valueOf(z2), Boolean.FALSE));
                    }
                } else if (aVar2 == C1120cc.EnumC1121a.NO_CHANGE) {
                    C1150cy.m19607a("ConfigManager", "Fetch finished.");
                    aVar = EnumC1116a.CompleteNoChange;
                } else {
                    C1150cy.m19607a("ConfigManager", "Error occured while fetching: ".concat(String.valueOf(ccVar)));
                    aVar = EnumC1116a.Fail;
                }
                if (C1109bz.this.f2523o.f2539e <= aVar.f2539e) {
                    C1109bz.this.f2523o = aVar;
                }
                C1109bz.m19714b(C1109bz.this, aVar);
            }
        }, this.f2512a, this.f2515f)) {
            bxVar.m19737a();
        }
    }

    /* renamed from: e */
    public final List<C1130cj> m19709e() {
        C1131ck ckVar = this.f2515f;
        if (ckVar != null) {
            return ckVar.m19656b();
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ void m19714b(C1109bz bzVar, final EnumC1116a aVar) {
        synchronized (bzVar.f2518i) {
            for (Map.Entry<FlurryConfigListener, Pair<C1125cg, WeakReference<Handler>>> entry : bzVar.f2518i.entrySet()) {
                final FlurryConfigListener key = entry.getKey();
                Handler handler = (Handler) ((WeakReference) entry.getValue().second).get();
                AbstractRunnableC1204eb ebVar = new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bz.3
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() {
                        int i = C11156.f2533a[aVar.ordinal()];
                        if (i == 2) {
                            key.onFetchSuccess();
                        } else if (i == 3) {
                            key.onFetchNoChange();
                        } else if (i == 4) {
                            key.onFetchError(C1109bz.this.f2521m);
                        }
                    }
                };
                if (handler == null) {
                    bzVar.f2517h.post(ebVar);
                } else {
                    handler.post(ebVar);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized C1109bz m19724a() {
        C1109bz f;
        synchronized (C1109bz.class) {
            f = m19707f();
        }
        return f;
    }

    /* renamed from: c */
    public static /* synthetic */ void m19712c(C1109bz bzVar) {
        synchronized (f2510k) {
            bzVar.f2520l = true;
            f2510k.notifyAll();
        }
    }

    /* renamed from: a */
    public final void m19722a(FlurryConfigListener flurryConfigListener, C1125cg cgVar, Handler handler) {
        if (flurryConfigListener != null) {
            synchronized (this.f2518i) {
                if (this.f2518i.containsKey(flurryConfigListener)) {
                    C1150cy.m19609a(5, "ConfigManager", "The listener is already registered");
                    return;
                }
                this.f2518i.put(flurryConfigListener, new Pair<>(cgVar, new WeakReference(handler)));
                int i = C11156.f2533a[this.f2523o.ordinal()];
                boolean z = true;
                if (i != 1) {
                    if (i == 2) {
                        flurryConfigListener.onFetchSuccess();
                    } else if (i == 3) {
                        flurryConfigListener.onFetchNoChange();
                    } else if (i == 4) {
                        flurryConfigListener.onFetchError(this.f2521m);
                    }
                }
                if (this.f2519j.containsKey(cgVar)) {
                    Pair<Boolean, Boolean> pair = this.f2519j.get(cgVar);
                    if (((Boolean) pair.first).booleanValue() || ((Boolean) pair.second).booleanValue()) {
                        if (((Boolean) pair.second).booleanValue()) {
                            z = false;
                        }
                        flurryConfigListener.onActivateComplete(z);
                    }
                } else {
                    Map<C1125cg, Pair<Boolean, Boolean>> map = this.f2519j;
                    Boolean bool = Boolean.FALSE;
                    map.put(cgVar, new Pair<>(bool, bool));
                }
            }
        }
    }

    /* renamed from: a */
    public final void m19723a(FlurryConfigListener flurryConfigListener) {
        if (flurryConfigListener != null) {
            synchronized (this.f2518i) {
                this.f2518i.remove(flurryConfigListener);
            }
        }
    }

    /* renamed from: a */
    public final void m19717a(C1125cg cgVar, final boolean z) {
        synchronized (this.f2518i) {
            for (Map.Entry<FlurryConfigListener, Pair<C1125cg, WeakReference<Handler>>> entry : this.f2518i.entrySet()) {
                if (cgVar == null || cgVar == entry.getValue().first) {
                    final FlurryConfigListener key = entry.getKey();
                    Handler handler = (Handler) ((WeakReference) entry.getValue().second).get();
                    AbstractRunnableC1204eb ebVar = new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bz.4
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                            key.onActivateComplete(z);
                        }
                    };
                    if (handler == null) {
                        this.f2517h.post(ebVar);
                    } else {
                        handler.post(ebVar);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m19718a(C1125cg cgVar) {
        if (!this.f2522n) {
            return false;
        }
        boolean z = true;
        if (cgVar == null) {
            boolean z2 = false;
            for (Map.Entry<C1125cg, Pair<Boolean, Boolean>> entry : this.f2519j.entrySet()) {
                Pair<Boolean, Boolean> value = entry.getValue();
                if (!((Boolean) value.second).booleanValue()) {
                    entry.setValue(new Pair<>(value.first, Boolean.TRUE));
                    z2 = true;
                }
            }
            z = z2;
        } else {
            Pair<Boolean, Boolean> pair = this.f2519j.get(cgVar);
            if (pair == null || !((Boolean) pair.second).booleanValue()) {
                this.f2519j.put(cgVar, new Pair<>(Boolean.valueOf(pair == null ? false : ((Boolean) pair.first).booleanValue()), Boolean.TRUE));
            } else {
                z = false;
            }
        }
        if (!z) {
            return z;
        }
        this.f2515f.m19666a(cgVar);
        m19717a(cgVar, false);
        return z;
    }
}
