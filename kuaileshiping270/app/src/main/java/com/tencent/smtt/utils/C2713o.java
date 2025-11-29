package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes4.dex */
public class C2713o {

    /* renamed from: e */
    public static C2713o f2123e;

    /* renamed from: b */
    public Context f2125b;

    /* renamed from: c */
    public File f2126c = null;

    /* renamed from: a */
    public boolean f2124a = false;

    /* renamed from: d */
    public boolean f2127d = false;

    /* renamed from: f */
    public File f2128f = null;

    public C2713o(Context context) {
        this.f2125b = null;
        this.f2125b = context.getApplicationContext();
        m65b();
    }

    /* renamed from: a */
    public static synchronized C2713o m68a() {
        C2713o oVar;
        synchronized (C2713o.class) {
            oVar = f2123e;
        }
        return oVar;
    }

    /* renamed from: a */
    public static synchronized C2713o m67a(Context context) {
        C2713o oVar;
        synchronized (C2713o.class) {
            if (f2123e == null) {
                f2123e = new C2713o(context);
            }
            oVar = f2123e;
        }
        return oVar;
    }

    /* renamed from: d */
    private File m63d() {
        try {
            if (this.f2126c == null) {
                File file = new File(QbSdk.getTbsFolderDir(this.f2125b), "core_private");
                this.f2126c = file;
                if (file == null || !file.isDirectory()) {
                    return null;
                }
            }
            File file2 = new File(this.f2126c, "debug.conf");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m66a(boolean z) {
        this.f2127d = z;
        m64c();
    }

    /* renamed from: b */
    public synchronized void m65b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f2128f == null) {
                this.f2128f = m63d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f2128f != null) {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(this.f2128f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f2124a = Boolean.parseBoolean(property);
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
            }
            try {
                bufferedInputStream2.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0074 -> B:31:0x0077). Please submit an issue!!! */
    /* renamed from: c */
    public void m64c() {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        ?? r0 = 0;
        try {
            try {
                File d = m63d();
                if (d == null) {
                    try {
                        r0.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        r0.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(d));
                    try {
                        Properties properties = new Properties();
                        properties.load(bufferedInputStream);
                        properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f2124a));
                        properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.f2127d));
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(d));
                        try {
                            properties.store(bufferedOutputStream, (String) null);
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                                bufferedOutputStream.close();
                            } catch (Throwable th3) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                                try {
                                    bufferedOutputStream.close();
                                } catch (Exception e6) {
                                    e6.printStackTrace();
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                bufferedOutputStream = null;
            }
        } catch (Exception e7) {
            while (true) {
                e7.printStackTrace();
                return;
            }
        }
    }
}
