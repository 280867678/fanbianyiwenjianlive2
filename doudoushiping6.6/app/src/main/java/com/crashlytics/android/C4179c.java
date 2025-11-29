package com.crashlytics.android;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.crashlytics.android.CrashlyticsInitProvider;

/* renamed from: com.crashlytics.android.c */
/* loaded from: classes2.dex */
class C4179c implements CrashlyticsInitProvider.AbstractC4116a {
    @Override // com.crashlytics.android.CrashlyticsInitProvider.AbstractC4116a
    /* renamed from: a */
    public boolean mo56691a(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                return bundle.getBoolean("firebase_crashlytics_collection_enabled", true);
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
