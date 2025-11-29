package com.crashlytics.android;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.crashlytics.android.ndk.CrashlyticsNdk;
import io.fabric.sdk.android.c;
import io.fabric.sdk.android.h;
import io.fabric.sdk.android.services.common.p;

/* loaded from: classes.dex */
public class CrashlyticsInitProvider extends ContentProvider {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(Context context);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private h[] a(Context context) {
        boolean z;
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e) {
            c.f().c("Fabric", "Unable to get PackageManager while determining if Crashlytics NDK should be initialized", e);
        }
        if (bundle != null) {
            if (bundle.getBoolean("firebase_crashlytics_ndk_enabled", false)) {
                z = true;
                com.crashlytics.android.a aVar = new com.crashlytics.android.a();
                if (z) {
                    try {
                        c.f().e("Fabric", "Crashlytics is initializing NDK crash reporter.");
                        return new h[]{aVar, new CrashlyticsNdk()};
                    } catch (Throwable th) {
                        c.f().b("Fabric", "Crashlytics failed to initialize NDK crash reporting. Attempting to intialize SDK...", th);
                    }
                }
                return new h[]{aVar};
            }
        }
        z = false;
        com.crashlytics.android.a aVar2 = new com.crashlytics.android.a();
        if (z) {
        }
        return new h[]{aVar2};
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (a(context, new p(), new b())) {
            try {
                c.a(context, a(context.getApplicationContext()));
                c.f().e("CrashlyticsInitProvider", "CrashlyticsInitProvider initialization successful");
                return true;
            } catch (IllegalStateException unused) {
                c.f().e("CrashlyticsInitProvider", "CrashlyticsInitProvider initialization unsuccessful");
                return false;
            }
        } else {
            c.f().e("CrashlyticsInitProvider", "CrashlyticsInitProvider skipping initialization");
            return true;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    boolean a(Context context, p pVar, a aVar) {
        if (pVar.e(context)) {
            return aVar.a(context);
        }
        return pVar.d(context);
    }
}
