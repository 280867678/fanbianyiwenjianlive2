package com.tencent.smtt.sdk;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.f */
/* loaded from: classes3.dex */
public class C13199f {

    /* renamed from: a */
    static int f46181a = 0;

    /* renamed from: b */
    static boolean f46182b = false;

    /* renamed from: e */
    private static C13199f f46183e = null;

    /* renamed from: h */
    private static int f46184h = 0;

    /* renamed from: i */
    private static int f46185i = 3;

    /* renamed from: k */
    private static String f46186k;

    /* renamed from: c */
    private C13238u f46187c = null;

    /* renamed from: d */
    private C13238u f46188d = null;

    /* renamed from: f */
    private boolean f46189f = false;

    /* renamed from: g */
    private boolean f46190g = false;

    /* renamed from: j */
    private File f46191j = null;

    private C13199f() {
    }

    /* renamed from: a */
    public static C13199f m27023a(boolean z) {
        if (f46183e == null && z) {
            synchronized (C13199f.class) {
                if (f46183e == null) {
                    f46183e = new C13199f();
                }
            }
        }
        return f46183e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27026a(int i) {
        f46184h = i;
    }

    /* renamed from: b */
    private void m27021b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f46186k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f46191j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m27018d() {
        return f46184h;
    }

    /* renamed from: i */
    private int m27013i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f46191j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f46186k, "1")).intValue();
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
    public C13238u m27027a() {
        if (this.f46189f) {
            return this.f46187c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: Throwable -> 0x016e, TryCatch #1 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[Catch: Throwable -> 0x016e, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m27025a(android.content.Context r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13199f.m27025a(android.content.Context, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27024a(String str) {
        f46186k = str;
    }

    /* renamed from: b */
    public boolean m27022b() {
        return this.f46189f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m27020b(boolean z) {
        f46182b = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C13238u m27019c() {
        return this.f46187c;
    }

    /* renamed from: e */
    public String m27017e() {
        return (this.f46187c == null || QbSdk.f45831a) ? "system webview get nothing..." : this.f46187c.m26799a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m27016f() {
        if (f46182b) {
            if (f46186k == null) {
                return false;
            }
            int i = m27013i();
            if (i == 0) {
                m27021b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f46185i) {
                    return false;
                }
                m27021b(i2);
            }
        }
        return f46182b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m27015g() {
        return this.f46190g;
    }

    /* renamed from: h */
    public boolean m27014h() {
        return QbSdk.useSoftWare();
    }
}
