package com.wuhenzhizao.titlebar.statusbar;

import android.os.Build;
import android.text.TextUtils;

public class OSUtils {
    private static final String KEY_VERSION_EMUI = "ro.build.version.emui";
    private static final String KEY_VERSION_MIUI = "ro.miui.ui.version.name";
    private static final String KEY_VERSION_OPPO = "ro.build.version.opporom";
    private static final String KEY_VERSION_SMARTISAN = "ro.smartisan.version";
    private static final String KEY_VERSION_VIVO = "ro.vivo.os.version";
    private static final String ROM_EMUI = "EMUI";
    private static final String ROM_FLYME = "FLYME";
    private static final String ROM_MIUI = "MIUI";
    private static final String ROM_OPPO = "OPPO";
    private static final String ROM_QIKU = "QIKU";
    private static final String ROM_SMARTISAN = "SMARTISAN";
    private static final String ROM_VIVO = "VIVO";
    private static String sName;
    private static String sVersion;

    private static java.lang.String getProp(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.wuhenzhizao.titlebar.statusbar.OSUtils.getProp(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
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
        goto L_0x0039;
        r0 = move-exception;
        r0.printStackTrace();
        return r4;
        r4 = move-exception;
        r0 = r1;
        goto L_0x0040;
        goto L_0x004c;
    L_0x003f:
        r4 = move-exception;
        if (r0 == 0) goto L_0x004a;
        r0.close();
        goto L_0x004a;
        r0 = move-exception;
        r0.printStackTrace();
        throw r4;
    L_0x004b:
        r1 = r0;
        if (r1 == 0) goto L_0x0056;
        r1.close();
        goto L_0x0056;
        r4 = move-exception;
        r4.printStackTrace();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wuhenzhizao.titlebar.statusbar.OSUtils.getProp(java.lang.String):java.lang.String");
    }

    public static boolean isEmui() {
        return check("EMUI");
    }

    public static boolean isMiui() {
        return check("MIUI");
    }

    public static boolean isVivo() {
        return check("VIVO");
    }

    public static boolean isOppo() {
        return check("OPPO");
    }

    public static boolean isFlyme() {
        return check("FLYME");
    }

    public static boolean is360() {
        if (!check("QIKU")) {
            if (!check("360")) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSmartisan() {
        return check("SMARTISAN");
    }

    public static String getName() {
        if (sName == null) {
            check("");
        }
        return sName;
    }

    public static String getVersion() {
        if (sVersion == null) {
            check("");
        }
        return sVersion;
    }

    private static boolean check(String str) {
        String str2 = sName;
        if (str2 != null) {
            return str2.equals(str);
        }
        CharSequence prop = getProp(KEY_VERSION_MIUI);
        sVersion = prop;
        if (TextUtils.isEmpty(prop)) {
            prop = getProp(KEY_VERSION_EMUI);
            sVersion = prop;
            if (TextUtils.isEmpty(prop)) {
                prop = getProp(KEY_VERSION_OPPO);
                sVersion = prop;
                if (TextUtils.isEmpty(prop)) {
                    prop = getProp(KEY_VERSION_VIVO);
                    sVersion = prop;
                    if (TextUtils.isEmpty(prop)) {
                        prop = getProp(KEY_VERSION_SMARTISAN);
                        sVersion = prop;
                        if (TextUtils.isEmpty(prop)) {
                            sVersion = Build.DISPLAY;
                            Object obj = "FLYME";
                            if (sVersion.toUpperCase().contains(obj)) {
                                sName = obj;
                            } else {
                                sVersion = "unknown";
                                sName = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            sName = "SMARTISAN";
                        }
                    } else {
                        sName = "VIVO";
                    }
                } else {
                    sName = "OPPO";
                }
            } else {
                sName = "EMUI";
            }
        } else {
            sName = "MIUI";
        }
        return sName.equals(str);
    }
}
