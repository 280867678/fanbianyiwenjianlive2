package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.google.firebase.events.Publisher;

/* loaded from: classes2.dex */
public class DataCollectionConfigStorage {

    /* renamed from: a */
    public final Context f27609a;

    /* renamed from: b */
    public final SharedPreferences f27610b;

    /* renamed from: c */
    public final Publisher f27611c;

    /* renamed from: d */
    public boolean f27612d = m15474b();

    public DataCollectionConfigStorage(Context context, String str, Publisher publisher) {
        this.f27609a = m15475a(context);
        Context context2 = this.f27609a;
        this.f27610b = context2.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f27611c = publisher;
    }

    /* renamed from: a */
    public static Context m15475a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : ContextCompat.m40150a(context);
    }

    /* renamed from: b */
    public final boolean m15474b() {
        if (this.f27610b.contains("firebase_data_collection_default_enabled")) {
            return this.f27610b.getBoolean("firebase_data_collection_default_enabled", true);
        }
        return m15473c();
    }

    /* renamed from: c */
    public final boolean m15473c() {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = this.f27609a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f27609a.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* renamed from: a */
    public synchronized boolean m15476a() {
        return this.f27612d;
    }
}
