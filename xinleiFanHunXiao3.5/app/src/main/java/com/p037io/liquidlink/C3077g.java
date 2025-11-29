package com.p037io.liquidlink;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.p037io.liquidlink.p044g.C3078a;
import com.p037io.liquidlink.p044g.C3079b;
import com.slzhibo.library.analytics.AopConstants;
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
import kotlin.UByte;

/* renamed from: com.io.liquidlink.g */
/* loaded from: classes7.dex */
public class C3077g {

    /* renamed from: n */
    private static C3077g f1340n;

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
        if (r2.hasMoreElements() == false) goto L_0x0048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
        r3 = r2.nextElement();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
        if (r3.isLoopbackAddress() != false) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
        r6.f1354m.put(new java.lang.String("localIP"), r3.getHostAddress());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0046, code lost:
        if (r0 != null) goto L_0x0048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
        if (r0.hasMoreElements() == false) goto L_0x007b;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3077g(Context context) {
        Integer num;
        String str;
        String str2;
        this.f1342a = context;
        this.f1343b = context.getPackageName();
        String str3 = null;
        try {
            num = Integer.valueOf(this.f1342a.getPackageManager().getPackageInfo(this.f1342a.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            num = null;
        }
        this.f1345d = num;
        this.f1346e = Build.MODEL;
        this.f1347f = Build.ID;
        this.f1348g = Build.DISPLAY;
        this.f1349h = Build.BRAND;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException unused2) {
        }
        this.f1350i = str;
        try {
            str2 = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
        } catch (SecurityException unused3) {
            str2 = null;
        }
        this.f1351j = str2;
        if (Build.VERSION.SDK_INT < 26) {
            str3 = Build.SERIAL;
        } else {
            try {
                str3 = Build.getSerial();
            } catch (SecurityException unused4) {
            }
        }
        this.f1352k = str3;
        this.f1353l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        try {
            str = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (SecurityException unused5) {
            str = null;
        }
        this.f1350i = str;
        str2 = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
        this.f1351j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.f1352k = str3;
        this.f1353l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f1352k = str3;
        this.f1353l = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f1351j = str2;
        if (Build.VERSION.SDK_INT < 26) {
        }
        this.f1352k = str3;
        this.f1353l = Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* renamed from: a */
    public static C3077g m1380a(Context context) {
        synchronized (f1341o) {
            if (f1340n == null) {
                f1340n = new C3077g(context.getApplicationContext());
            }
        }
        return f1340n;
    }

    /* renamed from: a */
    public String m1381a() {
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
            C3078a a = C3079b.m1361a(fileChannel);
            if (a == null) {
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException unused3) {
                    }
                }
                return "";
            }
            byte[] c = a.m1363c();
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
    public String m1379b() {
        return this.f1343b;
    }

    /* renamed from: c */
    public String m1378c() {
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
    public String m1377d() {
        return this.f1344c;
    }

    /* renamed from: e */
    public Integer m1376e() {
        return this.f1345d;
    }

    /* renamed from: f */
    public String m1375f() {
        return this.f1346e;
    }

    /* renamed from: g */
    public String m1374g() {
        return this.f1347f;
    }

    /* renamed from: h */
    public String m1373h() {
        return this.f1348g;
    }

    /* renamed from: i */
    public String m1372i() {
        return this.f1349h;
    }

    /* renamed from: j */
    public String m1371j() {
        return this.f1350i;
    }

    /* renamed from: k */
    public String m1370k() {
        return this.f1351j;
    }

    /* renamed from: l */
    public String m1369l() {
        return this.f1352k;
    }

    /* renamed from: m */
    public String m1368m() {
        return this.f1353l;
    }

    /* renamed from: n */
    public IdentityHashMap m1367n() {
        return this.f1354m;
    }
}
