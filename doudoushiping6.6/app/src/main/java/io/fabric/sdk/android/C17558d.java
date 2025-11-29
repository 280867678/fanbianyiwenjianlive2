package io.fabric.sdk.android;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import io.fabric.sdk.android.C17552a;
import io.fabric.sdk.android.services.common.C17630o;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.concurrency.AbstractC17654c;
import io.fabric.sdk.android.services.concurrency.C17670j;
import io.fabric.sdk.android.services.concurrency.UnmetDependencyException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.fabric.sdk.android.d */
/* loaded from: classes.dex */
public class C17558d {

    /* renamed from: a */
    public static final String f55732a = "Fabric";

    /* renamed from: b */
    static final String f55733b = ".Fabric";

    /* renamed from: c */
    static final String f55734c = "com.crashlytics.sdk.android:crashlytics";

    /* renamed from: d */
    static final String f55735d = "com.crashlytics.sdk.android:answers";

    /* renamed from: e */
    static volatile C17558d f55736e;

    /* renamed from: f */
    static final AbstractC17571l f55737f = new C17557c();

    /* renamed from: g */
    static final boolean f55738g = false;

    /* renamed from: h */
    final AbstractC17571l f55739h;

    /* renamed from: i */
    final boolean f55740i;

    /* renamed from: j */
    private final Context f55741j;

    /* renamed from: k */
    private final Map<Class<? extends AbstractC17568i>, AbstractC17568i> f55742k;

    /* renamed from: l */
    private final ExecutorService f55743l;

    /* renamed from: m */
    private final Handler f55744m;

    /* renamed from: n */
    private final AbstractC17564g<C17558d> f55745n;

    /* renamed from: o */
    private final AbstractC17564g<?> f55746o;

    /* renamed from: p */
    private final IdManager f55747p;

    /* renamed from: q */
    private C17552a f55748q;

    /* renamed from: r */
    private WeakReference<Activity> f55749r;

    /* renamed from: s */
    private AtomicBoolean f55750s = new AtomicBoolean(false);

    /* renamed from: c */
    public String m18073c() {
        return "1.4.4.27";
    }

    /* renamed from: d */
    public String m18070d() {
        return "io.fabric.sdk.android:fabric";
    }

    /* renamed from: io.fabric.sdk.android.d$a */
    /* loaded from: classes.dex */
    public static class C17561a {

        /* renamed from: a */
        private final Context f55755a;

        /* renamed from: b */
        private AbstractC17568i[] f55756b;

        /* renamed from: c */
        private C17670j f55757c;

        /* renamed from: d */
        private Handler f55758d;

        /* renamed from: e */
        private AbstractC17571l f55759e;

        /* renamed from: f */
        private boolean f55760f;

        /* renamed from: g */
        private String f55761g;

        /* renamed from: h */
        private String f55762h;

        /* renamed from: i */
        private AbstractC17564g<C17558d> f55763i;

