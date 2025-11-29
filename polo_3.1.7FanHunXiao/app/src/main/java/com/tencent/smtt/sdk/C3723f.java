package com.tencent.smtt.sdk;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.f */
/* loaded from: classes2.dex */
public class C3723f {

    /* renamed from: a */
    public static int f11129a = 0;

    /* renamed from: b */
    public static boolean f11130b = false;

    /* renamed from: e */
    public static C3723f f11131e = null;

    /* renamed from: h */
    public static int f11132h = 0;

    /* renamed from: i */
    public static int f11133i = 3;

    /* renamed from: k */
    public static String f11134k;

    /* renamed from: c */
    public C3762u f11135c = null;

    /* renamed from: d */
    public C3762u f11136d = null;

    /* renamed from: f */
    public boolean f11137f = false;

    /* renamed from: g */
    public boolean f11138g = false;

    /* renamed from: j */
    public File f11139j = null;

    /* renamed from: a */
    public static C3723f m11762a(boolean z) {
        if (f11131e == null && z) {
            synchronized (C3723f.class) {
                if (f11131e == null) {
                    f11131e = new C3723f();
                }
            }
        }
        return f11131e;
    }

    /* renamed from: a */
    public static void m11765a(int i) {
        f11132h = i;
    }

    /* renamed from: b */
    private void m11760b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f11134k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f11139j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m11757d() {
        return f11132h;
    }

    /* renamed from: i */
    private int m11752i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f11139j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f11134k, "1")).intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return intValue;
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                    e.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* renamed from: a */
    public C3762u m11766a() {
        if (this.f11137f) {
            return this.f11135c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: all -> 0x016e, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m11764a(android.content.Context r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3723f.m11764a(android.content.Context, boolean, boolean):void");
    }

    /* renamed from: a */
    public void m11763a(String str) {
        f11134k = str;
    }

    /* renamed from: b */
    public boolean m11761b() {
        return this.f11137f;
    }

    /* renamed from: b */
    public boolean m11759b(boolean z) {
        f11130b = z;
        return z;
    }

    /* renamed from: c */
    public C3762u m11758c() {
        return this.f11135c;
    }

    /* renamed from: e */
    public String m11756e() {
        C3762u uVar = this.f11135c;
        return (uVar == null || QbSdk.f10779a) ? "system webview get nothing..." : uVar.m11538a();
    }

    /* renamed from: f */
    public boolean m11755f() {
        if (f11130b) {
            if (f11134k == null) {
                return false;
            }
            int i = m11752i();
            if (i == 0) {
                m11760b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f11133i) {
                    return false;
                }
                m11760b(i2);
            }
        }
        return f11130b;
    }

    /* renamed from: g */
    public boolean m11754g() {
        return this.f11138g;
    }

    /* renamed from: h */
    public boolean m11753h() {
        return QbSdk.useSoftWare();
    }
}
