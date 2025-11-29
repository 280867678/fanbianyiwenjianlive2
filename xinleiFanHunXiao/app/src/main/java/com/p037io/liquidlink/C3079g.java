package com.p037io.liquidlink;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.p037io.liquidlink.p044g.C3080a;
import com.p037io.liquidlink.p044g.C3081b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.IdentityHashMap;
import java.util.Locale;
import kotlin.UByte;

/* renamed from: com.io.liquidlink.g */
/* loaded from: classes6.dex */
public class C3079g {

    /* renamed from: n */
    private static C3079g f1340n;

    /* renamed from: o */
    private static final Object f1341o = new Object();

    /* renamed from: a */
    private final Context f1342a;

    /* renamed from: b */
    private final String f1343b;

    /* renamed from: d */
    private final Integer f1345d;

    /* renamed from: e */
    private final String f1346e;

    /* renamed from: f */
    private final String f1347f;

    /* renamed from: g */
    private final String f1348g;

    /* renamed from: h */
    private final String f1349h;

    /* renamed from: i */
    private final String f1350i;

    /* renamed from: j */
    private final String f1351j;

    /* renamed from: k */
    private final String f1352k;

    /* renamed from: l */
    private final String f1353l;

    /* renamed from: m */
    private final IdentityHashMap f1354m = new IdentityHashMap();

