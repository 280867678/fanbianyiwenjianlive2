package com.youdao.sdk.app;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.regex.Pattern;

public class Utils {
    private static final int BUFFER_SIZE = 4096;

    static boolean hasChineseCharacter(String str) {
        return Pattern.compile("[\\u4e00-\\u9fa5]").matcher(str).find();
    }

    static int checkYoudaoDictInstalled(android.content.Context r3) {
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
        r3 = r3.getPackageManager();
        r0 = -1;
        r1 = "com.youdao.dict";	 Catch:{ NameNotFoundException -> 0x0011 }
        r2 = 0;	 Catch:{ NameNotFoundException -> 0x0011 }
        r3 = r3.getPackageInfo(r1, r2);	 Catch:{ NameNotFoundException -> 0x0011 }
        if (r3 == 0) goto L_0x0011;	 Catch:{ NameNotFoundException -> 0x0011 }
    L_0x000e:
        r3 = r3.versionCode;	 Catch:{ NameNotFoundException -> 0x0011 }
        return r3;
    L_0x0011:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.Utils.checkYoudaoDictInstalled(android.content.Context):int");
    }

    public static boolean isFirstTime(String str, Context context) {
        boolean z = PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, true);
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, false).commit();
        return z;
    }

    public static boolean isChinese(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage().endsWith("zh") == null ? null : true;
    }
}
