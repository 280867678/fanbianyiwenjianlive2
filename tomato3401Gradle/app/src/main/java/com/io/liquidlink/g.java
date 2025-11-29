package com.io.liquidlink;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.io.liquidlink.g.a;
import com.io.liquidlink.g.b;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.IdentityHashMap;
import java.util.Locale;

/* loaded from: classes3.dex */
public class g {
    private static g n;
    private static final Object o = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final Context f552a;

    /* renamed from: b  reason: collision with root package name */
    private final String f553b;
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
        if (r2.hasMoreElements() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
        r3 = r2.nextElement();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        if (r3.isLoopbackAddress() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
        r6.m.put(new java.lang.String("localIP"), r3.getHostAddress());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0046, code lost:
        if (r0 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
        if (r0.hasMoreElements() == false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(Context context) {
        Integer num;
        String str;
        String str2;
        this.f552a = context;
        this.f553b = context.getPackageName();
        String str3 = null;
        try {
            num = Integer.valueOf(this.f552a.getPackageManager().getPackageInfo(this.f552a.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            num = null;
        }
        this.d = num;
        this.e = Build.MODEL;
        this.f = Build.ID;
        this.g = Build.DISPLAY;
        this.h = Build.BRAND;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException unused2) {
        }
        this.j = str2;
        if (Build.VERSION.SDK_INT < 26) {
            str3 = Build.SERIAL;
        } else {
            try {
                str3 = Build.getSerial();
            } catch (SecurityException unused3) {
            }
        }
        this.k = str3;
        this.l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.i = str;
        try {
            str2 = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
        } catch (SecurityException unused4) {
            str2 = null;
        }
        this.j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.k = str3;
        this.l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        try {
            str = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (SecurityException unused5) {
            str = null;
        }
        this.i = str;
        str2 = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
        this.j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.k = str3;
        this.l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.k = str3;
        this.l = Settings.Secure.getString(context.getContentResolver(), "android_id");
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
            fileChannel = new RandomAccessFile(this.f552a.getApplicationInfo().sourceDir, "r").getChannel();
            try {
                a a2 = b.a(fileChannel);
                if (a2 == null) {
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused) {
                        }
                    }
                    return "";
                }
                byte[] c = a2.c();
                if (c == null) {
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return "";
                }
                String str = new String(Base64.encode(c, 10), "UTF-8");
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                return str;
            } catch (FileNotFoundException unused4) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused5) {
                    }
                }
                return null;
            } catch (IOException unused6) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused7) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused9) {
            fileChannel = null;
        } catch (IOException unused10) {
            fileChannel = null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
        }
    }

    public String b() {
        return this.f553b;
    }

    public String c() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f552a.getPackageManager().getPackageInfo(this.f552a.getPackageName(), 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                String upperCase = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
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
