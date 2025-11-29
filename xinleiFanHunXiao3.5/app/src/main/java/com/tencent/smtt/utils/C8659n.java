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
/* loaded from: classes9.dex */
public class C8659n {

    /* renamed from: e */
    private static C8659n f4122e;

    /* renamed from: b */
    private Context f4124b;

    /* renamed from: c */
    private File f4125c = null;

    /* renamed from: a */
    public boolean f4123a = false;

    /* renamed from: d */
    private boolean f4126d = false;

    /* renamed from: f */
    private File f4127f = null;

    private C8659n(Context context) {
        this.f4124b = null;
        this.f4124b = context.getApplicationContext();
        m263b();
    }

    /* renamed from: a */
    public static synchronized C8659n m266a() {
        C8659n nVar;
        synchronized (C8659n.class) {
            nVar = f4122e;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C8659n m265a(Context context) {
        C8659n nVar;
        synchronized (C8659n.class) {
            if (f4122e == null) {
                f4122e = new C8659n(context);
            }
            nVar = f4122e;
        }
        return nVar;
    }

    /* renamed from: d */
    private File m261d() {
        try {
            if (this.f4125c == null) {
                this.f4125c = new File(QbSdk.getTbsFolderDir(this.f4124b), "core_private");
                if (this.f4125c == null || !this.f4125c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.f4125c, "debug.conf");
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
    public void m264a(boolean z) {
        this.f4126d = z;
        m262c();
    }

    /* renamed from: b */
    public synchronized void m263b() {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            if (this.f4127f == null) {
                this.f4127f = m261d();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (this.f4127f != null) {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f4127f));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                String property = properties.getProperty("setting_forceUseSystemWebview", "");
                if (!"".equals(property)) {
                    this.f4123a = Boolean.parseBoolean(property);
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
    public void m262c() {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                File d = m261d();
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
                        properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f4123a));
                        properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.f4126d));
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
