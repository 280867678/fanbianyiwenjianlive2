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
/* loaded from: classes12.dex */
public class C8653n {

    /* renamed from: e */
    private static C8653n f4124e;

    /* renamed from: b */
    private Context f4126b;

    /* renamed from: c */
    private File f4127c = null;

    /* renamed from: a */
    public boolean f4125a = false;

    /* renamed from: d */
    private boolean f4128d = false;

    /* renamed from: f */
    private File f4129f = null;

    private C8653n(Context context) {
        this.f4126b = null;
        this.f4126b = context.getApplicationContext();
        m390b();
    }

    /* renamed from: a */
    public static synchronized C8653n m393a() {
        C8653n nVar;
        synchronized (C8653n.class) {
            nVar = f4124e;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C8653n m392a(Context context) {
        C8653n nVar;
        synchronized (C8653n.class) {
            if (f4124e == null) {
                f4124e = new C8653n(context);
            }
            nVar = f4124e;
        }
        return nVar;
    }

    /* renamed from: d */
    private File m388d() {
        try {
            if (this.f4127c == null) {
                this.f4127c = new File(QbSdk.getTbsFolderDir(this.f4126b), "core_private");
                if (this.f4127c == null || !this.f4127c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f4127c, "debug.conf");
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
    public void m391a(boolean z) {
        this.f4128d = z;
        m389c();
    }

    /* renamed from: b */
    public synchronized void m390b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f4129f == null) {
                this.f4129f = m388d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f4129f != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f4129f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f4125a = Boolean.parseBoolean(property);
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0072 -> B:31:0x0075). Please submit an issue!!! */
    /* renamed from: c */
    public void m389c() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                File d = m388d();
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
                        properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f4125a));
                        properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.f4128d));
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
