package com.tencent.smtt.sdk;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static int f7049a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f7050b = false;

    /* renamed from: e  reason: collision with root package name */
    public static f f7051e = null;

    /* renamed from: h  reason: collision with root package name */
    public static int f7052h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static int f7053i = 3;
    public static String k;

    /* renamed from: c  reason: collision with root package name */
    public u f7054c = null;

    /* renamed from: d  reason: collision with root package name */
    public u f7055d = null;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7056f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7057g = false;
    public File j = null;

    public static f a(boolean z) {
        if (f7051e == null && z) {
            synchronized (f.class) {
                if (f7051e == null) {
                    f7051e = new f();
                }
            }
        }
        return f7051e;
    }

    public static void a(int i2) {
        f7052h = i2;
    }

    private void b(int i2) {
        String valueOf = String.valueOf(i2);
        Properties properties = new Properties();
        properties.setProperty(k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.j, "count.prop")), (String) null);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    public static int d() {
        return f7052h;
    }

    private int i() {
        Throwable th;
        Exception e2;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(k, "1")).intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return intValue;
                } catch (Exception e4) {
                    e2 = e4;
                    bufferedInputStream = bufferedInputStream2;
                    e2.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e7) {
            e2 = e7;
        }
    }

    public u a() {
        if (this.f7056f) {
            return this.f7054c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: all -> 0x016e, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(android.content.Context r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.f.a(android.content.Context, boolean, boolean):void");
    }

    public void a(String str) {
        k = str;
    }

    public boolean b() {
        return this.f7056f;
    }

    public boolean b(boolean z) {
        f7050b = z;
        return z;
    }

    public u c() {
        return this.f7054c;
    }

    public String e() {
        u uVar = this.f7054c;
        return (uVar == null || QbSdk.f6754a) ? "system webview get nothing..." : uVar.a();
    }

    public boolean f() {
        if (f7050b) {
            if (k == null) {
                return false;
            }
            int i2 = i();
            if (i2 == 0) {
                b(1);
            } else {
                int i3 = i2 + 1;
                if (i3 > f7053i) {
                    return false;
                }
                b(i3);
            }
        }
        return f7050b;
    }

    public boolean g() {
        return this.f7057g;
    }

    public boolean h() {
        return QbSdk.useSoftWare();
    }
}
