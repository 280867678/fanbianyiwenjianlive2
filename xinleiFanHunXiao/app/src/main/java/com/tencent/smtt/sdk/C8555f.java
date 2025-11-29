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
/* loaded from: classes12.dex */
public class C8555f {

    /* renamed from: a */
    static int f3726a = 0;

    /* renamed from: b */
    static boolean f3727b = false;

    /* renamed from: e */
    private static C8555f f3728e = null;

    /* renamed from: h */
    private static int f3729h = 0;

    /* renamed from: i */
    private static int f3730i = 3;

    /* renamed from: k */
    private static String f3731k;

    /* renamed from: c */
    private C8594u f3732c = null;

    /* renamed from: d */
    private C8594u f3733d = null;

    /* renamed from: f */
    private boolean f3734f = false;

    /* renamed from: g */
    private boolean f3735g = false;

    /* renamed from: j */
    private File f3736j = null;

    private C8555f() {
    }

    /* renamed from: a */
    public static C8555f m949a(boolean z) {
        if (f3728e == null && z) {
            synchronized (C8555f.class) {
                if (f3728e == null) {
                    f3728e = new C8555f();
                }
            }
        }
        return f3728e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m952a(int i) {
        f3729h = i;
    }

    /* renamed from: b */
    private void m947b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f3731k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f3736j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m944d() {
        return f3729h;
    }

    /* renamed from: i */
    private int m939i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f3736j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f3731k, "1")).intValue();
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
    public C8594u m953a() {
        if (this.f3734f) {
            return this.f3732c;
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
    public synchronized void m951a(android.content.Context r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8555f.m951a(android.content.Context, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m950a(String str) {
        f3731k = str;
    }

    /* renamed from: b */
    public boolean m948b() {
        return this.f3734f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m946b(boolean z) {
        f3727b = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C8594u m945c() {
        return this.f3732c;
    }

    /* renamed from: e */
    public String m943e() {
        C8594u uVar = this.f3732c;
        return (uVar == null || QbSdk.f3376a) ? "system webview get nothing..." : uVar.m725a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m942f() {
        if (f3727b) {
            if (f3731k == null) {
                return false;
            }
            int i = m939i();
            if (i == 0) {
                m947b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f3730i) {
                    return false;
                }
                m947b(i2);
            }
        }
        return f3727b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m941g() {
        return this.f3735g;
    }

    /* renamed from: h */
    public boolean m940h() {
        return QbSdk.useSoftWare();
    }
}