    /* renamed from: c */
    private final String f1344c = Build.VERSION.RELEASE;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        r2 = r0.nextElement().getInetAddresses();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
        if (r2.hasMoreElements() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
        r3 = r2.nextElement();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        if (r3.isLoopbackAddress() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
        r6.f1354m.put(new java.lang.String("localIP"), r3.getHostAddress());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0046, code lost:
        if (r0 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
        if (r0.hasMoreElements() == false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3079g(android.content.Context r7) {
        /*
            r6 = this;
            r6.<init>()
            java.util.IdentityHashMap r0 = new java.util.IdentityHashMap
            r0.<init>()
            r6.f1354m = r0
            r6.f1342a = r7
            java.lang.String r0 = r7.getPackageName()
            r6.f1343b = r0
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            r6.f1344c = r0
            android.content.Context r0 = r6.f1342a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            android.content.Context r2 = r6.f1342a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            java.lang.String r2 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            int r0 = r0.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2f
            goto L30
        L2f:
            r0 = r1
        L30:
            r6.f1345d = r0
            java.lang.String r0 = android.os.Build.MODEL
            r6.f1346e = r0
            java.lang.String r0 = android.os.Build.ID
            r6.f1347f = r0
            java.lang.String r0 = android.os.Build.DISPLAY
            r6.f1348g = r0
            java.lang.String r0 = android.os.Build.BRAND
            r6.f1349h = r0
            java.util.Enumeration r0 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.net.SocketException -> L7b
            if (r0 == 0) goto L7b
        L48:
            boolean r2 = r0.hasMoreElements()     // Catch: java.net.SocketException -> L7b
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r0.nextElement()     // Catch: java.net.SocketException -> L7b
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: java.net.SocketException -> L7b
            java.util.Enumeration r2 = r2.getInetAddresses()     // Catch: java.net.SocketException -> L7b
        L58:
            boolean r3 = r2.hasMoreElements()     // Catch: java.net.SocketException -> L7b
            if (r3 == 0) goto L48
            java.lang.Object r3 = r2.nextElement()     // Catch: java.net.SocketException -> L7b
            java.net.InetAddress r3 = (java.net.InetAddress) r3     // Catch: java.net.SocketException -> L7b
            boolean r4 = r3.isLoopbackAddress()     // Catch: java.net.SocketException -> L7b
            if (r4 != 0) goto L58
            java.lang.String r4 = new java.lang.String     // Catch: java.net.SocketException -> L7b
            java.lang.String r5 = "localIP"
            r4.<init>(r5)     // Catch: java.net.SocketException -> L7b
            java.util.IdentityHashMap r5 = r6.f1354m     // Catch: java.net.SocketException -> L7b
            java.lang.String r3 = r3.getHostAddress()     // Catch: java.net.SocketException -> L7b
            r5.put(r4, r3)     // Catch: java.net.SocketException -> L7b
            goto L58
        L7b:
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.lang.String r0 = r0.getDeviceId()     // Catch: java.lang.SecurityException -> L88
            goto L89
        L88:
            r0 = r1
        L89:
            r6.f1350i = r0
            java.lang.String r0 = "wifi"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            android.net.wifi.WifiInfo r0 = r0.getConnectionInfo()     // Catch: java.lang.SecurityException -> L9d
            java.lang.String r0 = r0.getMacAddress()     // Catch: java.lang.SecurityException -> L9d
            goto L9e
        L9d:
            r0 = r1
        L9e:
            r6.f1351j = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r0 >= r2) goto La9
            java.lang.String r1 = android.os.Build.SERIAL
            goto Lad
        La9:
            java.lang.String r1 = android.os.Build.getSerial()     // Catch: java.lang.SecurityException -> Lad
        Lad:
            r6.f1352k = r1
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r0 = "android_id"
            java.lang.String r7 = android.provider.Settings.Secure.getString(r7, r0)
            r6.f1353l = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.C3079g.<init>(android.content.Context):void");
    }

    /* renamed from: a */
    public static C3079g m1507a(Context context) {
        synchronized (f1341o) {
            if (f1340n == null) {
                f1340n = new C3079g(context.getApplicationContext());
            }
        }
        return f1340n;
    }

    /* renamed from: a */
    public String m1508a() {
        FileChannel fileChannel;
        Throwable th;
        try {
            fileChannel = new RandomAccessFile(this.f1342a.getApplicationInfo().sourceDir, "r").getChannel();
        } catch (FileNotFoundException unused) {
            fileChannel = null;
        } catch (IOException unused2) {
            fileChannel = null;
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
        try {
            C3080a a = C3081b.m1488a(fileChannel);
            if (a == null) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                return "";
            }
            byte[] c = a.m1490c();
            if (c == null) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused4) {
                    }
                }
                return "";
            }
            String str = new String(Base64.encode(c, 10), "UTF-8");
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused5) {
                }
            }
            return str;
        } catch (FileNotFoundException unused6) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused7) {
                }
            }
            return null;
        } catch (IOException unused8) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused9) {
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused10) {
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public String m1506b() {
        return this.f1343b;
    }

    /* renamed from: c */
    public String m1505c() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f1342a.getPackageManager().getPackageInfo(this.f1342a.getPackageName(), 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String upperCase = Integer.toHexString(b & UByte.MAX_VALUE).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    sb.append("0");
                }
                sb.append(upperCase);
                sb.append(":");
            }
            String sb2 = sb.toString();
            return sb2.substring(0, sb2.length() - 1);
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public String m1504d() {
        return this.f1344c;
    }

    /* renamed from: e */
    public Integer m1503e() {
        return this.f1345d;
    }

    /* renamed from: f */
    public String m1502f() {
        return this.f1346e;
    }

    /* renamed from: g */
    public String m1501g() {
        return this.f1347f;
    }

    /* renamed from: h */
    public String m1500h() {
        return this.f1348g;
    }

    /* renamed from: i */
    public String m1499i() {
        return this.f1349h;
    }

    /* renamed from: j */
    public String m1498j() {
        return this.f1350i;
    }

    /* renamed from: k */
    public String m1497k() {
        return this.f1351j;
    }

    /* renamed from: l */
    public String m1496l() {
        return this.f1352k;
    }

    /* renamed from: m */
    public String m1495m() {
        return this.f1353l;
    }

    /* renamed from: n */
    public IdentityHashMap m1494n() {
        return this.f1354m;
    }
}
