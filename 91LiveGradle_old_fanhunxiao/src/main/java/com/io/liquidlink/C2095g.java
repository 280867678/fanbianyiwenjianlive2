package com.io.liquidlink;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.bumptech.glide.load.Key;
import com.io.liquidlink.p072g.C2096a;
import com.io.liquidlink.p072g.C2097b;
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

/* renamed from: com.io.liquidlink.g */
public class C2095g {

    /* renamed from: n */
    private static C2095g f1502n;

    /* renamed from: o */
    private static final Object f1503o = new Object();

    /* renamed from: a */
    private final Context f1504a;

    /* renamed from: b */
    private final String f1505b;

    /* renamed from: c */
    private final String f1506c;

    /* renamed from: d */
    private final Integer f1507d;

    /* renamed from: e */
    private final String f1508e;

    /* renamed from: f */
    private final String f1509f;

    /* renamed from: g */
    private final String f1510g;

    /* renamed from: h */
    private final String f1511h;

    /* renamed from: i */
    private final String f1512i;

    /* renamed from: j */
    private final String f1513j;

    /* renamed from: k */
    private final String f1514k;

    /* renamed from: l */
    private final String f1515l;

    /* renamed from: m */
    private final IdentityHashMap f1516m = new IdentityHashMap();

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004c, code lost:
        if (r0.hasMoreElements() == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004e, code lost:
        r2 = r0.nextElement().getInetAddresses();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005c, code lost:
        if (r2.hasMoreElements() == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005e, code lost:
        r3 = r2.nextElement();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0068, code lost:
        if (r3.isLoopbackAddress() != false) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006a, code lost:
        r6.f1516m.put(new java.lang.String("localIP"), r3.getHostAddress());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0046, code lost:
        if (r0 != null) goto L_0x0048;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ab A[SYNTHETIC, Splitter:B:31:0x00ab] */
    public C2095g(Context context) {
        Integer num;
        String str;
        String str2;
        this.f1504a = context;
        this.f1505b = context.getPackageName();
        this.f1506c = Build.VERSION.RELEASE;
        String str3 = null;
        try {
            num = Integer.valueOf(this.f1504a.getPackageManager().getPackageInfo(this.f1504a.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            num = null;
        }
        this.f1507d = num;
        this.f1508e = Build.MODEL;
        this.f1509f = Build.ID;
        this.f1510g = Build.DISPLAY;
        this.f1511h = Build.BRAND;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException unused2) {
        }
        this.f1513j = str2;
        if (Build.VERSION.SDK_INT < 26) {
            str3 = Build.SERIAL;
        } else {
            try {
                str3 = Build.getSerial();
            } catch (SecurityException unused3) {
            }
        }
        this.f1514k = str3;
        this.f1515l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f1512i = str;
        try {
            str2 = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (SecurityException unused4) {
            str2 = null;
        }
        this.f1513j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.f1514k = str3;
        this.f1515l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        try {
            str = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (SecurityException unused5) {
            str = null;
        }
        this.f1512i = str;
        str2 = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        this.f1513j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.f1514k = str3;
        this.f1515l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f1514k = str3;
        this.f1515l = Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* renamed from: a */
    public static C2095g m1871a(Context context) {
        synchronized (f1503o) {
            if (f1502n == null) {
                f1502n = new C2095g(context.getApplicationContext());
            }
        }
        return f1502n;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x004c A[SYNTHETIC, Splitter:B:29:0x004c] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0053 A[SYNTHETIC, Splitter:B:37:0x0053] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x005a A[SYNTHETIC, Splitter:B:45:0x005a] */
    /* renamed from: a */
    public String mo33457a() {
        FileChannel fileChannel;
        Throwable th;
        try {
            fileChannel = new RandomAccessFile(this.f1504a.getApplicationInfo().sourceDir, "r").getChannel();
            try {
                C2096a a = C2097b.m1893a(fileChannel);
                if (a == null) {
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused) {
                        }
                    }
                    return "";
                }
                byte[] c = a.mo33474c();
                if (c == null) {
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return "";
                }
                String str = new String(Base64.encode(c, 10), Key.STRING_CHARSET_NAME);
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
            if (fileChannel != null) {
            }
            return null;
        } catch (IOException unused10) {
            fileChannel = null;
            if (fileChannel != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
            if (fileChannel != null) {
            }
            throw th;
        }
    }

    /* renamed from: b */
    public String mo33458b() {
        return this.f1505b;
    }

    /* renamed from: c */
    public String mo33459c() {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(this.f1504a.getPackageManager().getPackageInfo(this.f1504a.getPackageName(), 64).signatures[0].toByteArray());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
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
    public String mo33460d() {
        return this.f1506c;
    }

    /* renamed from: e */
    public Integer mo33461e() {
        return this.f1507d;
    }

    /* renamed from: f */
    public String mo33462f() {
        return this.f1508e;
    }

    /* renamed from: g */
    public String mo33463g() {
        return this.f1509f;
    }

    /* renamed from: h */
    public String mo33464h() {
        return this.f1510g;
    }

    /* renamed from: i */
    public String mo33465i() {
        return this.f1511h;
    }

    /* renamed from: j */
    public String mo33466j() {
        return this.f1512i;
    }

    /* renamed from: k */
    public String mo33467k() {
        return this.f1513j;
    }

    /* renamed from: l */
    public String mo33468l() {
        return this.f1514k;
    }

    /* renamed from: m */
    public String mo33469m() {
        return this.f1515l;
    }

    /* renamed from: n */
    public IdentityHashMap mo33470n() {
        return this.f1516m;
    }
}
