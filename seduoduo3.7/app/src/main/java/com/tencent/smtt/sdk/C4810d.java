package com.tencent.smtt.sdk;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes2.dex */
public class C4810d {

    /* renamed from: a */
    public static int f33492a = 0;

    /* renamed from: b */
    public static boolean f33493b = false;

    /* renamed from: e */
    public static C4810d f33494e = null;

    /* renamed from: h */
    public static int f33495h = 0;

    /* renamed from: i */
    public static int f33496i = 3;

    /* renamed from: k */
    public static String f33497k;

    /* renamed from: c */
    public C4844s f33498c = null;

    /* renamed from: d */
    public C4844s f33499d = null;

    /* renamed from: f */
    public boolean f33500f = false;

    /* renamed from: g */
    public boolean f33501g = false;

    /* renamed from: j */
    public File f33502j = null;

    /* renamed from: a */
    public static C4810d m8036a(boolean z) {
        if (f33494e == null && z) {
            synchronized (C4810d.class) {
                if (f33494e == null) {
                    f33494e = new C4810d();
                }
            }
        }
        return f33494e;
    }

    /* renamed from: a */
    public static void m8039a(int i) {
        f33495h = i;
    }

    /* renamed from: b */
    private void m8034b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f33497k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f33502j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m8031d() {
        return f33495h;
    }

    /* renamed from: i */
    private int m8026i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f33502j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f33497k, "1")).intValue();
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
    public C4844s m8040a() {
        if (this.f33500f) {
            return this.f33498c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: Throwable -> 0x016e, TryCatch #1 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:76:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[Catch: Throwable -> 0x016e, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:76:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m8038a(android.content.Context r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4810d.m8038a(android.content.Context, boolean, boolean):void");
    }

    /* renamed from: a */
    public void m8037a(String str) {
        f33497k = str;
    }

    /* renamed from: b */
    public boolean m8035b() {
        return this.f33500f;
    }

    /* renamed from: b */
    public boolean m8033b(boolean z) {
        f33493b = z;
        return z;
    }

    /* renamed from: c */
    public C4844s m8032c() {
        return this.f33498c;
    }

    /* renamed from: e */
    public String m8030e() {
        C4844s sVar = this.f33498c;
        return (sVar == null || QbSdk.f33194a) ? "system webview get nothing..." : sVar.m7840a();
    }

    /* renamed from: f */
    public boolean m8029f() {
        if (f33493b) {
            if (f33497k == null) {
                return false;
            }
            int i = m8026i();
            if (i == 0) {
                m8034b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f33496i) {
                    return false;
                }
                m8034b(i2);
            }
        }
        return f33493b;
    }

    /* renamed from: g */
    public boolean m8028g() {
        return this.f33501g;
    }

    /* renamed from: h */
    public boolean m8027h() {
        return QbSdk.useSoftWare();
    }
}
