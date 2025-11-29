package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.k */
/* loaded from: classes2.dex */
public class C4826k {

    /* renamed from: a */
    public static C4826k f33556a;

    /* renamed from: b */
    public static Context f33557b;

    /* renamed from: a */
    public static C4826k m7971a(Context context) {
        if (f33556a == null) {
            synchronized (C4826k.class) {
                if (f33556a == null) {
                    f33556a = new C4826k();
                }
            }
        }
        f33557b = context.getApplicationContext();
        return f33556a;
    }

    /* renamed from: e */
    private Properties m7956e() {
        Throwable th;
        Properties properties;
        Exception e;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                File a = m7974a();
                properties = new Properties();
                if (a != null) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                    } catch (Exception e2) {
                        e = e2;
                    }
                    try {
                        properties.load(bufferedInputStream);
                        bufferedInputStream2 = bufferedInputStream;
                    } catch (Exception e3) {
                        e = e3;
                        bufferedInputStream2 = bufferedInputStream;
                        e.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        return properties;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                return properties;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e7) {
            e = e7;
            properties = null;
        }
    }

    /* renamed from: a */
    public File m7974a() {
        C4828m.m7949a();
        File file = new File(C4828m.m7883s(f33557b), "tbscoreinstall.txt");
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
    public void m7973a(int i) {
        m7969a("dexopt_retry_num", i);
    }

    /* renamed from: a */
    public void m7972a(int i, int i2) {
        m7969a("copy_core_ver", i);
        m7969a("copy_status", i2);
    }

    /* renamed from: a */
    public void m7970a(String str) {
        m7968a("install_apk_path", str);
    }

    /* renamed from: a */
    public void m7969a(String str, int i) {
        m7968a(str, String.valueOf(i));
    }

    /* renamed from: a */
    public void m7968a(String str, String str2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    Properties e2 = m7956e();
                    if (e2 != null) {
                        e2.setProperty(str, str2);
                        File a = m7974a();
                        if (a != null) {
                            fileOutputStream = new FileOutputStream(a);
                            try {
                                e2.store(fileOutputStream, "update " + str + " and status!");
                                fileOutputStream2 = fileOutputStream;
                            } catch (Exception e3) {
                                e = e3;
                                fileOutputStream2 = fileOutputStream;
                                e.printStackTrace();
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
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
                    fileOutputStream = null;
                }
            } catch (Exception e5) {
                e = e5;
            }
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: b */
    public int m7967b() {
        return m7960c("install_core_ver");
    }

    /* renamed from: b */
    public int m7964b(String str) {
        Properties e = m7956e();
        if (e == null || e.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: b */
    public void m7966b(int i) {
        m7969a("unzip_retry_num", i);
    }

    /* renamed from: b */
    public void m7965b(int i, int i2) {
        m7969a("tpatch_ver", i);
        m7969a("tpatch_status", i2);
    }

    /* renamed from: c */
    public int m7963c() {
        return m7964b("install_status");
    }

    /* renamed from: c */
    public int m7960c(String str) {
        Properties e = m7956e();
        if (e == null || e.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: c */
    public void m7962c(int i) {
        m7969a("incrupdate_status", i);
    }

    /* renamed from: c */
    public void m7961c(int i, int i2) {
        m7969a("install_core_ver", i);
        m7969a("install_status", i2);
    }

    /* renamed from: d */
    public int m7959d() {
        return m7964b("incrupdate_status");
    }

    /* renamed from: d */
    public String m7957d(String str) {
        Properties e = m7956e();
        if (e == null || e.getProperty(str) == null) {
            return null;
        }
        return e.getProperty(str);
    }

    /* renamed from: d */
    public void m7958d(int i) {
        m7969a("unlzma_status", i);
    }
}
