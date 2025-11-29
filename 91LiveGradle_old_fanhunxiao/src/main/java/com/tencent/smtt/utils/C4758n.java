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
public class C4758n {

    /* renamed from: e */
    private static C4758n f2872e;

    /* renamed from: a */
    public boolean f2873a = false;

    /* renamed from: b */
    private Context f2874b = null;

    /* renamed from: c */
    private File f2875c = null;

    /* renamed from: d */
    private boolean f2876d = false;

    /* renamed from: f */
    private File f2877f = null;

    private C4758n(Context context) {
        this.f2874b = context.getApplicationContext();
        mo52645b();
    }

    /* renamed from: a */
    public static synchronized C4758n m3114a() {
        C4758n nVar;
        synchronized (C4758n.class) {
            nVar = f2872e;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C4758n m3115a(Context context) {
        C4758n nVar;
        synchronized (C4758n.class) {
            if (f2872e == null) {
                f2872e = new C4758n(context);
            }
            nVar = f2872e;
        }
        return nVar;
    }

    /* renamed from: d */
    private File m3116d() {
        try {
            if (this.f2875c == null) {
                this.f2875c = new File(QbSdk.getTbsFolderDir(this.f2874b), "core_private");
                if (this.f2875c == null || !this.f2875c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f2875c, "debug.conf");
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
    public void mo52644a(boolean z) {
        this.f2876d = z;
        mo52646c();
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0051 A[SYNTHETIC, Splitter:B:26:0x0051] */
    /* renamed from: b */
    public synchronized void mo52645b() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        try {
            if (this.f2877f == null) {
                this.f2877f = m3116d();
            }
            if (this.f2877f != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f2877f));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("setting_forceUseSystemWebview", "");
                    if (!"".equals(property)) {
                        this.f2873a = Boolean.parseBoolean(property);
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    } catch (Throwable th3) {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            }
            return;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
            th.printStackTrace();
            if (bufferedInputStream != null) {
            }
        }
        e.printStackTrace();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.io.BufferedOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: c */
    public void mo52646c() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedOutputStream bufferedOutputStream = 0;
        bufferedOutputStream = 0;
        try {
            File d = m3116d();
            if (d == null) {
                try {
                    bufferedOutputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    bufferedOutputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(d));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f2873a));
                    properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.f2876d));
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(d));
                    try {
                        properties.store(bufferedOutputStream2, (String) null);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            th.printStackTrace();
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                            bufferedOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                bufferedInputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                            try {
                                bufferedOutputStream.close();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th.printStackTrace();
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            th.printStackTrace();
            bufferedInputStream.close();
            bufferedOutputStream.close();
        }
    }
}
