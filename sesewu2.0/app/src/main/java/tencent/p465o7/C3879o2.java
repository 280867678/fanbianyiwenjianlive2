package tencent.p465o7;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tencent.p279i7.AbstractC2383b;
import tencent.p279i7.C2384c;
import tencent.p527q7.C4479a;
import tencent.p558r7.C4976r7;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.o2 */
/* loaded from: classes.dex */
public final class C3879o2 {

    /* renamed from: i */
    public static volatile C3879o2 f15969i;

    /* renamed from: a */
    public final String f15970a;

    /* renamed from: b */
    public final AbstractC2383b f15971b;

    /* renamed from: c */
    public final ExecutorService f15972c;

    /* renamed from: d */
    public final C4479a f15973d;

    /* renamed from: e */
    public final List f15974e;

    /* renamed from: f */
    public int f15975f;

    /* renamed from: g */
    public boolean f15976g;

    /* renamed from: h */
    public volatile AbstractC4040z0 f15977h;

    public C3879o2(Context context, String str, String str2, String str3, Bundle bundle) {
        boolean z;
        if (str == null || !m5819c(str2, str3)) {
            this.f15970a = "FA";
        } else {
            this.f15970a = str;
        }
        this.f15971b = C2384c.f10799a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4041z1());
        boolean z2 = true;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f15972c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f15973d = new C4479a(this);
        this.f15974e = new ArrayList();
        try {
            if (C4976r7.m3945b(context, "google_app_id", C5817h0.m2409z0(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                    z = true;
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (!z) {
                    this.f15976g = true;
                    Log.w(this.f15970a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        if (!m5819c(str2, str3)) {
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 != null ? false : z2)) {
                    Log.w(this.f15970a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f15970a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        this.f15972c.execute(new C3878o1(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f15970a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C3864n2(this));
        }
    }

    /* renamed from: c */
    public static final boolean m5819c(String str, String str2) {
        boolean z;
        if (!(str2 == null || str == null)) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                z = true;
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static C3879o2 m5818d(Context context, String str, String str2, String str3, Bundle bundle) {
        Objects.requireNonNull(context, "null reference");
        if (f15969i == null) {
            synchronized (C3879o2.class) {
                if (f15969i == null) {
                    f15969i = new C3879o2(context, null, null, null, bundle);
                }
            }
        }
        return f15969i;
    }

    /* renamed from: a */
    public final void m5821a(Exception exc, boolean z, boolean z2) {
        this.f15976g |= z;
        if (z) {
            Log.w(this.f15970a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            this.f15972c.execute(new C4027y1(this, "Error with data collection. Data lost.", exc));
        }
        Log.w(this.f15970a, "Error with data collection. Data lost.", exc);
    }

    /* renamed from: b */
    public final void m5820b(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        this.f15972c.execute(new C3699c2(this, null, str, str2, bundle, z, z2));
    }
}
