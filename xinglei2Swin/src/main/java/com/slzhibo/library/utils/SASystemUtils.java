package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.analytics.util.DateFormatUtils;

public class SASystemUtils {
    public static java.util.Map<java.lang.String, java.lang.Object> getDeviceInfo(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.SASystemUtils.getDeviceInfo(android.content.Context):java.util.Map<java.lang.String, java.lang.Object>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "screenHeight";
        r1 = "screenWidth";
        r2 = new java.util.HashMap;
        r2.<init>();
        r3 = "android";
        r4 = "platformType";
        r2.put(r4, r3);
        r4 = "os";
        r2.put(r4, r3);
        r3 = android.os.Build.VERSION.RELEASE;
        r4 = "UNKNOWN";
        if (r3 != 0) goto L_0x001c;
        r3 = r4;
        r5 = "osVersion";
        r2.put(r5, r3);
        r3 = com.slzhibo.library.analytics.util.SensorsDataUtils.getManufacturer();
        r5 = "mf";
        r2.put(r5, r3);
        r3 = android.os.Build.MODEL;
        r3 = android.text.TextUtils.isEmpty(r3);
        r5 = "model";
        if (r3 == 0) goto L_0x0038;
        r2.put(r5, r4);
        goto L_0x0041;
        r3 = android.os.Build.MODEL;
        r3 = r3.trim();
        r2.put(r5, r3);
        r3 = "window";
        r3 = r9.getSystemService(r3);
        r3 = (android.view.WindowManager) r3;
        r3 = r3.getDefaultDisplay();
        r4 = r3.getRotation();
        r5 = new android.graphics.Point;
        r5.<init>();
        r6 = android.os.Build.VERSION.SDK_INT;
        r7 = 17;
        if (r6 < r7) goto L_0x0064;
        r3.getRealSize(r5);
        r3 = r5.x;
        r5 = r5.y;
        goto L_0x007d;
        r6 = android.os.Build.VERSION.SDK_INT;
        r7 = 13;
        if (r6 < r7) goto L_0x0072;
        r3.getSize(r5);
        r3 = r5.x;
        r5 = r5.y;
        goto L_0x007d;
        r5 = r3.getWidth();
        r3 = r3.getHeight();
        r8 = r5;
        r5 = r3;
        r3 = r8;
        r6 = com.slzhibo.library.analytics.util.SensorsDataUtils.getNaturalWidth(r4, r3, r5);
        r6 = java.lang.Integer.valueOf(r6);
        r2.put(r1, r6);
        r3 = com.slzhibo.library.analytics.util.SensorsDataUtils.getNaturalHeight(r4, r3, r5);
        r3 = java.lang.Integer.valueOf(r3);
        r2.put(r0, r3);
        goto L_0x00b5;
        r3 = r9.getResources();
        if (r3 == 0) goto L_0x00b5;
        r3 = r9.getResources();
        r3 = r3.getDisplayMetrics();
        r4 = r3.widthPixels;
        r4 = java.lang.Integer.valueOf(r4);
        r2.put(r1, r4);
        r1 = r3.heightPixels;
        r1 = java.lang.Integer.valueOf(r1);
        r2.put(r0, r1);
        r9 = com.slzhibo.library.analytics.util.SensorsDataUtils.getCarrier(r9);
        r0 = android.text.TextUtils.isEmpty(r9);
        if (r0 != 0) goto L_0x00c4;
        r0 = "carrier";
        r2.put(r0, r9);
        r9 = com.blankj.utilcode.util.DeviceUtils.getAndroidID();
        r0 = "did";
        r2.put(r0, r9);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.SASystemUtils.getDeviceInfo(android.content.Context):java.util.Map<java.lang.String, java.lang.Object>");
    }

    public static String getLibVersion() {
        return "4.1.0";
    }

    private SASystemUtils() {
    }

    public static java.lang.String getAppVersionName(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r2.getPackageManager();	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getPackageName();	 Catch:{ Exception -> 0x0010 }
        r1 = 0;	 Catch:{ Exception -> 0x0010 }
        r2 = r0.getPackageInfo(r2, r1);	 Catch:{ Exception -> 0x0010 }
        r2 = r2.versionName;	 Catch:{ Exception -> 0x0010 }
        return r2;
    L_0x0010:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.SASystemUtils.getAppVersionName(android.content.Context):java.lang.String");
    }

    public static int isFirstDay() {
        SPUtils instance = SPUtils.getInstance();
        String str = AopConstants.IS_FIRST_DAY;
        long j = instance.getLong(str);
        if (j < 0) {
            SPUtils.getInstance().put(str, System.currentTimeMillis());
            return 1;
        }
        String str2 = "yyyy-MM-dd";
        if (TextUtils.equals(DateFormatUtils.formatTime(j, str2), DateFormatUtils.formatTime(System.currentTimeMillis(), str2))) {
            return 0;
        }
        SPUtils.getInstance().put(str, System.currentTimeMillis());
        return 1;
    }

    public static java.lang.String duration(long r2, long r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = r4 - r2;
        r2 = 0;
        r0 = 0;
        r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r1 < 0) goto L_0x0030;
    L_0x0008:
        r2 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r1 <= 0) goto L_0x0010;
    L_0x000f:
        goto L_0x0030;
    L_0x0010:
        r2 = (float) r4;
        r3 = 1148846080; // 0x447a0000 float:1000.0 double:5.676053805E-315;
        r2 = r2 / r3;
        r3 = 0;
        r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1));
        if (r3 >= 0) goto L_0x001e;
    L_0x0019:
        r2 = java.lang.String.valueOf(r0);	 Catch:{ Exception -> 0x0035 }
        goto L_0x002f;	 Catch:{ Exception -> 0x0035 }
    L_0x001e:
        r3 = java.util.Locale.CHINA;	 Catch:{ Exception -> 0x0035 }
        r4 = "%.3f";	 Catch:{ Exception -> 0x0035 }
        r5 = 1;	 Catch:{ Exception -> 0x0035 }
        r5 = new java.lang.Object[r5];	 Catch:{ Exception -> 0x0035 }
        r2 = java.lang.Float.valueOf(r2);	 Catch:{ Exception -> 0x0035 }
        r5[r0] = r2;	 Catch:{ Exception -> 0x0035 }
        r2 = java.lang.String.format(r3, r4, r5);	 Catch:{ Exception -> 0x0035 }
    L_0x002f:
        return r2;	 Catch:{ Exception -> 0x0035 }
    L_0x0030:
        r2 = java.lang.String.valueOf(r0);	 Catch:{ Exception -> 0x0035 }
        return r2;
    L_0x0035:
        r2 = java.lang.String.valueOf(r0);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.SASystemUtils.duration(long, long):java.lang.String");
    }
}
