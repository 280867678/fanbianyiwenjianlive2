package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.Logger;

/* loaded from: classes2.dex */
public class DataCollectionArbiter {

    /* renamed from: a */
    public final SharedPreferences f27005a;

    /* renamed from: b */
    public final FirebaseApp f27006b;

    /* renamed from: e */
    public boolean f27009e;
    @Nullable

    /* renamed from: g */
    public Boolean f27011g;

    /* renamed from: c */
    public final Object f27007c = new Object();

    /* renamed from: d */
    public TaskCompletionSource<Void> f27008d = new TaskCompletionSource<>();

    /* renamed from: f */
    public boolean f27010f = false;

    /* renamed from: h */
    public TaskCompletionSource<Void> f27012h = new TaskCompletionSource<>();

    public DataCollectionArbiter(FirebaseApp firebaseApp) {
        this.f27009e = false;
        Context c = firebaseApp.m16685c();
        this.f27006b = firebaseApp;
        this.f27005a = CommonUtils.m16458h(c);
        Boolean a = m16296a();
        this.f27011g = a == null ? m16295a(c) : a;
        synchronized (this.f27007c) {
            if (m16293b()) {
                this.f27008d.m21884b((TaskCompletionSource<Void>) null);
                this.f27009e = true;
            }
        }
    }

    /* renamed from: a */
    public void m16294a(boolean z) {
        if (z) {
            this.f27012h.m21884b((TaskCompletionSource<Void>) null);
            return;
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    /* renamed from: b */
    public synchronized boolean m16293b() {
        boolean z;
        if (this.f27011g != null) {
            z = this.f27011g.booleanValue();
        } else {
            z = this.f27006b.m16679i();
        }
        m16291b(z);
        return z;
    }

    /* renamed from: c */
    public Task<Void> m16290c() {
        Task<Void> a;
        synchronized (this.f27007c) {
            a = this.f27008d.m21889a();
        }
        return a;
    }

    /* renamed from: d */
    public Task<Void> m16289d() {
        return Utils.m16230a(this.f27012h.m21889a(), m16290c());
    }

    @Nullable
    /* renamed from: a */
    public final Boolean m16296a() {
        if (!this.f27005a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f27010f = false;
        return Boolean.valueOf(this.f27005a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    @Nullable
    /* renamed from: a */
    public final Boolean m16295a(Context context) {
        Boolean b = m16292b(context);
        if (b == null) {
            this.f27010f = false;
            return null;
        }
        this.f27010f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(b));
    }

    /* renamed from: b */
    public final void m16291b(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.f27011g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f27010f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        Logger.m16548a().m16546a(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    @Nullable
    /* renamed from: b */
    public static Boolean m16292b(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m16548a().m16545a("Unable to get PackageManager. Falling through", e);
            return null;
        }
    }
}