        @Deprecated
        /* renamed from: a */
        public C17561a m18053a(Handler handler) {
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public C17561a m18048a(ExecutorService executorService) {
            return this;
        }

        public C17561a(Context context) {
            if (context != null) {
                this.f55755a = context;
                return;
            }
            throw new IllegalArgumentException("Context must not be null.");
        }

        /* renamed from: a */
        public C17561a m18046a(AbstractC17568i... iVarArr) {
            if (this.f55756b == null) {
                if (!new C17630o().m17795c(this.f55755a)) {
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    for (AbstractC17568i iVar : iVarArr) {
                        String b = iVar.mo18014b();
                        char c = 65535;
                        int hashCode = b.hashCode();
                        if (hashCode != 607220212) {
                            if (hashCode == 1830452504 && b.equals(C17558d.f55734c)) {
                                c = 0;
                            }
                        } else if (b.equals(C17558d.f55735d)) {
                            c = 1;
                        }
                        if (c == 0 || c == 1) {
                            arrayList.add(iVar);
                        } else if (!z) {
                            C17558d.m18063i().mo17995d(C17558d.f55732a, "Fabric will not initialize any kits when Firebase automatic data collection is disabled; to use Third-party kits with automatic data collection disabled, initialize these kits via non-Fabric means.");
                            z = true;
                        }
                    }
                    iVarArr = (AbstractC17568i[]) arrayList.toArray(new AbstractC17568i[0]);
                }
                this.f55756b = iVarArr;
                return this;
            }
            throw new IllegalStateException("Kits already set.");
        }

        /* renamed from: a */
        public C17561a m18050a(C17670j jVar) {
            if (jVar == null) {
                throw new IllegalArgumentException("PriorityThreadPoolExecutor must not be null.");
            } else if (this.f55757c == null) {
                this.f55757c = jVar;
                return this;
            } else {
                throw new IllegalStateException("PriorityThreadPoolExecutor already set.");
            }
        }

        /* renamed from: a */
        public C17561a m18051a(AbstractC17571l lVar) {
            if (lVar == null) {
                throw new IllegalArgumentException("Logger must not be null.");
            } else if (this.f55759e == null) {
                this.f55759e = lVar;
                return this;
            } else {
                throw new IllegalStateException("Logger already set.");
            }
        }

        /* renamed from: a */
        public C17561a m18049a(String str) {
            if (str == null) {
                throw new IllegalArgumentException("appIdentifier must not be null.");
            } else if (this.f55762h == null) {
                this.f55762h = str;
                return this;
            } else {
                throw new IllegalStateException("appIdentifier already set.");
            }
        }

        /* renamed from: b */
        public C17561a m18045b(String str) {
            if (str == null) {
                throw new IllegalArgumentException("appInstallIdentifier must not be null.");
            } else if (this.f55761g == null) {
                this.f55761g = str;
                return this;
            } else {
                throw new IllegalStateException("appInstallIdentifier already set.");
            }
        }

        /* renamed from: a */
        public C17561a m18047a(boolean z) {
            this.f55760f = z;
            return this;
        }

        /* renamed from: a */
        public C17561a m18052a(AbstractC17564g<C17558d> gVar) {
            if (gVar == null) {
                throw new IllegalArgumentException("initializationCallback must not be null.");
            } else if (this.f55763i == null) {
                this.f55763i = gVar;
                return this;
            } else {
                throw new IllegalStateException("initializationCallback already set.");
            }
        }

        /* renamed from: a */
        public C17558d m18054a() {
            Map map;
            if (this.f55757c == null) {
                this.f55757c = C17670j.m17689a();
            }
            if (this.f55758d == null) {
                this.f55758d = new Handler(Looper.getMainLooper());
            }
            if (this.f55759e == null) {
                if (this.f55760f) {
                    this.f55759e = new C17557c(3);
                } else {
                    this.f55759e = new C17557c();
                }
            }
            if (this.f55762h == null) {
                this.f55762h = this.f55755a.getPackageName();
            }
            if (this.f55763i == null) {
                this.f55763i = AbstractC17564g.f55771d;
            }
            AbstractC17568i[] iVarArr = this.f55756b;
            if (iVarArr == null) {
                map = new HashMap();
            } else {
                map = C17558d.m18074b(Arrays.asList(iVarArr));
            }
            Map map2 = map;
            Context applicationContext = this.f55755a.getApplicationContext();
            return new C17558d(applicationContext, map2, this.f55757c, this.f55758d, this.f55759e, this.f55760f, this.f55763i, new IdManager(applicationContext, this.f55762h, this.f55761g, map2.values()), C17558d.m18069d(this.f55755a));
        }
    }

    /* renamed from: a */
    static C17558d m18087a() {
        if (f55736e != null) {
            return f55736e;
        }
        throw new IllegalStateException("Must Initialize Fabric before using singleton()");
    }

    C17558d(Context context, Map<Class<? extends AbstractC17568i>, AbstractC17568i> map, C17670j jVar, Handler handler, AbstractC17571l lVar, boolean z, AbstractC17564g gVar, IdManager idManager, Activity activity) {
        this.f55741j = context;
        this.f55742k = map;
        this.f55743l = jVar;
        this.f55744m = handler;
        this.f55739h = lVar;
        this.f55740i = z;
        this.f55745n = gVar;
        this.f55746o = m18086a(map.size());
        this.f55747p = idManager;
        m18085a(activity);
    }

    /* renamed from: a */
    public static C17558d m18083a(Context context, AbstractC17568i... iVarArr) {
        if (f55736e == null) {
            synchronized (C17558d.class) {
                if (f55736e == null) {
                    m18068d(new C17561a(context).m18046a(iVarArr).m18054a());
                }
            }
        }
        return f55736e;
    }

    /* renamed from: a */
    public static C17558d m18082a(C17558d dVar) {
        if (f55736e == null) {
            synchronized (C17558d.class) {
                if (f55736e == null) {
                    m18068d(dVar);
                }
            }
        }
        return f55736e;
    }

    /* renamed from: d */
    private static void m18068d(C17558d dVar) {
        f55736e = dVar;
        dVar.m18058n();
    }

    /* renamed from: a */
    public C17558d m18085a(Activity activity) {
        this.f55749r = new WeakReference<>(activity);
        return this;
    }

