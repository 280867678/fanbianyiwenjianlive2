package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/* loaded from: classes3.dex */
public class n {
    private static n e;

    /* renamed from: b  reason: collision with root package name */
    private Context f1957b;
    private File c = null;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1956a = false;
    private boolean d = false;
    private File f = null;

    private n(Context context) {
        this.f1957b = null;
        this.f1957b = context.getApplicationContext();
        b();
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            nVar = e;
        }
        return nVar;
    }

    public static synchronized n a(Context context) {
        n nVar;
        synchronized (n.class) {
            if (e == null) {
                e = new n(context);
            }
            nVar = e;
        }
        return nVar;
    }

    private File d() {
        try {
            if (this.c == null) {
                this.c = new File(QbSdk.getTbsFolderDir(this.f1957b), "core_private");
                if (this.c == null || !this.c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.c, "debug.conf");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void a(boolean z) {
        this.d = z;
        c();
    }

    public synchronized void b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f == null) {
                this.f = d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f1956a = Boolean.parseBoolean(property);
                }
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
            }
            try {
                bufferedInputStream.close();
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0074 -> B:31:0x0077). Please submit an issue!!! */
    public void c() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Properties properties;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = 0;
        bufferedOutputStream2 = 0;
        try {
            try {
                File d = d();
                if (d == null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        bufferedOutputStream2.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(d));
                    try {
                        properties = new Properties();
                        properties.load(bufferedInputStream);
                        properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f1956a));
                        properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.d));
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(d));
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        properties.store(bufferedOutputStream, (String) null);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        bufferedOutputStream.close();
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream2 = bufferedOutputStream;
                        try {
                            th.printStackTrace();
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                            bufferedOutputStream2.close();
                        } catch (Throwable th4) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                            try {
                                bufferedOutputStream2.close();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
            }
        } catch (Exception e8) {
            while (true) {
                e8.printStackTrace();
                return;
            }
        }
    }
}
