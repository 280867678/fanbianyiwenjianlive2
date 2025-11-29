package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.m */
/* loaded from: classes2.dex */
public class C3739m {

    /* renamed from: a */
    public static C3739m f11194a;

    /* renamed from: b */
    public static Context f11195b;

    /* renamed from: a */
    public static C3739m m11694a(Context context) {
        if (f11194a == null) {
            synchronized (C3739m.class) {
                if (f11194a == null) {
                    f11194a = new C3739m();
                }
            }
        }
        f11195b = context.getApplicationContext();
        return f11194a;
    }

    /* renamed from: e */
    private Properties m11679e() {
        Throwable th;
        Properties properties;
        Exception e;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                File a = m11697a();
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
    public File m11697a() {
        C3741o.m11672a();
        File file = new File(C3741o.m11606s(f11195b), "tbscoreinstall.txt");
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
    public void m11696a(int i) {
        m11692a("dexopt_retry_num", i);
    }

    /* renamed from: a */
    public void m11695a(int i, int i2) {
        m11692a("copy_core_ver", i);
        m11692a("copy_status", i2);
    }

    /* renamed from: a */
    public void m11693a(String str) {
        m11691a("install_apk_path", str);
    }

    /* renamed from: a */
    public void m11692a(String str, int i) {
        m11691a(str, String.valueOf(i));
    }

    /* renamed from: a */
    public void m11691a(String str, String str2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    Properties e2 = m11679e();
                    if (e2 != null) {
                        e2.setProperty(str, str2);
                        File a = m11697a();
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
    public int m11690b() {
        return m11683c("install_core_ver");
    }

    /* renamed from: b */
    public int m11687b(String str) {
        Properties e = m11679e();
        if (e == null || e.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: b */
    public void m11689b(int i) {
        m11692a("unzip_retry_num", i);
    }

    /* renamed from: b */
    public void m11688b(int i, int i2) {
        m11692a("tpatch_ver", i);
        m11692a("tpatch_status", i2);
    }

    /* renamed from: c */
    public int m11686c() {
        return m11687b("install_status");
    }

    /* renamed from: c */
    public int m11683c(String str) {
        Properties e = m11679e();
        if (e == null || e.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* renamed from: c */
    public void m11685c(int i) {
        m11692a("incrupdate_status", i);
    }

    /* renamed from: c */
    public void m11684c(int i, int i2) {
        m11692a("install_core_ver", i);
        m11692a("install_status", i2);
    }

    /* renamed from: d */
    public int m11682d() {
        return m11687b("incrupdate_status");
    }

    /* renamed from: d */
    public String m11680d(String str) {
        Properties e = m11679e();
        if (e == null || e.getProperty(str) == null) {
            return null;
        }
        return e.getProperty(str);
    }

    /* renamed from: d */
    public void m11681d(int i) {
        m11692a("unlzma_status", i);
    }
}
