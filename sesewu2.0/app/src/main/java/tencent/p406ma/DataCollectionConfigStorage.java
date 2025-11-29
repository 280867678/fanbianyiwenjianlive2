package tencent.p406ma;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p157ea.Publisher;
import tencent.p179f0.ContextCompat;

/* renamed from: tencent.ma.a */
/* loaded from: classes.dex */
public class DataCollectionConfigStorage {

    /* renamed from: a */
    public final Context f13720a;

    /* renamed from: b */
    public final SharedPreferences f13721b;

    /* renamed from: c */
    public final Publisher f13722c;

    /* renamed from: d */
    public boolean f13723d;

    public DataCollectionConfigStorage(Context context, String str, Publisher cVar) {
        boolean z;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Object obj = ContextCompat.f8603a;
        Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        this.f13720a = createDeviceProtectedStorageContext;
        SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f13721b = sharedPreferences;
        this.f13722c = cVar;
        boolean z2 = true;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            try {
                PackageManager packageManager = createDeviceProtectedStorageContext.getPackageManager();
                if (!(packageManager == null || (applicationInfo = packageManager.getApplicationInfo(createDeviceProtectedStorageContext.getPackageName(), RecyclerView.AbstractC0155d0.FLAG_IGNORE)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled"))) {
                    z2 = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            z = z2;
        }
        this.f13723d = z;
    }
}
