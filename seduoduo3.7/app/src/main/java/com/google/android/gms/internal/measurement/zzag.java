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
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzhc;
import com.google.android.gms.measurement.internal.zzhd;
import com.google.android.gms.measurement.internal.zzik;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public class zzag {

    /* renamed from: a */
    public static volatile zzag f20177a = null;

    /* renamed from: b */
    public static Boolean f20178b = null;
    @VisibleForTesting

    /* renamed from: c */
    public static String f20179c = "allow_remote_dynamite";

    /* renamed from: d */
    public final String f20180d;

    /* renamed from: e */
    public final Clock f20181e;

    /* renamed from: f */
    public final ExecutorService f20182f;

    /* renamed from: g */
    public final AppMeasurementSdk f20183g;

    /* renamed from: h */
    public List<Pair<zzhc, zzd>> f20184h;

    /* renamed from: i */
    public int f20185i;

    /* renamed from: j */
    public boolean f20186j;

    /* renamed from: k */
    public String f20187k;

    /* renamed from: l */
    public zzv f20188l;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    /* loaded from: classes.dex */
    static class zza extends zzaa {

        /* renamed from: a */
        public final zzhd f20189a;

        public zza(zzhd zzhdVar) {
            this.f20189a = zzhdVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzab
        /* renamed from: a */
        public final void mo24579a(String str, String str2, Bundle bundle, long j) {
            this.f20189a.mo22326a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzab
        /* renamed from: b */
        public final int mo24578b() {
            return System.identityHashCode(this.f20189a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    /* loaded from: classes.dex */
    public abstract class zzb implements Runnable {

        /* renamed from: a */
        public final long f20190a;

        /* renamed from: b */
        public final long f20191b;

        /* renamed from: c */
        public final boolean f20192c;

        public zzb(zzag zzagVar) {
            this(true);
        }

        /* renamed from: a */
        public abstract void mo24570a() throws RemoteException;

        /* renamed from: b */
        public void mo24571b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zzag.this.f20186j) {
                mo24571b();
                return;
            }
            try {
                mo24570a();
            } catch (Exception e) {
                zzag.this.m24609a(e, false, this.f20192c);
                mo24571b();
            }
        }

        public zzb(boolean z) {
            this.f20190a = zzag.this.f20181e.mo24756b();
            this.f20191b = zzag.this.f20181e.mo24757a();
            this.f20192c = z;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    /* loaded from: classes.dex */
    class zzc implements Application.ActivityLifecycleCallbacks {
        public zzc() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            zzag.this.m24617a(new zzbp(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            zzag.this.m24617a(new zzbu(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            zzag.this.m24617a(new zzbq(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            zzag.this.m24617a(new zzbr(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            zzt zztVar = new zzt();
            zzag.this.m24617a(new zzbs(this, activity, zztVar));
            Bundle b = zztVar.m22865b(50L);
            if (b != null) {
                bundle.putAll(b);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            zzag.this.m24617a(new zzbo(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            zzag.this.m24617a(new zzbt(this, activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
    /* loaded from: classes.dex */
    public static class zzd extends zzaa {

        /* renamed from: a */
        public final zzhc f20195a;

        public zzd(zzhc zzhcVar) {
            this.f20195a = zzhcVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzab
        /* renamed from: a */
        public final void mo24579a(String str, String str2, Bundle bundle, long j) {
            this.f20195a.mo16645a(str, str2, bundle, j);
        }

        @Override // com.google.android.gms.internal.measurement.zzab
        /* renamed from: b */
        public final int mo24578b() {
            return System.identityHashCode(this.f20195a);
        }
    }

    public zzag(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !m24597b(str2, str3)) {
            this.f20180d = "FA";
        } else {
            this.f20180d = str;
        }
        this.f20181e = DefaultClock.m24754d();
        this.f20182f = zzi.m23531a().mo23290a(new zzas(this), zzr.f21040a);
        this.f20183g = new AppMeasurementSdk(this);
        boolean z = false;
        if (!(!m24587e(context) || m24580i())) {
            this.f20187k = null;
            this.f20186j = true;
            Log.w(this.f20180d, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
            return;
        }
        if (!m24597b(str2, str3)) {
            this.f20187k = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null ? true : z)) {
                    Log.w(this.f20180d, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f20180d, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        } else {
            this.f20187k = str2;
        }
        m24617a(new zzaj(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f20180d, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new zzc());
        }
    }

    /* renamed from: a */
    public static zzag m24622a(@NonNull Context context) {
        return m24620a(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    /* renamed from: b */
    public static boolean m24597b(String str, String str2) {
        return (str2 == null || str == null || m24580i()) ? false : true;
    }

    /* renamed from: e */
    public static boolean m24587e(Context context) {
        return zzik.m22265a(context, "google_app_id") != null;
    }

    /* renamed from: f */
    public static int m24585f(Context context) {
        return DynamiteModule.m24659b(context, ModuleDescriptor.MODULE_ID);
    }

    /* renamed from: g */
    public static int m24583g(Context context) {
        return DynamiteModule.m24665a(context, ModuleDescriptor.MODULE_ID);
    }

    /* renamed from: h */
    public static void m24581h(Context context) {
        synchronized (zzag.class) {
            try {
            } catch (Exception e) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e);
                f20178b = false;
            }
            if (f20178b == null) {
                if (m24621a(context, "app_measurement_internal_disable_startup_flags")) {
                    f20178b = false;
                    return;
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                f20178b = Boolean.valueOf(sharedPreferences.getBoolean(f20179c, false));
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.remove(f20179c);
                edit.apply();
            }
        }
    }

    /* renamed from: i */
    public static boolean m24580i() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public final String m24595c() {
        zzt zztVar = new zzt();
        m24617a(new zzaw(this, zztVar));
        return zztVar.m22867a(50L);
    }

    /* renamed from: d */
    public final long m24591d() {
        zzt zztVar = new zzt();
        m24617a(new zzaz(this, zztVar));
        Long l = (Long) zzt.m22866a(zztVar.m22865b(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f20181e.mo24756b()).nextLong();
        int i = this.f20185i + 1;
        this.f20185i = i;
        return nextLong + i;
    }

    /* renamed from: a */
    public static zzag m24620a(Context context, String str, String str2, String str3, Bundle bundle) {
        Preconditions.m24858a(context);
        if (f20177a == null) {
            synchronized (zzag.class) {
                if (f20177a == null) {
                    f20177a = new zzag(context, str, str2, str3, bundle);
                }
            }
        }
        return f20177a;
    }

    /* renamed from: b */
    public final void m24596b(String str, String str2, Bundle bundle) {
        m24617a(new zzal(this, str, str2, bundle));
    }

    /* renamed from: e */
    public final String m24588e() {
        zzt zztVar = new zzt();
        m24617a(new zzay(this, zztVar));
        return zztVar.m22867a(500L);
    }

    /* renamed from: f */
    public final String m24586f() {
        zzt zztVar = new zzt();
        m24617a(new zzbb(this, zztVar));
        return zztVar.m22867a(500L);
    }

    @WorkerThread
    /* renamed from: g */
    public final String m24584g() {
        zzt zztVar = new zzt();
        m24617a(new zzbh(this, zztVar));
        return zztVar.m22867a(120000L);
    }

    /* renamed from: b */
    public final void m24598b(String str) {
        m24617a(new zzau(this, str));
    }

    /* renamed from: b */
    public final String m24601b() {
        zzt zztVar = new zzt();
        m24617a(new zzax(this, zztVar));
        return zztVar.m22867a(500L);
    }

    /* renamed from: c */
    public final int m24592c(String str) {
        zzt zztVar = new zzt();
        m24617a(new zzbe(this, str, zztVar));
        Integer num = (Integer) zzt.m22866a(zztVar.m22865b(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public final AppMeasurementSdk m24625a() {
        return this.f20183g;
    }

    /* renamed from: a */
    public final void m24617a(zzb zzbVar) {
        this.f20182f.execute(zzbVar);
    }

    /* renamed from: a */
    public final zzv m24619a(Context context, boolean z) {
        DynamiteModule.VersionPolicy versionPolicy;
        try {
            if (z) {
                versionPolicy = DynamiteModule.f20152l;
            } else {
                versionPolicy = DynamiteModule.f20149i;
            }
            return zzu.asInterface(DynamiteModule.m24666a(context, versionPolicy, ModuleDescriptor.MODULE_ID).m24661a("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e) {
            m24609a((Exception) e, true, false);
            return null;
        }
    }

    /* renamed from: a */
    public final void m24609a(Exception exc, boolean z, boolean z2) {
        this.f20186j |= z;
        if (z) {
            Log.w(this.f20180d, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            m24624a(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
        Log.w(this.f20180d, "Error with data collection. Data lost.", exc);
    }

    /* renamed from: a */
    public final void m24610a(zzhc zzhcVar) {
        Preconditions.m24858a(zzhcVar);
        m24617a(new zzbl(this, zzhcVar));
    }

    /* renamed from: a */
    public final void m24607a(@NonNull String str, Bundle bundle) {
        m24604a(null, str, bundle, false, true, null);
    }

    /* renamed from: a */
    public final void m24605a(String str, String str2, Bundle bundle) {
        m24604a(str, str2, bundle, true, true, null);
    }

    /* renamed from: a */
    public final void m24604a(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m24617a(new zzbn(this, l, str, str2, bundle, z, z2));
    }

    /* renamed from: a */
    public final void m24618a(Bundle bundle) {
        m24617a(new zzai(this, bundle));
    }

    /* renamed from: a */
    public final List<Bundle> m24606a(String str, String str2) {
        zzt zztVar = new zzt();
        m24617a(new zzak(this, str, str2, zztVar));
        List<Bundle> list = (List) zzt.m22866a(zztVar.m22865b(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    /* renamed from: a */
    public final void m24623a(Activity activity, String str, String str2) {
        m24617a(new zzam(this, activity, str, str2));
    }

    /* renamed from: a */
    public final void m24608a(String str) {
        m24617a(new zzav(this, str));
    }

    /* renamed from: a */
    public final Map<String, Object> m24603a(String str, String str2, boolean z) {
        zzt zztVar = new zzt();
        m24617a(new zzba(this, str, str2, z, zztVar));
        Bundle b = zztVar.m22865b(5000L);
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
    public final void m24624a(int i, String str, Object obj, Object obj2, Object obj3) {
        m24617a(new zzbd(this, false, 5, str, obj, null, null));
    }

    /* renamed from: a */
    public final void m24602a(boolean z) {
        m24617a(new zzbj(this, z));
    }

    /* renamed from: a */
    public static boolean m24621a(Context context, @Size(min = 1) String str) {
        Preconditions.m24851b(str);
        try {
            ApplicationInfo a = Wrappers.m24714a(context).m24717a(context.getPackageName(), 128);
            if (!(a == null || a.metaData == null)) {
                return a.metaData.getBoolean(str);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
