package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.internal.C2699h;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2961k;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.AbstractC3650gc;
import com.google.android.gms.measurement.internal.AbstractC3654gg;
import com.google.android.gms.measurement.p199a.C3476a;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mi */
/* loaded from: classes.dex */
public class C3418mi {

    /* renamed from: b */
    private static volatile C3418mi f20460b = null;

    /* renamed from: h */
    private static Boolean f20461h = null;

    /* renamed from: i */
    private static Boolean f20462i = null;

    /* renamed from: j */
    private static boolean f20463j = false;

    /* renamed from: k */
    private static Boolean f20464k = null;
    @VisibleForTesting

    /* renamed from: l */
    private static String f20465l = "use_dynamite_api";
    @VisibleForTesting

    /* renamed from: m */
    private static String f20466m = "allow_remote_dynamite";

    /* renamed from: n */
    private static boolean f20467n;

    /* renamed from: o */
    private static boolean f20468o;

    /* renamed from: a */
    protected final AbstractC2956f f20469a;

    /* renamed from: c */
    private final String f20470c;

    /* renamed from: d */
    private final ExecutorService f20471d;

    /* renamed from: e */
    private final C3476a f20472e;

    /* renamed from: f */
    private List<Pair<AbstractC3654gg, BinderC3420b>> f20473f;

    /* renamed from: g */
    private int f20474g;

    /* renamed from: p */
    private boolean f20475p;

    /* renamed from: q */
    private String f20476q;

