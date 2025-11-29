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
import com.google.android.gms.common.api.internal.C3062h;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3324k;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.AbstractC4013gc;
import com.google.android.gms.measurement.internal.AbstractC4017gg;
import com.google.android.gms.measurement.p219a.C3839a;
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
public class C3781mi {

    /* renamed from: b */
    private static volatile C3781mi f22486b = null;

    /* renamed from: h */
    private static Boolean f22487h = null;

    /* renamed from: i */
    private static Boolean f22488i = null;

    /* renamed from: j */
    private static boolean f22489j = false;

    /* renamed from: k */
    private static Boolean f22490k = null;
    @VisibleForTesting

    /* renamed from: l */
    private static String f22491l = "use_dynamite_api";
    @VisibleForTesting

    /* renamed from: m */
    private static String f22492m = "allow_remote_dynamite";

    /* renamed from: n */
    private static boolean f22493n;

    /* renamed from: o */
    private static boolean f22494o;

    /* renamed from: a */
    protected final AbstractC3319f f22495a;

    /* renamed from: c */
    private final String f22496c;

    /* renamed from: d */
    private final ExecutorService f22497d;

    /* renamed from: e */
    private final C3839a f22498e;

    /* renamed from: f */
    private List<Pair<AbstractC4017gg, BinderC3783b>> f22499f;

    /* renamed from: g */
    private int f22500g;

    /* renamed from: p */
    private boolean f22501p;

    /* renamed from: q */
    private String f22502q;

