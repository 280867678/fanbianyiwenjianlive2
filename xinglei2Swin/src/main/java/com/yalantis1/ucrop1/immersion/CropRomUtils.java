package com.yalantis1.ucrop1.immersion;

import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.regex.Pattern;

public class CropRomUtils {
    private static Integer romType;

    public class AvailableRomType {
        public static final int ANDROID_NATIVE = 3;
        public static final int FLYME = 2;
        public static final int MIUI = 1;
        public static final int NA = 4;
    }

    public static java.lang.String getSystemProperty(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.yalantis1.ucrop1.immersion.CropRomUtils.getSystemProperty(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = 0;
        r1 = java.lang.Runtime.getRuntime();
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "getprop ";
        r2.append(r3);
        r2.append(r4);
        r4 = r2.toString();
        r4 = r1.exec(r4);
        r1 = new java.io.BufferedReader;
        r2 = new java.io.InputStreamReader;
        r4 = r4.getInputStream();
        r2.<init>(r4);
        r4 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r1.<init>(r2, r4);
        r4 = r1.readLine();
        r1.close();
        r1.close();
        return r4;
        r4 = move-exception;
        r0 = r1;
        goto L_0x003b;
        goto L_0x0042;
    L_0x003a:
        r4 = move-exception;
        if (r0 == 0) goto L_0x0040;
        r0.close();
        throw r4;
    L_0x0041:
        r1 = r0;
        if (r1 == 0) goto L_0x0047;
        r1.close();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropRomUtils.getSystemProperty(java.lang.String):java.lang.String");
    }

    public static int getLightStatausBarAvailableRomType() {
        Integer num = romType;
        if (num != null) {
            return num.intValue();
        }
        if (isMIUIV6OrAbove()) {
            romType = Integer.valueOf(1);
            return romType.intValue();
        } else if (isFlymeV4OrAbove()) {
            romType = Integer.valueOf(2);
            return romType.intValue();
        } else if (isAndroid5OrAbove()) {
            romType = Integer.valueOf(3);
            return romType.intValue();
        } else {
            romType = Integer.valueOf(4);
            return romType.intValue();
        }
    }

    private static boolean isFlymeV4OrAbove() {
        return getFlymeVersion() >= 4;
    }

    public static int getFlymeVersion() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str)) {
            Object obj = "Flyme";
            if (str.contains(obj)) {
                String str2 = "";
                str = str.replaceAll(obj, str2).replaceAll("OS", str2).replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, str2).substring(0, 1);
                if (str != null) {
                    return stringToInt(str);
                }
            }
        }
        return 0;
    }

    private static boolean isMIUIV6OrAbove() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "ro.miui.ui.version.code";
        r0 = getSystemProperty(r0);
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 != 0) goto L_0x0015;
    L_0x000c:
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0015 }
        r1 = 4;
        if (r0 < r1) goto L_0x0015;
    L_0x0013:
        r0 = 1;
        return r0;
    L_0x0015:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropRomUtils.isMIUIV6OrAbove():boolean");
    }

    public static int getMIUIVersionCode() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "ro.miui.ui.version.code";
        r0 = getSystemProperty(r0);
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 != 0) goto L_0x0011;
    L_0x000c:
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0011 }
        return r0;
    L_0x0011:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis1.ucrop1.immersion.CropRomUtils.getMIUIVersionCode():int");
    }

    private static boolean isAndroid5OrAbove() {
        return VERSION.SDK_INT >= 21;
    }

    public static int stringToInt(String str) {
        return Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches() ? Integer.valueOf(str).intValue() : null;
    }
}