    /* renamed from: r */
    private AbstractC3381kz f20477r;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$d */
    /* loaded from: classes.dex */
    class C3422d implements Application.ActivityLifecycleCallbacks {
        C3422d() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C3418mi.this.m17297a(new C3072ae(this, activity, bundle));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C3418mi.this.m17297a(new C3074ag(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C3418mi.this.m17297a(new C3073af(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C3418mi.this.m17297a(new C3076ai(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C3418mi.this.m17297a(new C3075ah(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            BinderC3325ix ixVar = new BinderC3325ix();
            C3418mi.this.m17297a(new C3078ak(this, activity, ixVar));
            Bundle b = ixVar.m17427b(50L);
            if (b != null) {
                bundle.putAll(b);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C3418mi.this.m17297a(new C3077aj(this, activity));
        }
    }

    /* renamed from: a */
    public static C3418mi m17303a(@NonNull Context context) {
        return m17301a(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$a */
    /* loaded from: classes.dex */
    public abstract class AbstractRunnableC3419a implements Runnable {

        /* renamed from: a */
        final long f20478a;

        /* renamed from: b */
        final long f20479b;

        /* renamed from: c */
        private final boolean f20480c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC3419a(C3418mi miVar) {
            this(true);
        }

        /* renamed from: a */
        abstract void mo17244a() throws RemoteException;

        /* renamed from: b */
        protected void mo17245b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC3419a(boolean z) {
            this.f20478a = C3418mi.this.f20469a.mo18446a();
            this.f20479b = C3418mi.this.f20469a.mo18445b();
            this.f20480c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3418mi.this.f20475p) {
                mo17245b();
                return;
            }
            try {
                mo17244a();
            } catch (Exception e) {
                C3418mi.this.m17288a(e, false, this.f20480c);
                mo17245b();
            }
        }
    }

    /* renamed from: a */
    public static C3418mi m17301a(Context context, String str, String str2, String str3, Bundle bundle) {
        C2793aa.m19050a(context);
        if (f20460b == null) {
            synchronized (C3418mi.class) {
                if (f20460b == null) {
                    f20460b = new C3418mi(context, str, str2, str3, bundle);
                }
            }
        }
        return f20460b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$b */
    /* loaded from: classes.dex */
    public static class BinderC3420b extends AbstractBinderC3413md {

        /* renamed from: a */
        private final AbstractC3654gg f20482a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC3420b(AbstractC3654gg ggVar) {
            this.f20482a = ggVar;
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3414me
        /* renamed from: a */
        public final void mo17247a(String str, String str2, Bundle bundle, long j) {
            this.f20482a.mo14233a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3414me
        /* renamed from: p_ */
        public final int mo17246p_() {
            return System.identityHashCode(this.f20482a);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$c */
    /* loaded from: classes.dex */
    static class BinderC3421c extends AbstractBinderC3413md {

        /* renamed from: a */
        private final AbstractC3650gc f20483a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC3421c(AbstractC3650gc gcVar) {
            this.f20483a = gcVar;
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3414me
        /* renamed from: a */
        public final void mo17247a(String str, String str2, Bundle bundle, long j) {
            this.f20483a.mo16205a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3414me
        /* renamed from: p_ */
        public final int mo17246p_() {
            return System.identityHashCode(this.f20483a);
        }
    }

    /* renamed from: a */
    public final C3476a m17308a() {
        return this.f20472e;
    }

    private C3418mi(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !m17264c(str2, str3)) {
            this.f20470c = "FA";
        } else {
            this.f20470c = str;
        }
        this.f20469a = C2961k.m18442e();
        this.f20471d = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.f20472e = new C3476a(this);
        boolean z = false;
        if (!(!m17256f(context) || m17248k())) {
            this.f20476q = null;
            this.f20475p = true;
            Log.w(this.f20470c, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (!m17264c(str2, str3)) {
            this.f20476q = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null ? true : z)) {
                    Log.w(this.f20470c, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f20470c, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
                this.f20475p = true;
                return;
            }
        } else {
            this.f20476q = str2;
        }
        m17297a(new C3100b(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f20470c, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C3422d());
        }
    }

    /* renamed from: f */
    private static boolean m17256f(Context context) {
        try {
            C2699h.m19418a(context);
            return C2699h.m19419a() != null;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m17264c(String str, String str2) {
        return (str2 == null || str == null || m17248k()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m17297a(AbstractRunnableC3419a aVar) {
        this.f20471d.execute(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC3381kz m17300a(Context context, boolean z) {
        DynamiteModule.AbstractC3003a aVar;
        try {
            if (z) {
                aVar = DynamiteModule.f19838e;
            } else {
                aVar = DynamiteModule.f19835b;
            }
            return AbstractBinderC3353jy.asInterface(DynamiteModule.m18304a(context, aVar, ModuleDescriptor.MODULE_ID).m18299a("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            m17288a((Exception) e, true, false);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m17254g(Context context) {
        return DynamiteModule.m18297b(context, ModuleDescriptor.MODULE_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static int m17252h(Context context) {
        return DynamiteModule.m18303a(context, ModuleDescriptor.MODULE_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m17288a(Exception exc, boolean z, boolean z2) {
        this.f20475p |= z;
        if (z) {
            Log.w(this.f20470c, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            m17306a(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
        Log.w(this.f20470c, "Error with data collection. Data lost.", exc);
    }

    /* renamed from: k */
    private static boolean m17248k() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final void m17290a(AbstractC3650gc gcVar) {
        m17297a(new C3355k(this, gcVar));
    }

    /* renamed from: a */
    public final void m17289a(AbstractC3654gg ggVar) {
        C2793aa.m19050a(ggVar);
        m17297a(new C3435x(this, ggVar));
    }

    /* renamed from: b */
    public final void m17273b(AbstractC3654gg ggVar) {
        C2793aa.m19050a(ggVar);
        m17297a(new C3436y(this, ggVar));
    }

    /* renamed from: a */
    public final void m17286a(@NonNull String str, Bundle bundle) {
        m17282a(null, str, bundle, false, true, null);
    }

    /* renamed from: a */
    public final void m17284a(String str, String str2, Bundle bundle) {
        m17282a(str, str2, bundle, true, true, null);
    }

    /* renamed from: a */
    public final void m17283a(String str, String str2, Bundle bundle, long j) {
        m17282a(str, str2, bundle, true, false, Long.valueOf(j));
    }

    /* renamed from: a */
    private final void m17282a(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m17297a(new C3070ac(this, l, str, str2, bundle, z, z2));
    }

    /* renamed from: a */
    public final void m17285a(String str, String str2) {
        m17280a((String) null, str, (Object) str2, false);
    }

    /* renamed from: a */
    public final void m17281a(String str, String str2, Object obj) {
        m17280a(str, str2, obj, true);
    }

    /* renamed from: a */
    private final void m17280a(String str, String str2, Object obj, boolean z) {
        m17297a(new C3068aa(this, str, str2, obj, z));
    }

    /* renamed from: a */
    public final void m17299a(Bundle bundle) {
        m17297a(new C3071ad(this, bundle));
    }

    /* renamed from: b */
    public final void m17270b(String str, String str2, Bundle bundle) {
        m17297a(new C3424mk(this, str, str2, bundle));
    }

    /* renamed from: b */
    public final List<Bundle> m17271b(String str, String str2) {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3155d(this, str, str2, ixVar));
        List<Bundle> list = (List) BinderC3325ix.m17428a(ixVar.m17427b(DefaultRenderersFactory.f13167a), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final void m17287a(String str) {
        m17297a(new C3127c(this, str));
    }

    /* renamed from: a */
    public final void m17304a(Activity activity, String str, String str2) {
        m17297a(new C3216f(this, activity, str, str2));
    }

    /* renamed from: a */
    public final void m17278a(boolean z) {
        m17297a(new C3183e(this, z));
    }

    /* renamed from: b */
    public final void m17277b() {
        m17297a(new C3274h(this));
    }

    /* renamed from: a */
    public final void m17305a(long j) {
        m17297a(new C3243g(this, j));
    }

    /* renamed from: b */
    public final void m17276b(long j) {
        m17297a(new C3328j(this, j));
    }

    /* renamed from: b */
    public final void m17272b(String str) {
        m17297a(new C3301i(this, str));
    }

    /* renamed from: c */
    public final void m17265c(String str) {
        m17297a(new C3382l(this, str));
    }

    /* renamed from: c */
    public final String m17268c() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3425n(this, ixVar));
        return ixVar.m17429a(500L);
    }

    /* renamed from: d */
    public final String m17263d() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3409m(this, ixVar));
        return ixVar.m17429a(50L);
    }

    /* renamed from: e */
    public final long m17259e() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3427p(this, ixVar));
        Long l = (Long) BinderC3325ix.m17428a(ixVar.m17427b(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f20469a.mo18446a()).nextLong();
        int i = this.f20474g + 1;
        this.f20474g = i;
        return nextLong + i;
    }

    /* renamed from: f */
    public final String m17257f() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3426o(this, ixVar));
        return ixVar.m17429a(500L);
    }

    /* renamed from: g */
    public final String m17255g() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3429r(this, ixVar));
        return ixVar.m17429a(500L);
    }

    /* renamed from: a */
    public final Map<String, Object> m17279a(String str, String str2, boolean z) {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3428q(this, str, str2, z, ixVar));
        Bundle b = ixVar.m17427b(DefaultRenderersFactory.f13167a);
        if (b == null || b.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(b.size());
        for (String str3 : b.keySet()) {
            Object obj = b.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public final void m17306a(int i, String str, Object obj, Object obj2, Object obj3) {
        m17297a(new C3431t(this, false, 5, str, obj, null, null));
    }

    /* renamed from: a */
    public final Bundle m17298a(Bundle bundle, boolean z) {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3430s(this, bundle, ixVar));
        if (z) {
            return ixVar.m17427b(DefaultRenderersFactory.f13167a);
        }
        return null;
    }

    /* renamed from: d */
    public final int m17260d(String str) {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3433v(this, str, ixVar));
        Integer num = (Integer) BinderC3325ix.m17428a(ixVar.m17427b(WorkRequest.f8541e), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @WorkerThread
    /* renamed from: h */
    public final String m17253h() {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3432u(this, ixVar));
        return ixVar.m17429a(120000L);
    }

    /* renamed from: i */
    public final String m17251i() {
        return this.f20476q;
    }

    /* renamed from: a */
    public final Object m17307a(int i) {
        BinderC3325ix ixVar = new BinderC3325ix();
        m17297a(new C3434w(this, ixVar, i));
        return BinderC3325ix.m17428a(ixVar.m17427b(15000L), Object.class);
    }

    /* renamed from: b */
    public final void m17269b(boolean z) {
        m17297a(new C3437z(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m17250i(Context context) {
        synchronized (C3418mi.class) {
            try {
            } catch (Exception e) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e);
                f20461h = false;
                f20462i = false;
            }
            if (f20461h != null && f20462i != null) {
                return;
            }
            if (m17302a(context, "app_measurement_internal_disable_startup_flags")) {
                f20461h = false;
                f20462i = false;
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
            f20461h = Boolean.valueOf(sharedPreferences.getBoolean(f20465l, false));
            f20462i = Boolean.valueOf(sharedPreferences.getBoolean(f20466m, false));
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.remove(f20465l);
            edit.remove(f20466m);
            edit.apply();
        }
    }

    /* renamed from: b */
    public static boolean m17275b(Context context) {
        m17250i(context);
        synchronized (C3418mi.class) {
            if (!f20463j) {
                try {
                    String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "measurement.dynamite.enabled", "");
                    if ("true".equals(str)) {
                        f20464k = true;
                    } else if ("false".equals(str)) {
                        f20464k = false;
                    } else {
                        f20464k = null;
                    }
                    f20463j = true;
                } catch (Exception e) {
                    Log.e("FA", "Unable to call SystemProperties.get()", e);
                    f20464k = null;
                    f20463j = true;
                }
            }
        }
        Boolean bool = f20464k;
        if (bool == null) {
            bool = f20461h;
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    private static boolean m17302a(Context context, @Size(min = 1) String str) {
        C2793aa.m19048a(str);
        try {
            ApplicationInfo a = C2775c.m19172a(context).m19177a(context.getPackageName(), 128);
            if (!(a == null || a.metaData == null)) {
                return a.metaData.getBoolean(str);
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
