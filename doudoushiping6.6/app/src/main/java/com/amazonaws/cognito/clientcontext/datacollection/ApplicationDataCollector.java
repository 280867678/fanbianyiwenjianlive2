package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ApplicationDataCollector extends DataCollector {

    /* renamed from: a */
    private static final String f6174a = "ApplicationDataCollector";

    /* renamed from: b */
    private static final int f6175b = 0;

    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    /* renamed from: a */
    public Map<String, String> mo66042a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(DataRecordKey.f6179a, m66056b(context));
        hashMap.put(DataRecordKey.f6180b, m66054d(context));
        hashMap.put(DataRecordKey.f6181c, m66055c(context));
        return hashMap;
    }

    /* renamed from: b */
    private String m66056b(Context context) {
        return (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
    }

    /* renamed from: c */
    private String m66055c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i(f6174a, "Unable to get app version. Provided package name could not be found.");
            return "";
        }
    }

    /* renamed from: d */
    private String m66054d(Context context) {
        return String.valueOf(context.getApplicationInfo().targetSdkVersion);
    }
}