    /* renamed from: b */
    public Activity m18077b() {
        WeakReference<Activity> weakReference = this.f55749r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: n */
    private void m18058n() {
        this.f55748q = new C17552a(this.f55741j);
        this.f55748q.m18096a(new C17552a.AbstractC17555b() { // from class: io.fabric.sdk.android.d.1
            @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
            /* renamed from: a */
            public void mo18056a(Activity activity, Bundle bundle) {
                C17558d.this.m18085a(activity);
            }

            @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
            /* renamed from: a */
            public void mo18057a(Activity activity) {
                C17558d.this.m18085a(activity);
            }

            @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
            /* renamed from: b */
            public void mo18055b(Activity activity) {
                C17558d.this.m18085a(activity);
            }
        });
        m18084a(this.f55741j);
    }

    /* renamed from: a */
    void m18084a(Context context) {
        StringBuilder sb;
        Future<Map<String, C17570k>> b = m18076b(context);
        Collection<AbstractC17568i> h = m18064h();
        C17572m mVar = new C17572m(b, h);
        ArrayList<AbstractC17568i> arrayList = new ArrayList(h);
        Collections.sort(arrayList);
        mVar.m18035a(context, this, AbstractC17564g.f55771d, this.f55747p);
        for (AbstractC17568i iVar : arrayList) {
            iVar.m18035a(context, this, this.f55746o, this.f55747p);
        }
        mVar.m18030s();
        if (m18063i().mo18002a(f55732a, 3)) {
            sb = new StringBuilder("Initializing ");
            sb.append(m18070d());
            sb.append(" [Version: ");
            sb.append(m18073c());
            sb.append("], with the following kits:\n");
        } else {
            sb = null;
        }
        for (AbstractC17568i iVar2 : arrayList) {
            iVar2.f55775j.mo17716c(mVar.f55775j);
            m18079a(this.f55742k, iVar2);
            iVar2.m18030s();
            if (sb != null) {
                sb.append(iVar2.mo18014b());
                sb.append(" [Version: ");
                sb.append(iVar2.mo18019a());
                sb.append("]\n");
            }
        }
        if (sb != null) {
            m18063i().mo18001a(f55732a, sb.toString());
        }
    }

    /* renamed from: a */
    void m18079a(Map<Class<? extends AbstractC17568i>, AbstractC17568i> map, AbstractC17568i iVar) {
        Class<?>[] a;
        AbstractC17654c cVar = iVar.f55779n;
        if (cVar != null) {
            for (Class<?> cls : cVar.m17726a()) {
                if (cls.isInterface()) {
                    for (AbstractC17568i iVar2 : map.values()) {
                        if (cls.isAssignableFrom(iVar2.getClass())) {
                            iVar.f55775j.mo17716c(iVar2.f55775j);
                        }
                    }
                } else if (map.get(cls) != null) {
                    iVar.f55775j.mo17716c(map.get(cls).f55775j);
                } else {
                    throw new UnmetDependencyException("Referenced Kit was null, does the kit exist?");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static Activity m18069d(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    /* renamed from: e */
    public C17552a m18067e() {
        return this.f55748q;
    }

    /* renamed from: f */
    public ExecutorService m18066f() {
        return this.f55743l;
    }

    /* renamed from: g */
    public Handler m18065g() {
        return this.f55744m;
    }

    /* renamed from: h */
    public Collection<AbstractC17568i> m18064h() {
        return this.f55742k.values();
    }

    /* renamed from: a */
    public static <T extends AbstractC17568i> T m18081a(Class<T> cls) {
        return (T) m18087a().f55742k.get(cls);
    }

    /* renamed from: i */
    public static AbstractC17571l m18063i() {
        if (f55736e == null) {
            return f55737f;
        }
        return f55736e.f55739h;
    }

    /* renamed from: j */
    public static boolean m18062j() {
        if (f55736e == null) {
            return false;
        }
        return f55736e.f55740i;
    }

    /* renamed from: k */
    public static boolean m18061k() {
        return f55736e != null && f55736e.f55750s.get();
    }

    /* renamed from: l */
    public String m18060l() {
        return this.f55747p.m17857c();
    }

    /* renamed from: m */
    public String m18059m() {
        return this.f55747p.m17860b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Map<Class<? extends AbstractC17568i>, AbstractC17568i> m18074b(Collection<? extends AbstractC17568i> collection) {
        HashMap hashMap = new HashMap(collection.size());
        m18078a(hashMap, collection);
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static void m18078a(Map<Class<? extends AbstractC17568i>, AbstractC17568i> map, Collection<? extends AbstractC17568i> collection) {
        for (AbstractC17568i iVar : collection) {
            map.put(iVar.getClass(), iVar);
            if (iVar instanceof AbstractC17569j) {
                m18078a(map, ((AbstractC17569j) iVar).mo18023c());
            }
        }
    }

    /* renamed from: a */
    AbstractC17564g<?> m18086a(final int i) {
        return new AbstractC17564g() { // from class: io.fabric.sdk.android.d.2

            /* renamed from: a */
            final CountDownLatch f55752a;

            {
                this.f55752a = new CountDownLatch(i);
            }

            @Override // io.fabric.sdk.android.AbstractC17564g
            /* renamed from: a */
            public void mo18038a(Object obj) {
                this.f55752a.countDown();
                if (this.f55752a.getCount() == 0) {
                    C17558d.this.f55750s.set(true);
                    C17558d.this.f55745n.mo18038a((AbstractC17564g) C17558d.this);
                }
            }

            @Override // io.fabric.sdk.android.AbstractC17564g
            /* renamed from: a */
            public void mo18039a(Exception exc) {
                C17558d.this.f55745n.mo18039a(exc);
            }
        };
    }

    /* renamed from: b */
    Future<Map<String, C17570k>> m18076b(Context context) {
        return m18066f().submit(new CallableC17563f(context.getPackageCodePath()));
    }
}
