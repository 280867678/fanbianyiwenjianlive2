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
import androidx.work.s;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.internal.h;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.common.util.k;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.c6;
import com.google.android.gms.measurement.internal.g6;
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
/* loaded from: classes.dex */
public class ic {
    private static volatile ic j = null;
    private static Boolean k = null;
    private static Boolean l = null;
    private static boolean m = false;
    private static Boolean n = null;
    @VisibleForTesting
    private static String o = "use_dynamite_api";
    @VisibleForTesting
    private static String p = "allow_remote_dynamite";
    private static boolean q;
    private static boolean r;

    /* renamed from: a  reason: collision with root package name */
    private final String f6240a;

    /* renamed from: b  reason: collision with root package name */
    protected final g f6241b;

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f6242c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.android.gms.measurement.a.a f6243d;
    private List<Pair<g6, b>> e;
    private int f;
    private boolean g;
    private String h;
    private za i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* loaded from: classes.dex */
    public abstract class a implements Runnable {
        final long o0;
        final long p0;
        private final boolean q0;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ic icVar) {
            this(true);
        }

        abstract void a() throws RemoteException;

        protected void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ic.this.g) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e) {
                ic.this.a(e, false, this.q0);
                b();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(boolean z) {
            this.o0 = ic.this.f6241b.b();
            this.p0 = ic.this.f6241b.a();
            this.q0 = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* loaded from: classes.dex */
    public static class b extends dc {

        /* renamed from: d  reason: collision with root package name */
        private final g6 f6244d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(g6 g6Var) {
            this.f6244d = g6Var;
        }

        @Override // com.google.android.gms.internal.measurement.ec
        public final void a(String str, String str2, Bundle bundle, long j) {
            this.f6244d.a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.ec
        public final int zza() {
            return System.identityHashCode(this.f6244d);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* loaded from: classes.dex */
    static class c extends dc {

        /* renamed from: d  reason: collision with root package name */
        private final c6 f6245d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(c6 c6Var) {
            this.f6245d = c6Var;
        }

        @Override // com.google.android.gms.internal.measurement.ec
        public final void a(String str, String str2, Bundle bundle, long j) {
            this.f6245d.a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.ec
        public final int zza() {
            return System.identityHashCode(this.f6245d);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* loaded from: classes.dex */
    class d implements Application.ActivityLifecycleCallbacks {
        d() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ic.this.a(new e0(this, activity, bundle));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ic.this.a(new j0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ic.this.a(new i0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ic.this.a(new f0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            x8 x8Var = new x8();
            ic.this.a(new k0(this, activity, x8Var));
            Bundle b2 = x8Var.b(50L);
            if (b2 != null) {
                bundle.putAll(b2);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ic.this.a(new g0(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ic.this.a(new h0(this, activity));
        }
    }

    private ic(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !c(str2, str3)) {
            this.f6240a = "FA";
        } else {
            this.f6240a = str;
        }
        this.f6241b = k.e();
        this.f6242c = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.f6243d = new com.google.android.gms.measurement.a.a(this);
        boolean z = false;
        if (!(!f(context) || k())) {
            this.h = null;
            this.g = true;
            Log.w(this.f6240a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (!c(str2, str3)) {
            this.h = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null ? true : z)) {
                    Log.w(this.f6240a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f6240a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
                this.g = true;
                return;
            }
        } else {
            this.h = str2;
        }
        a(new com.google.android.gms.internal.measurement.b(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f6240a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new d());
        }
    }

    public static ic a(@NonNull Context context) {
        return a(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(String str, String str2) {
        return (str2 == null || str == null || k()) ? false : true;
    }

    private static boolean f(Context context) {
        try {
            h.a(context);
        } catch (IllegalStateException unused) {
        }
        return h.b() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(Context context) {
        return DynamiteModule.b(context, ModuleDescriptor.MODULE_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
    }

    private static boolean k() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void b(g6 g6Var) {
        a0.a(g6Var);
        a(new y(this, g6Var));
    }

    public final String d() {
        x8 x8Var = new x8();
        a(new m(this, x8Var));
        return x8Var.a(50L);
    }

    public final long e() {
        x8 x8Var = new x8();
        a(new p(this, x8Var));
        Long l2 = (Long) x8.a(x8Var.b(500L), Long.class);
        if (l2 != null) {
            return l2.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f6241b.b()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return nextLong + i;
    }

    public final String i() {
        return this.h;
    }

    public static ic a(Context context, String str, String str2, String str3, Bundle bundle) {
        a0.a(context);
        if (j == null) {
            synchronized (ic.class) {
                if (j == null) {
                    j = new ic(context, str, str2, str3, bundle);
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(Context context) {
        synchronized (ic.class) {
            try {
            } catch (Exception e) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e);
                k = false;
                l = false;
            }
            if (k != null && l != null) {
                return;
            }
            if (a(context, "app_measurement_internal_disable_startup_flags")) {
                k = false;
                l = false;
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
            k = Boolean.valueOf(sharedPreferences.getBoolean(o, false));
            l = Boolean.valueOf(sharedPreferences.getBoolean(p, false));
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.remove(o);
            edit.remove(p);
            edit.apply();
        }
    }

    public final void c(String str) {
        a(new l(this, str));
    }

    public final String g() {
        x8 x8Var = new x8();
        a(new r(this, x8Var));
        return x8Var.a(500L);
    }

    @WorkerThread
    public final String h() {
        x8 x8Var = new x8();
        a(new u(this, x8Var));
        return x8Var.a(120000L);
    }

    public final void b(String str, String str2, Bundle bundle) {
        a(new kc(this, str, str2, bundle));
    }

    public final String c() {
        x8 x8Var = new x8();
        a(new n(this, x8Var));
        return x8Var.a(500L);
    }

    public final String f() {
        x8 x8Var = new x8();
        a(new o(this, x8Var));
        return x8Var.a(500L);
    }

    public final List<Bundle> b(String str, String str2) {
        x8 x8Var = new x8();
        a(new com.google.android.gms.internal.measurement.d(this, str, str2, x8Var));
        List<Bundle> list = (List) x8.a(x8Var.b(DefaultRenderersFactory.e), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final int d(String str) {
        x8 x8Var = new x8();
        a(new v(this, str, x8Var));
        Integer num = (Integer) x8.a(x8Var.b(s.f), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void b() {
        a(new h(this));
    }

    public final com.google.android.gms.measurement.a.a a() {
        return this.f6243d;
    }

    public final void b(long j2) {
        a(new j(this, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(a aVar) {
        this.f6242c.execute(aVar);
    }

    public final void b(String str) {
        a(new i(this, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final za a(Context context, boolean z) {
        DynamiteModule.a aVar;
        try {
            if (z) {
                aVar = DynamiteModule.m;
            } else {
                aVar = DynamiteModule.j;
            }
            return y9.asInterface(DynamiteModule.a(context, aVar, ModuleDescriptor.MODULE_ID).a("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            a((Exception) e, true, false);
            return null;
        }
    }

    public final void b(boolean z) {
        a(new z(this, z));
    }

    public static boolean b(Context context) {
        i(context);
        synchronized (ic.class) {
            if (!m) {
                try {
                    String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "measurement.dynamite.enabled", "");
                    if ("true".equals(str)) {
                        n = true;
                    } else if ("false".equals(str)) {
                        n = false;
                    } else {
                        n = null;
                    }
                    m = true;
                } catch (Exception e) {
                    Log.e("FA", "Unable to call SystemProperties.get()", e);
                    n = null;
                    m = true;
                }
            }
        }
        Boolean bool = n;
        if (bool == null) {
            bool = k;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        if (z) {
            Log.w(this.f6240a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            a(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
        Log.w(this.f6240a, "Error with data collection. Data lost.", exc);
    }

    public final void a(c6 c6Var) {
        a(new k(this, c6Var));
    }

    public final void a(g6 g6Var) {
        a0.a(g6Var);
        a(new x(this, g6Var));
    }

    public final void a(@NonNull String str, Bundle bundle) {
        a(null, str, bundle, false, true, null);
    }

    public final void a(String str, String str2, Bundle bundle) {
        a(str, str2, bundle, true, true, null);
    }

    public final void a(String str, String str2, Bundle bundle, long j2) {
        a(str, str2, bundle, true, false, Long.valueOf(j2));
    }

    private final void a(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l2) {
        a(new c0(this, l2, str, str2, bundle, z, z2));
    }

    public final void a(String str, String str2) {
        a((String) null, str, (Object) str2, false);
    }

    public final void a(String str, String str2, Object obj) {
        a(str, str2, obj, true);
    }

    private final void a(String str, String str2, Object obj, boolean z) {
        a(new a0(this, str, str2, obj, z));
    }

    public final void a(Bundle bundle) {
        a(new d0(this, bundle));
    }

    public final void a(String str) {
        a(new com.google.android.gms.internal.measurement.c(this, str));
    }

    public final void a(Activity activity, String str, String str2) {
        a(new f(this, activity, str, str2));
    }

    public final void a(boolean z) {
        a(new e(this, z));
    }

    public final void a(long j2) {
        a(new g(this, j2));
    }

    public final Map<String, Object> a(String str, String str2, boolean z) {
        x8 x8Var = new x8();
        a(new q(this, str, str2, z, x8Var));
        Bundle b2 = x8Var.b(DefaultRenderersFactory.e);
        if (b2 == null || b2.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap(b2.size());
        for (String str3 : b2.keySet()) {
            Object obj = b2.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        a(new t(this, false, 5, str, obj, null, null));
    }

    public final Bundle a(Bundle bundle, boolean z) {
        x8 x8Var = new x8();
        a(new s(this, bundle, x8Var));
        if (z) {
            return x8Var.b(DefaultRenderersFactory.e);
        }
        return null;
    }

    public final Object a(int i) {
        x8 x8Var = new x8();
        a(new w(this, x8Var, i));
        return x8.a(x8Var.b(15000L), Object.class);
    }

    private static boolean a(Context context, @Size(min = 1) String str) {
        a0.b(str);
        try {
            ApplicationInfo a2 = com.google.android.gms.common.p.c.a(context).a(context.getPackageName(), 128);
            if (!(a2 == null || a2.metaData == null)) {
                return a2.metaData.getBoolean(str);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
