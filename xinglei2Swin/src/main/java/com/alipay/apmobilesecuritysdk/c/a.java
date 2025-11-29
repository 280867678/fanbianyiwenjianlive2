package com.alipay.apmobilesecuritysdk.c;

import android.content.Context;
import com.alipay.security.mobile.module.d.d;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public final class a {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            com.alipay.security.mobile.module.d.a b = b(context, str, str2, str3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context.getFilesDir().getAbsolutePath());
            stringBuilder.append("/log/ap");
            String stringBuilder2 = stringBuilder.toString();
            str2 = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_9).format(Calendar.getInstance().getTime());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str2);
            stringBuilder3.append(".log");
            d.a(stringBuilder2, stringBuilder3.toString(), b.toString());
        }
    }

    public static synchronized void a(String str) {
        synchronized (a.class) {
            d.a(str);
        }
    }

    public static synchronized void a(Throwable th) {
        synchronized (a.class) {
            d.a(th);
        }
    }

    private static com.alipay.security.mobile.module.d.a b(android.content.Context r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
        r8 = r8.getPackageName();	 Catch:{ all -> 0x0006 }
    L_0x0004:
        r2 = r8;
        goto L_0x0009;
    L_0x0006:
        r8 = "";
        goto L_0x0004;
    L_0x0009:
        r8 = new com.alipay.security.mobile.module.d.a;
        r1 = android.os.Build.MODEL;
        r3 = "APPSecuritySDK-ALIPAYSDK";
        r4 = "3.4.0.201910161639";
        r0 = r8;
        r5 = r9;
        r6 = r10;
        r7 = r11;
        r0.<init>(r1, r2, r3, r4, r5, r6, r7);
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.c.a.b(android.content.Context, java.lang.String, java.lang.String, java.lang.String):com.alipay.security.mobile.module.d.a");
    }
}
