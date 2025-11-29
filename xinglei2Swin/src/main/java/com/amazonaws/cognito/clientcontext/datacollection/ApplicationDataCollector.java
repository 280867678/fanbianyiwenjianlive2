package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

public class ApplicationDataCollector extends DataCollector {
    private static final int ALL_FLAGS_OFF = 0;
    private static final String TAG = "ApplicationDataCollector";

    public Map<String, String> collect(Context context) {
        Map<String, String> hashMap = new HashMap();
        hashMap.put(DataRecordKey.APP_NAME, getAppName(context));
        hashMap.put(DataRecordKey.APP_TARGET_SDK, getAppTargetSdk(context));
        hashMap.put(DataRecordKey.APP_VERSION, getAppVersion(context));
        return hashMap;
    }

    private String getAppName(Context context) {
        return (String) context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
    }

    private java.lang.String getAppVersion(android.content.Context r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r3.getPackageManager();
        r3 = r3.getPackageName();	 Catch:{ NameNotFoundException -> 0x0010 }
        r1 = 0;	 Catch:{ NameNotFoundException -> 0x0010 }
        r3 = r0.getPackageInfo(r3, r1);	 Catch:{ NameNotFoundException -> 0x0010 }
        r3 = r3.versionName;	 Catch:{ NameNotFoundException -> 0x0010 }
        goto L_0x0019;
    L_0x0010:
        r3 = TAG;
        r0 = "Unable to get app version. Provided package name could not be found.";
        android.util.Log.i(r3, r0);
        r3 = "";
    L_0x0019:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.cognito.clientcontext.datacollection.ApplicationDataCollector.getAppVersion(android.content.Context):java.lang.String");
    }

    private String getAppTargetSdk(Context context) {
        return String.valueOf(context.getApplicationInfo().targetSdkVersion);
    }
}