    /* renamed from: r */
    private AbstractC3744kz f22503r;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$d */
    /* loaded from: classes.dex */
    class C3785d implements Application.ActivityLifecycleCallbacks {
        C3785d() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C3781mi.this.m19882a(new C3435ae(this, activity, bundle));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C3781mi.this.m19882a(new C3437ag(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C3781mi.this.m19882a(new C3436af(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C3781mi.this.m19882a(new C3439ai(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C3781mi.this.m19882a(new C3438ah(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            BinderC3688ix ixVar = new BinderC3688ix();
            C3781mi.this.m19882a(new C3441ak(this, activity, ixVar));
            Bundle b = ixVar.m20012b(50L);
            if (b != null) {
                bundle.putAll(b);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C3781mi.this.m19882a(new C3440aj(this, activity));
        }
    }

    /* renamed from: a */
    public static C3781mi m19888a(@NonNull Context context) {
        return m19886a(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$a */
    /* loaded from: classes.dex */
    public abstract class AbstractRunnableC3782a implements Runnable {

        /* renamed from: a */
        final long f22504a;

        /* renamed from: b */
        final long f22505b;

        /* renamed from: c */
        private final boolean f22506c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC3782a(C3781mi miVar) {
            this(true);
        }

        /* renamed from: a */
        abstract void mo19829a() throws RemoteException;

        /* renamed from: b */
        protected void mo19830b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractRunnableC3782a(boolean z) {
            this.f22504a = C3781mi.this.f22495a.mo21031a();
            this.f22505b = C3781mi.this.f22495a.mo21030b();
            this.f22506c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3781mi.this.f22501p) {
                mo19830b();
                return;
            }
            try {
                mo19829a();
            } catch (Exception e) {
                C3781mi.this.m19873a(e, false, this.f22506c);
                mo19830b();
            }
        }
    }

    /* renamed from: a */
    public static C3781mi m19886a(Context context, String str, String str2, String str3, Bundle bundle) {
        C3156aa.m21635a(context);
        if (f22486b == null) {
            synchronized (C3781mi.class) {
                if (f22486b == null) {
                    f22486b = new C3781mi(context, str, str2, str3, bundle);
                }
            }
        }
        return f22486b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$b */
    /* loaded from: classes.dex */
    public static class BinderC3783b extends AbstractBinderC3776md {

        /* renamed from: a */
        private final AbstractC4017gg f22508a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC3783b(AbstractC4017gg ggVar) {
            this.f22508a = ggVar;
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3777me
        /* renamed from: a */
        public final void mo19832a(String str, String str2, Bundle bundle, long j) {
            this.f22508a.mo16818a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3777me
        /* renamed from: o_ */
        public final int mo19831o_() {
            return System.identityHashCode(this.f22508a);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.mi$c */
    /* loaded from: classes.dex */
    static class BinderC3784c extends AbstractBinderC3776md {

        /* renamed from: a */
        private final AbstractC4013gc f22509a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC3784c(AbstractC4013gc gcVar) {
            this.f22509a = gcVar;
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3777me
        /* renamed from: a */
        public final void mo19832a(String str, String str2, Bundle bundle, long j) {
            this.f22509a.mo18790a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3777me
        /* renamed from: o_ */
        public final int mo19831o_() {
            return System.identityHashCode(this.f22509a);
        }
    }

    /* renamed from: a */
    public final C3839a m19893a() {
        return this.f22498e;
    }

    private C3781mi(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !m19849c(str2, str3)) {
            this.f22496c = "FA";
        } else {
            this.f22496c = str;
        }
        this.f22495a = C3324k.m21027e();
        this.f22497d = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.f22498e = new C3839a(this);
        boolean z = false;
        if (!(!m19841f(context) || m19833k())) {
            this.f22502q = null;
            this.f22501p = true;
            Log.w(this.f22496c, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (!m19849c(str2, str3)) {
            this.f22502q = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null ? true : z)) {
                    Log.w(this.f22496c, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f22496c, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
                this.f22501p = true;
                return;
            }
        } else {
            this.f22502q = str2;
        }
        m19882a(new C3463b(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f22496c, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C3785d());
        }
    }

    /* renamed from: f */
    private static boolean m19841f(Context context) {
        try {
            C3062h.m22003a(context);
            return C3062h.m22004a() != null;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m19849c(String str, String str2) {
        return (str2 == null || str == null || m19833k()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m19882a(AbstractRunnableC3782a aVar) {
        this.f22497d.execute(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC3744kz m19885a(Context context, boolean z) {
        DynamiteModule.AbstractC3366a aVar;
        try {
            if (z) {
                aVar = DynamiteModule.f21864e;
            } else {
                aVar = DynamiteModule.f21861b;
            }
            return AbstractBinderC3716jy.asInterface(DynamiteModule.m20889a(context, aVar, ModuleDescriptor.MODULE_ID).m20884a("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            m19873a((Exception) e, true, false);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m19839g(Context context) {
        return DynamiteModule.m20882b(context, ModuleDescriptor.MODULE_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static int m19837h(Context context) {
        return DynamiteModule.m20888a(context, ModuleDescriptor.MODULE_ID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m19873a(Exception exc, boolean z, boolean z2) {
        this.f22501p |= z;
        if (z) {
            Log.w(this.f22496c, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            m19891a(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
        Log.w(this.f22496c, "Error with data collection. Data lost.", exc);
    }

    /* renamed from: k */
    private static boolean m19833k() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final void m19875a(AbstractC4013gc gcVar) {
        m19882a(new C3718k(this, gcVar));
    }

    /* renamed from: a */
    public final void m19874a(AbstractC4017gg ggVar) {
        C3156aa.m21635a(ggVar);
        m19882a(new C3798x(this, ggVar));
    }

    /* renamed from: b */
    public final void m19858b(AbstractC4017gg ggVar) {
        C3156aa.m21635a(ggVar);
        m19882a(new C3799y(this, ggVar));
    }

    /* renamed from: a */
    public final void m19871a(@NonNull String str, Bundle bundle) {
        m19867a(null, str, bundle, false, true, null);
    }

    /* renamed from: a */
    public final void m19869a(String str, String str2, Bundle bundle) {
        m19867a(str, str2, bundle, true, true, null);
    }

    /* renamed from: a */
    public final void m19868a(String str, String str2, Bundle bundle, long j) {
        m19867a(str, str2, bundle, true, false, Long.valueOf(j));
    }

    /* renamed from: a */
    private final void m19867a(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m19882a(new C3433ac(this, l, str, str2, bundle, z, z2));
    }

    /* renamed from: a */
    public final void m19870a(String str, String str2) {
        m19865a((String) null, str, (Object) str2, false);
    }

    /* renamed from: a */
    public final void m19866a(String str, String str2, Object obj) {
        m19865a(str, str2, obj, true);
    }

    /* renamed from: a */
    private final void m19865a(String str, String str2, Object obj, boolean z) {
        m19882a(new C3431aa(this, str, str2, obj, z));
    }

    /* renamed from: a */
    public final void m19884a(Bundle bundle) {
        m19882a(new C3434ad(this, bundle));
    }

    /* renamed from: b */
    public final void m19855b(String str, String str2, Bundle bundle) {
        m19882a(new C3787mk(this, str, str2, bundle));
    }

    /* renamed from: b */
    public final List<Bundle> m19856b(String str, String str2) {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3518d(this, str, str2, ixVar));
        List<Bundle> list = (List) BinderC3688ix.m20013a(ixVar.m20012b(DefaultRenderersFactory.f15193a), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final void m19872a(String str) {
        m19882a(new C3490c(this, str));
    }

    /* renamed from: a */
    public final void m19889a(Activity activity, String str, String str2) {
        m19882a(new C3579f(this, activity, str, str2));
    }

    /* renamed from: a */
    public final void m19863a(boolean z) {
        m19882a(new C3546e(this, z));
    }

    /* renamed from: b */
    public final void m19862b() {
        m19882a(new C3637h(this));
    }

    /* renamed from: a */
    public final void m19890a(long j) {
        m19882a(new C3606g(this, j));
    }

    /* renamed from: b */
    public final void m19861b(long j) {
        m19882a(new C3691j(this, j));
    }

    /* renamed from: b */
    public final void m19857b(String str) {
        m19882a(new C3664i(this, str));
    }

    /* renamed from: c */
    public final void m19850c(String str) {
        m19882a(new C3745l(this, str));
    }

    /* renamed from: c */
    public final String m19853c() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3788n(this, ixVar));
        return ixVar.m20014a(500L);
    }

    /* renamed from: d */
    public final String m19848d() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3772m(this, ixVar));
        return ixVar.m20014a(50L);
    }

    /* renamed from: e */
    public final long m19844e() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3790p(this, ixVar));
        Long l = (Long) BinderC3688ix.m20013a(ixVar.m20012b(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f22495a.mo21031a()).nextLong();
        int i = this.f22500g + 1;
        this.f22500g = i;
        return nextLong + i;
    }

    /* renamed from: f */
    public final String m19842f() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3789o(this, ixVar));
        return ixVar.m20014a(500L);
    }

    /* renamed from: g */
    public final String m19840g() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3792r(this, ixVar));
        return ixVar.m20014a(500L);
    }

    /* renamed from: a */
    public final Map<String, Object> m19864a(String str, String str2, boolean z) {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3791q(this, str, str2, z, ixVar));
        Bundle b = ixVar.m20012b(DefaultRenderersFactory.f15193a);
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
    public final void m19891a(int i, String str, Object obj, Object obj2, Object obj3) {
        m19882a(new C3794t(this, false, 5, str, obj, null, null));
    }

    /* renamed from: a */
    public final Bundle m19883a(Bundle bundle, boolean z) {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3793s(this, bundle, ixVar));
        if (z) {
            return ixVar.m20012b(DefaultRenderersFactory.f15193a);
        }
        return null;
    }

    /* renamed from: d */
    public final int m19845d(String str) {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3796v(this, str, ixVar));
        Integer num = (Integer) BinderC3688ix.m20013a(ixVar.m20012b(WorkRequest.f10064e), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @WorkerThread
    /* renamed from: h */
    public final String m19838h() {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3795u(this, ixVar));
        return ixVar.m20014a(120000L);
    }

    /* renamed from: i */
    public final String m19836i() {
        return this.f22502q;
    }

    /* renamed from: a */
    public final Object m19892a(int i) {
        BinderC3688ix ixVar = new BinderC3688ix();
        m19882a(new C3797w(this, ixVar, i));
        return BinderC3688ix.m20013a(ixVar.m20012b(15000L), Object.class);
    }

    /* renamed from: b */
    public final void m19854b(boolean z) {
        m19882a(new C3800z(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m19835i(Context context) {
        synchronized (C3781mi.class) {
            try {
            } catch (Exception e) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e);
                f22487h = false;
                f22488i = false;
            }
            if (f22487h != null && f22488i != null) {
                return;
            }
            if (m19887a(context, "app_measurement_internal_disable_startup_flags")) {
                f22487h = false;
                f22488i = false;
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
            f22487h = Boolean.valueOf(sharedPreferences.getBoolean(f22491l, false));
            f22488i = Boolean.valueOf(sharedPreferences.getBoolean(f22492m, false));
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.remove(f22491l);
            edit.remove(f22492m);
            edit.apply();
        }
    }

    /* renamed from: b */
    public static boolean m19860b(Context context) {
        m19835i(context);
        synchronized (C3781mi.class) {
            if (!f22489j) {
                try {
                    String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "measurement.dynamite.enabled", "");
                    if ("true".equals(str)) {
                        f22490k = true;
                    } else if ("false".equals(str)) {
                        f22490k = false;
                    } else {
                        f22490k = null;
                    }
                    f22489j = true;
                } catch (Exception e) {
                    Log.e("FA", "Unable to call SystemProperties.get()", e);
                    f22490k = null;
                    f22489j = true;
                }
            }
        }
        Boolean bool = f22490k;
        if (bool == null) {
            bool = f22487h;
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    private static boolean m19887a(Context context, @Size(min = 1) String str) {
        C3156aa.m21633a(str);
        try {
            ApplicationInfo a = C3138c.m21757a(context).m21762a(context.getPackageName(), 128);
            if (!(a == null || a.metaData == null)) {
                return a.metaData.getBoolean(str);
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
