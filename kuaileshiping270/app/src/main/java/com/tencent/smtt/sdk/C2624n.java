package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.n */
/* loaded from: classes4.dex */
public class C2624n {

    /* renamed from: a */
    public static C2624n f1765a;

    /* renamed from: b */
    public static Context f1766b;

    /* renamed from: a */
    public static C2624n m586a(Context context) {
        if (f1765a == null) {
            synchronized (C2624n.class) {
                if (f1765a == null) {
                    f1765a = new C2624n();
                }
            }
        }
        f1766b = context.getApplicationContext();
        return f1765a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Properties m571e() {
        /*
            r5 = this;
            r0 = 0
            java.io.File r1 = r5.m589a()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L32
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L32
            r2.<init>()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L32
            if (r1 == 0) goto L22
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L2d
            r3.<init>(r1)     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L2d
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L2d
            r1.<init>(r3)     // Catch: java.lang.Exception -> L1d java.lang.Throwable -> L2d
            r2.load(r1)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L44
            r0 = r1
            goto L22
        L1b:
            r0 = move-exception
            goto L36
        L1d:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L36
        L22:
            if (r0 == 0) goto L2c
            r0.close()     // Catch: java.io.IOException -> L28
            goto L2c
        L28:
            r0 = move-exception
            r0.printStackTrace()
        L2c:
            return r2
        L2d:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L45
        L32:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L36:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L43
            r1.close()     // Catch: java.io.IOException -> L3f
            goto L43
        L3f:
            r0 = move-exception
            r0.printStackTrace()
        L43:
            return r2
        L44:
            r0 = move-exception
        L45:
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.io.IOException -> L4b
            goto L4f
        L4b:
            r1 = move-exception
            r1.printStackTrace()
        L4f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2624n.m571e():java.util.Properties");
    }

    /* renamed from: a */
    public File m589a() {
        C2626p.m563a();
        File file = new File(C2626p.m495t(f1766b), "tbscoreinstall.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return file;
    }

    /* renamed from: a */
    public void m588a(int i) {
        m584a("dexopt_retry_num", i);
    }

    /* renamed from: a */
    public void m587a(int i, int i2) {
        m584a("copy_core_ver", i);
        m584a("copy_status", i2);
    }

    /* renamed from: a */
    public void m585a(String str) {
        m583a("install_apk_path", str);
    }

    /* renamed from: a */
    public void m584a(String str, int i) {
        m583a(str, String.valueOf(i));
    }

    /* renamed from: a */
    public void m583a(String str, String str2) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    Properties e2 = m571e();
                    if (e2 != null) {
                        e2.setProperty(str, str2);
                        File a = m589a();
                        if (a != null) {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(a);
                            try {
                                e2.store(fileOutputStream2, "update " + str + " and status!");
                                fileOutputStream = fileOutputStream2;
                            } catch (Exception e3) {
                                e = e3;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e5) {
                e = e5;
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: b */
    public int m582b() {
        return m575c("install_core_ver");
    }

    /* renamed from: b */
    public int m579b(String str) {
        Properties e = m571e();
        if (e == null || e.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: b */
    public void m581b(int i) {
        m584a("unzip_retry_num", i);
    }

    /* renamed from: b */
    public void m580b(int i, int i2) {
        m584a("tpatch_ver", i);
        m584a("tpatch_status", i2);
    }

    /* renamed from: c */
    public int m578c() {
        return m579b("install_status");
    }

    /* renamed from: c */
    public int m575c(String str) {
        Properties e = m571e();
        if (e == null || e.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: c */
    public void m577c(int i) {
        m584a("incrupdate_status", i);
    }

    /* renamed from: c */
    public void m576c(int i, int i2) {
        m584a("install_core_ver", i);
        m584a("install_status", i2);
    }

    /* renamed from: d */
    public int m574d() {
        return m579b("incrupdate_status");
    }

    /* renamed from: d */
    public String m572d(String str) {
        Properties e = m571e();
        if (e == null || e.getProperty(str) == null) {
            return null;
        }
        return e.getProperty(str);
    }

    /* renamed from: d */
    public void m573d(int i) {
        m584a("unlzma_status", i);
    }
}
