package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/* renamed from: com.tencent.smtt.utils.n */
/* loaded from: classes2.dex */
public class C3821n {

    /* renamed from: e */
    public static C3821n f11527e;

    /* renamed from: b */
    public Context f11529b;

    /* renamed from: c */
    public File f11530c = null;

    /* renamed from: a */
    public boolean f11528a = false;

    /* renamed from: d */
    public boolean f11531d = false;

    /* renamed from: f */
    public File f11532f = null;

    public C3821n(Context context) {
        this.f11529b = null;
        this.f11529b = context.getApplicationContext();
        m11203b();
    }

    /* renamed from: a */
    public static synchronized C3821n m11206a() {
        C3821n nVar;
        synchronized (C3821n.class) {
            nVar = f11527e;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C3821n m11205a(Context context) {
        C3821n nVar;
        synchronized (C3821n.class) {
            if (f11527e == null) {
                f11527e = new C3821n(context);
            }
            nVar = f11527e;
        }
        return nVar;
    }

    /* renamed from: d */
    private File m11201d() {
        try {
            if (this.f11530c == null) {
                this.f11530c = new File(QbSdk.getTbsFolderDir(this.f11529b), "core_private");
                if (this.f11530c == null || !this.f11530c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f11530c, "debug.conf");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m11204a(boolean z) {
        this.f11531d = z;
        m11202c();
    }

    /* renamed from: b */
    public synchronized void m11203b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f11532f == null) {
                this.f11532f = m11201d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f11532f != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f11532f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f11528a = Boolean.parseBoolean(property);
                }
            } catch (Throwable th3) {
                th = th3;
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
                bufferedInputStream.close();
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Properties] */
    /* JADX WARN: Unknown variable types count: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0072 -> B:31:0x0075). Please submit an issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11202c() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                File d = m11201d();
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
                        ?? properties = new Properties();
                        properties.load(bufferedInputStream);
                        properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f11528a));
                        properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.f11531d));
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(d));
                        try {
                            properties.store(bufferedOutputStream, null);
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            r0 = bufferedOutputStream;
                            try {
                                th.printStackTrace();
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                                r0.close();
                            } catch (Throwable th3) {
                                try {
                                    bufferedInputStream.close();
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                                try {
                                    r0.close();
                                } catch (Exception e6) {
                                    e6.printStackTrace();
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
            }
        } catch (Exception e7) {
            while (true) {
                e7.printStackTrace();
                return;
            }
        }
    }
}
