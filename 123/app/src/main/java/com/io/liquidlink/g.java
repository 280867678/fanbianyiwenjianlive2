package com.io.liquidlink;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.io.liquidlink.g.a;
import com.io.liquidlink.g.b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.IdentityHashMap;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes6.dex */
public class g {
    private static g n;
    private static final Object o = new Object();
    private final Context a;
    private final String b;
    private final Integer d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final IdentityHashMap m = new IdentityHashMap();
    private final String c = Build.VERSION.RELEASE;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        r2 = r0.nextElement().getInetAddresses();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
        if (r2.hasMoreElements() == false) goto L_0x0048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
        r3 = r2.nextElement();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        if (r3.isLoopbackAddress() != false) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
        r6.m.put(new java.lang.String("localIP"), r3.getHostAddress());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0046, code lost:
        if (r0 != null) goto L_0x0048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
        if (r0.hasMoreElements() == false) goto L_0x007b;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(android.content.Context r7) {
        /*
            r6 = this;
            r6.<init>()
            java.util.IdentityHashMap r0 = new java.util.IdentityHashMap
            r0.<init>()
            r6.m = r0
            r6.a = r7
            java.lang.String r0 = r7.getPackageName()
            r6.b = r0
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            r6.c = r0
            android.content.Context r0 = r6.a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            android.content.Context r2 = r6.a     // Catch: NameNotFoundException -> 0x002f
            java.lang.String r2 = r2.getPackageName()     // Catch: NameNotFoundException -> 0x002f
            r3 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch: NameNotFoundException -> 0x002f
            int r0 = r0.versionCode     // Catch: NameNotFoundException -> 0x002f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: NameNotFoundException -> 0x002f
            goto L_0x0030
        L_0x002f:
            r0 = r1
        L_0x0030:
            r6.d = r0
            java.lang.String r0 = android.os.Build.MODEL
            r6.e = r0
            java.lang.String r0 = android.os.Build.ID
            r6.f = r0
            java.lang.String r0 = android.os.Build.DISPLAY
            r6.g = r0
            java.lang.String r0 = android.os.Build.BRAND
            r6.h = r0
            java.util.Enumeration r0 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: SocketException -> 0x007b
            if (r0 == 0) goto L_0x007b
        L_0x0048:
            boolean r2 = r0.hasMoreElements()     // Catch: SocketException -> 0x007b
            if (r2 == 0) goto L_0x007b
            java.lang.Object r2 = r0.nextElement()     // Catch: SocketException -> 0x007b
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: SocketException -> 0x007b
            java.util.Enumeration r2 = r2.getInetAddresses()     // Catch: SocketException -> 0x007b
        L_0x0058:
            boolean r3 = r2.hasMoreElements()     // Catch: SocketException -> 0x007b
            if (r3 == 0) goto L_0x0048
            java.lang.Object r3 = r2.nextElement()     // Catch: SocketException -> 0x007b
            java.net.InetAddress r3 = (java.net.InetAddress) r3     // Catch: SocketException -> 0x007b
            boolean r4 = r3.isLoopbackAddress()     // Catch: SocketException -> 0x007b
            if (r4 != 0) goto L_0x0058
            java.lang.String r4 = new java.lang.String     // Catch: SocketException -> 0x007b
            java.lang.String r5 = "localIP"
            r4.<init>(r5)     // Catch: SocketException -> 0x007b
            java.util.IdentityHashMap r5 = r6.m     // Catch: SocketException -> 0x007b
            java.lang.String r3 = r3.getHostAddress()     // Catch: SocketException -> 0x007b
            r5.put(r4, r3)     // Catch: SocketException -> 0x007b
            goto L_0x0058
        L_0x007b:
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            java.lang.String r0 = r0.getDeviceId()     // Catch: SecurityException -> 0x0088
            goto L_0x0089
        L_0x0088:
            r0 = r1
        L_0x0089:
            r6.i = r0
            java.lang.String r0 = "wifi"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.net.wifi.WifiManager r0 = (android.net.wifi.WifiManager) r0
            android.net.wifi.WifiInfo r0 = r0.getConnectionInfo()     // Catch: SecurityException -> 0x009d
            java.lang.String r0 = r0.getMacAddress()     // Catch: SecurityException -> 0x009d
            goto L_0x009e
        L_0x009d:
            r0 = r1
        L_0x009e:
            r6.j = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r0 >= r2) goto L_0x00a9
            java.lang.String r1 = android.os.Build.SERIAL
            goto L_0x00ad
        L_0x00a9:
            java.lang.String r1 = android.os.Build.getSerial()     // Catch: SecurityException -> 0x00ad
        L_0x00ad:
            r6.k = r1
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r0 = "android_id"
            java.lang.String r7 = android.provider.Settings.Secure.getString(r7, r0)
            r6.l = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.g.<init>(android.content.Context):void");
    }

    public static g a(Context context) {
        synchronized (o) {
            if (n == null) {
                n = new g(context.getApplicationContext());
            }
        }
        return n;
    }

    public String a() {
        FileChannel fileChannel;
        Throwable th;
        try {
            fileChannel = new RandomAccessFile(this.a.getApplicationInfo().sourceDir, "r").getChannel();
        } catch (FileNotFoundException unused) {
            fileChannel = null;
        } catch (IOException unused2) {
            fileChannel = null;
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
        try {
            a a = b.a(fileChannel);
            if (a == null) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                return "";
            }
            byte[] c = a.c();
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

    public String b() {
        return this.b;
    }

    public String c() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 64).signatures[0].toByteArray());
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

    public String d() {
        return this.c;
    }

    public Integer e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.g;
    }

    public String i() {
        return this.h;
    }

    public String j() {
        return this.i;
    }

    public String k() {
        return this.j;
    }

    public String l() {
        return this.k;
    }

    public String m() {
        return this.l;
    }

    public IdentityHashMap n() {
        return this.m;
    }
}
