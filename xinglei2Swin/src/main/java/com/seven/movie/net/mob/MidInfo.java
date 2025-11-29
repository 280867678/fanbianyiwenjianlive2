package com.seven.movie.net.mob;

import android.text.TextUtils;
import java.util.regex.Pattern;

public class MidInfo {
    private static Pattern pattern = Pattern.compile("[0-9]*");

    public static java.lang.String getMeid(android.content.Context r5) {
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
        r0 = "phone";
        r5 = r5.getSystemService(r0);
        r5 = (android.telephony.TelephonyManager) r5;
        r0 = 0;
        if (r5 == 0) goto L_0x004e;
    L_0x000b:
        r1 = r5.getDeviceId();	 Catch:{ Exception -> 0x004e }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ Exception -> 0x004e }
        if (r2 != 0) goto L_0x001c;	 Catch:{ Exception -> 0x004e }
    L_0x0015:
        r2 = isNumeric(r1);	 Catch:{ Exception -> 0x004e }
        if (r2 != 0) goto L_0x001c;
    L_0x001b:
        r0 = r1;
    L_0x001c:
        r1 = 0;
        r2 = r5.getClass();	 Catch:{ Exception -> 0x0043 }
        r3 = "getMeid";	 Catch:{ Exception -> 0x0043 }
        r4 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x0043 }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ Exception -> 0x0043 }
        r3 = 1;	 Catch:{ Exception -> 0x0043 }
        r2.setAccessible(r3);	 Catch:{ Exception -> 0x0043 }
        r3 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x0043 }
        r2 = r2.invoke(r5, r3);	 Catch:{ Exception -> 0x0043 }
        r2 = (java.lang.String) r2;	 Catch:{ Exception -> 0x0043 }
        r3 = android.text.TextUtils.isEmpty(r2);	 Catch:{ Exception -> 0x0043 }
        if (r3 != 0) goto L_0x004e;	 Catch:{ Exception -> 0x0043 }
    L_0x003b:
        r5 = isNumeric(r2);	 Catch:{ Exception -> 0x0043 }
        if (r5 != 0) goto L_0x004e;
    L_0x0041:
        r0 = r2;
        goto L_0x004e;
    L_0x0043:
        r5 = chooseImeiOrMeid(r5, r1);	 Catch:{ Exception -> 0x004e }
        r1 = android.text.TextUtils.isEmpty(r5);	 Catch:{ Exception -> 0x004e }
        if (r1 != 0) goto L_0x004e;
    L_0x004d:
        r0 = r5;
    L_0x004e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MidInfo.getMeid(android.content.Context):java.lang.String");
    }

    private static java.lang.String chooseImeiOrMeid(android.telephony.TelephonyManager r5, boolean r6) {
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
        r0 = "getDeviceIdGemini";
        r1 = "getDeviceId";
        r2 = 0;
        r3 = 0;
        r2 = getSIMOperator(r5, r1, r2);	 Catch:{ Exception -> 0x000b }
        goto L_0x0011;
    L_0x000b:
        r2 = getSIMOperator(r5, r0, r2);	 Catch:{ Exception -> 0x0010 }
        goto L_0x0011;
    L_0x0010:
        r2 = r3;
    L_0x0011:
        r4 = 1;
        r3 = getSIMOperator(r5, r1, r4);	 Catch:{ Exception -> 0x0017 }
        goto L_0x001b;
    L_0x0017:
        r3 = getSIMOperator(r5, r0, r4);	 Catch:{ Exception -> 0x001b }
    L_0x001b:
        r5 = verifyImeiOrMeid(r2, r3, r6);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MidInfo.chooseImeiOrMeid(android.telephony.TelephonyManager, boolean):java.lang.String");
    }

    private static String verifyImeiOrMeid(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        boolean isNumeric = isNumeric(str);
        boolean isNumeric2 = isNumeric(str2);
        if (z) {
            if (!isNumeric) {
                str = isNumeric2 ? str2 : null;
            }
            return str;
        }
        if (isNumeric) {
            str = isNumeric2 ? null : str2;
        }
        return str;
    }

    public static boolean isNumeric(String str) {
        return pattern.matcher(str).matches();
    }

    private static java.lang.String getSIMOperator(android.telephony.TelephonyManager r5, java.lang.String r6, int r7) throws java.lang.Exception {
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
        r0 = r5.getClass();	 Catch:{ Exception -> 0x002d }
        r0 = r0.getName();	 Catch:{ Exception -> 0x002d }
        r0 = java.lang.Class.forName(r0);	 Catch:{ Exception -> 0x002d }
        r1 = 1;	 Catch:{ Exception -> 0x002d }
        r2 = new java.lang.Class[r1];	 Catch:{ Exception -> 0x002d }
        r3 = java.lang.Integer.TYPE;	 Catch:{ Exception -> 0x002d }
        r4 = 0;	 Catch:{ Exception -> 0x002d }
        r2[r4] = r3;	 Catch:{ Exception -> 0x002d }
        r0 = r0.getMethod(r6, r2);	 Catch:{ Exception -> 0x002d }
        r1 = new java.lang.Object[r1];	 Catch:{ Exception -> 0x002d }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x002d }
        r1[r4] = r7;	 Catch:{ Exception -> 0x002d }
        r5 = r0.invoke(r5, r1);	 Catch:{ Exception -> 0x002d }
        if (r5 == 0) goto L_0x002b;	 Catch:{ Exception -> 0x002d }
    L_0x0026:
        r5 = r5.toString();	 Catch:{ Exception -> 0x002d }
        goto L_0x002c;
    L_0x002b:
        r5 = 0;
    L_0x002c:
        return r5;
    L_0x002d:
        r5 = new java.lang.Exception;
        r5.<init>(r6);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.mob.MidInfo.getSIMOperator(android.telephony.TelephonyManager, java.lang.String, int):java.lang.String");
    }
}
