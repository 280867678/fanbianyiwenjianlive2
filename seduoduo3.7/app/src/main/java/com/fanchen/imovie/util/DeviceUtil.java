package com.fanchen.imovie.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.fanchen.imovie.AbstractMovieApplication;
import com.google.gson.Gson;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.C4194L;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import java.io.File;
import java.io.IOException;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public class DeviceUtil {

    /* renamed from: a */
    public static final String f12859a = "DeviceUtil";

    /* renamed from: b */
    public static Gson f12860b = new Gson();

    /* renamed from: a */
    public static String m31529a() {
        return m31520e(AbstractMovieApplication.getContext());
    }

    /* renamed from: b */
    public static int m31524b(String str) {
        return 0;
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: b */
    public static String m31525b(Context context) {
        try {
            if (((TelephonyManager) context.getSystemService("phone")) != null) {
                return Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "android_id");
            }
            return "";
        } catch (SecurityException | Exception unused) {
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: c */
    public static String m31523c(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || Build.VERSION.SDK_INT < 26 || Build.VERSION.SDK_INT >= 29 || telephonyManager.getImei() == null) {
                return "";
            }
            return telephonyManager.getImei();
        } catch (SecurityException | Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static String m31521d(Context context) {
        String subscriberId;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (m31524b("android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        try {
            subscriberId = telephonyManager.getSubscriberId();
        } catch (SecurityException | Exception unused) {
        }
        return subscriberId != null ? subscriberId : "";
    }

    /* renamed from: e */
    public static synchronized String m31520e(Context context) {
        String h;
        synchronized (DeviceUtil.class) {
            h = m31517h(context);
            if (h == null) {
                h = m31528a(context);
                m31527a(h);
            }
            String str = f12859a;
            Log.d(str, "final read device ID " + h);
        }
        return h;
    }

    /* renamed from: f */
    public static String m31519f(Context context) {
        String line1Number;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (m31524b("android.permission.READ_SMS") != 0 && m31524b("android.permission.READ_PHONE_NUMBERS") != 0 && m31524b("android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        try {
            line1Number = telephonyManager.getLine1Number();
        } catch (SecurityException | Exception unused) {
        }
        return line1Number != null ? line1Number : "";
    }

    /* renamed from: g */
    public static String m31518g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        boolean z = true;
        if (telephonyManager.getSimState() == 1) {
            z = false;
        }
        if (!z || m31524b("android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        try {
            String simSerialNumber = telephonyManager.getSimSerialNumber();
            if (simSerialNumber != null) {
                C4194L.m14952b("getIMEI==========simNum:" + simSerialNumber);
                return simSerialNumber;
            }
        } catch (SecurityException | Exception unused) {
        }
        return "";
    }

    /* renamed from: h */
    public static String m31517h(Context context) {
        String c = m31522c(SpecificConfig.m14984b());
        if (c != null) {
            m31527a(c);
            return c;
        }
        String c2 = m31522c(SpecificConfig.m14980f());
        if (c2 != null) {
            m31527a(c2);
            return c2;
        }
        String c3 = m31522c(SpecificConfig.m14982d());
        if (c3 != null) {
            m31527a(c3);
        }
        return c3;
    }

    /* renamed from: a */
    public static void m31527a(String str) {
        String b = SpecificConfig.m14984b();
        String f = SpecificConfig.m14980f();
        String d = SpecificConfig.m14982d();
        if (m31522c(b) == null) {
            m31526a(str, new File(b));
        }
        if (m31522c(f) == null) {
            m31526a(str, new File(f));
        }
        if (m31522c(d) == null) {
            m31526a(str, new File(d));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized java.lang.String m31522c(java.lang.String r6) {
        /*
            java.lang.Class<com.fanchen.imovie.util.DeviceUtil> r0 = com.fanchen.imovie.util.DeviceUtil.class
            monitor-enter(r0)
            java.lang.String r1 = ""
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L28
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L28
            okhttp3.internal.io.FileSystem r4 = okhttp3.internal.p392io.FileSystem.f42064a     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L28
            okio.Source r3 = r4.mo2649e(r3)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L28
            okio.BufferedSource r3 = okio.Okio.m2498a(r3)     // Catch: java.lang.Throwable -> L26 java.io.IOException -> L28
            java.lang.String r1 = r3.mo2458v()     // Catch: java.io.IOException -> L24 java.lang.Throwable -> L5c
            if (r3 == 0) goto L35
            r3.close()     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L69
            goto L35
        L1f:
            r3 = move-exception
        L20:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L69
            goto L35
        L24:
            r4 = move-exception
            goto L2a
        L26:
            r6 = move-exception
            goto L5e
        L28:
            r4 = move-exception
            r3 = r2
        L2a:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto L35
            r3.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L69
            goto L35
        L33:
            r3 = move-exception
            goto L20
        L35:
            java.lang.String r3 = com.fanchen.imovie.util.DeviceUtil.f12859a     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r4.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = "read deviceId from "
            r4.append(r5)     // Catch: java.lang.Throwable -> L69
            r4.append(r6)     // Catch: java.lang.Throwable -> L69
            java.lang.String r6 = " result "
            r4.append(r6)     // Catch: java.lang.Throwable -> L69
            r4.append(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L69
            android.util.Log.d(r3, r6)     // Catch: java.lang.Throwable -> L69
            boolean r6 = r1.isEmpty()     // Catch: java.lang.Throwable -> L69
            if (r6 == 0) goto L5a
            r1 = r2
        L5a:
            monitor-exit(r0)
            return r1
        L5c:
            r6 = move-exception
            r2 = r3
        L5e:
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L69
            goto L68
        L64:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L69
        L68:
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fanchen.imovie.util.DeviceUtil.m31522c(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static void m31526a(String str, File file) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Sink b = Okio.m2497b(file);
            BufferedSink a = Okio.m2499a(b);
            a.mo2482b(str);
            if (a != null) {
                a.close();
            }
            if (b != null) {
                b.close();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        String str2 = f12859a;
        Log.d(str2, "save account to " + file.getAbsolutePath() + " account info " + str);
    }

    @NotNull
    /* renamed from: a */
    public static String m31528a(Context context) {
        String b = m31525b(context);
        if (TextUtils.isEmpty(b) || b.length() <= 3) {
            b = m31521d(context);
            if (TextUtils.isEmpty(b) || b.length() <= 3) {
                b = m31518g(context);
                if (TextUtils.isEmpty(b) || b.length() <= 3) {
                    b = m31523c(context);
                    if (TextUtils.isEmpty(b) || b.length() <= 3) {
                        b = m31519f(context);
                        if (TextUtils.isEmpty(b) || b.length() <= 3) {
                            b = NativeInvoker.m14379a();
                        }
                    }
                }
            }
        }
        return b.trim();
    }
}
