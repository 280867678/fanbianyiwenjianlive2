package mtopsdk.xstate.g;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import f.b.c.d;
import f.b.c.e;
import f.b.c.g;
import java.util.Random;

/* compiled from: PhoneInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static g f13000a = g.a();

    private static String a() {
        StringBuilder sb = new StringBuilder();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf = String.valueOf(currentTimeMillis);
            sb.append(valueOf.substring(valueOf.length() - 5));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.MODEL.replaceAll(" ", ""));
            while (sb2.length() < 6) {
                sb2.append('0');
            }
            sb.append(sb2.substring(0, 6));
            Random random = new Random(currentTimeMillis);
            long j2 = 0;
            while (j2 < 4096) {
                j2 = random.nextLong();
            }
            sb.append(Long.toHexString(j2).substring(0, 4));
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[generateImei] error --->" + th.toString());
        }
        return sb.toString();
    }

    @TargetApi(8)
    public static String b(Context context) {
        Throwable th;
        StringBuilder sb = new StringBuilder();
        try {
            sb = new StringBuilder(g.a(context, "MtopConfigStore", "PHONE_INFO_STORE.", "mtopsdk_imei"));
            try {
                if (d.c(sb.toString())) {
                    return new String(Base64.decode(sb.toString(), 0));
                }
                StringBuilder sb2 = new StringBuilder(((TelephonyManager) context.getSystemService("phone")).getDeviceId());
                try {
                    sb = d.a(sb2.toString()) ? new StringBuilder(a()) : sb2;
                    StringBuilder sb3 = new StringBuilder(sb.toString().replaceAll(" ", "").trim());
                    while (sb3.length() < 15) {
                        sb3.insert(0, "0");
                    }
                    g.a(context, "MtopConfigStore", "PHONE_INFO_STORE.", "mtopsdk_imei", Base64.encodeToString(sb3.toString().getBytes(), 0));
                    return sb3.toString().trim();
                } catch (Throwable th2) {
                    th = th2;
                    sb = sb2;
                    e.b("mtopsdk.PhoneInfo", "[getImei] error ---" + th.toString());
                    return sb.toString();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @TargetApi(8)
    public static String c(Context context) {
        Throwable th;
        StringBuilder sb = new StringBuilder();
        try {
            sb = new StringBuilder(g.a(context, "MtopConfigStore", "PHONE_INFO_STORE.", "mtopsdk_imsi"));
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (d.c(sb.toString())) {
            return new String(Base64.decode(sb.toString(), 0));
        }
        StringBuilder sb2 = new StringBuilder(((TelephonyManager) context.getSystemService("phone")).getSubscriberId());
        try {
            sb = d.a(sb2.toString()) ? new StringBuilder(a()) : sb2;
            sb = new StringBuilder(sb.toString().replaceAll(" ", "").trim());
            while (sb.length() < 15) {
                sb.insert(0, "0");
            }
            g.a(context, "MtopConfigStore", "PHONE_INFO_STORE.", "mtopsdk_imsi", Base64.encodeToString(sb.toString().getBytes(), 0));
        } catch (Throwable th4) {
            th = th4;
            sb = sb2;
            e.b("mtopsdk.PhoneInfo", "[getImsi]error ---" + th.toString());
            return sb.toString();
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:5:0x000b, B:27:0x007c, B:29:0x0082), top: B:35:0x000b }] */
    @android.annotation.TargetApi(8)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(android.content.Context r13) {
        /*
            java.lang.String r0 = "mtopsdk_mac_address"
            java.lang.String r1 = "PHONE_INFO_STORE."
            java.lang.String r2 = "MtopConfigStore"
            java.lang.String r3 = ""
            if (r13 != 0) goto L_0x000b
            return r3
        L_0x000b:
            java.lang.String r4 = f.b.c.g.a(r13, r2, r1, r0)     // Catch: all -> 0x0091
            boolean r5 = f.b.c.d.c(r4)     // Catch: all -> 0x008e
            r6 = 0
            if (r5 == 0) goto L_0x0020
            java.lang.String r13 = new java.lang.String     // Catch: all -> 0x008e
            byte[] r0 = android.util.Base64.decode(r4, r6)     // Catch: all -> 0x008e
            r13.<init>(r0)     // Catch: all -> 0x008e
            return r13
        L_0x0020:
            java.lang.String r5 = "android.permission.ACCESS_WIFI_STATE"
            int r5 = r13.checkCallingOrSelfPermission(r5)     // Catch: all -> 0x008e
            if (r5 != 0) goto L_0x007b
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x008e
            r7 = 23
            if (r5 < r7) goto L_0x0068
            java.lang.String r5 = "wlan0"
            java.net.NetworkInterface r5 = java.net.NetworkInterface.getByName(r5)     // Catch: all -> 0x008e
            byte[] r5 = r5.getHardwareAddress()     // Catch: all -> 0x008e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x008e
            r7.<init>()     // Catch: all -> 0x008e
            r8 = 0
        L_0x003e:
            int r9 = r5.length     // Catch: all -> 0x008e
            if (r8 >= r9) goto L_0x0063
            java.lang.String r9 = "%02X%s"
            r10 = 2
            java.lang.Object[] r10 = new java.lang.Object[r10]     // Catch: all -> 0x008e
            r11 = r5[r8]     // Catch: all -> 0x008e
            java.lang.Byte r11 = java.lang.Byte.valueOf(r11)     // Catch: all -> 0x008e
            r10[r6] = r11     // Catch: all -> 0x008e
            int r11 = r5.length     // Catch: all -> 0x008e
            r12 = 1
            int r11 = r11 - r12
            if (r8 >= r11) goto L_0x0056
            java.lang.String r11 = ":"
            goto L_0x0057
        L_0x0056:
            r11 = r3
        L_0x0057:
            r10[r12] = r11     // Catch: all -> 0x008e
            java.lang.String r9 = java.lang.String.format(r9, r10)     // Catch: all -> 0x008e
            r7.append(r9)     // Catch: all -> 0x008e
            int r8 = r8 + 1
            goto L_0x003e
        L_0x0063:
            java.lang.String r3 = r7.toString()     // Catch: all -> 0x008e
            goto L_0x007c
        L_0x0068:
            java.lang.String r3 = "wifi"
            java.lang.Object r3 = r13.getSystemService(r3)     // Catch: all -> 0x008e
            android.net.wifi.WifiManager r3 = (android.net.wifi.WifiManager) r3     // Catch: all -> 0x008e
            android.net.wifi.WifiInfo r3 = r3.getConnectionInfo()     // Catch: all -> 0x008e
            if (r3 == 0) goto L_0x007b
            java.lang.String r3 = r3.getMacAddress()     // Catch: all -> 0x008e
            goto L_0x007c
        L_0x007b:
            r3 = r4
        L_0x007c:
            boolean r4 = f.b.c.d.c(r3)     // Catch: all -> 0x0091
            if (r4 == 0) goto L_0x00a9
            byte[] r4 = r3.getBytes()     // Catch: all -> 0x0091
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r6)     // Catch: all -> 0x0091
            f.b.c.g.a(r13, r2, r1, r0, r4)     // Catch: all -> 0x0091
            goto L_0x00a9
        L_0x008e:
            r13 = move-exception
            r3 = r4
            goto L_0x0092
        L_0x0091:
            r13 = move-exception
        L_0x0092:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[getLocalMacAddress]error ---"
            r0.<init>(r1)
            java.lang.String r13 = r13.toString()
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.String r0 = "mtopsdk.PhoneInfo"
            f.b.c.e.b(r0, r13)
        L_0x00a9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.xstate.g.a.d(android.content.Context):java.lang.String");
    }

    public static String e(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return deviceId != null ? deviceId.trim() : deviceId;
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[getOriginalImei]error ---" + th.toString());
            return null;
        }
    }

    public static String f(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
            return subscriberId != null ? subscriberId.trim() : subscriberId;
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[getOriginalImsi]error ---" + th.toString());
            return null;
        }
    }

    public static String g(Context context) {
        try {
            String str = Build.VERSION.RELEASE;
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            StringBuilder sb = new StringBuilder(32);
            sb.append("MTOPSDK/3.1.1.7");
            sb.append(" (");
            sb.append("Android");
            sb.append(";");
            sb.append(str);
            sb.append(";");
            sb.append(str2);
            sb.append(";");
            sb.append(str3);
            sb.append(")");
            return sb.toString();
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[getPhoneBaseInfo] error ---" + th.toString());
            return "";
        }
    }

    @TargetApi(3)
    public static String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[getAndroidId]error ---" + th.toString());
            return null;
        }
    }

    public static String b() {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Throwable th) {
            e.b("mtopsdk.PhoneInfo", "[getSerialNum]error ---" + th.toString());
            return null;
        }
    }
}
