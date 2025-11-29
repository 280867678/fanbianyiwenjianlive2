package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes2.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static m f7091a;

    /* renamed from: b  reason: collision with root package name */
    public static Context f7092b;

    public static m a(Context context) {
        if (f7091a == null) {
            synchronized (m.class) {
                if (f7091a == null) {
                    f7091a = new m();
                }
            }
        }
        f7092b = context.getApplicationContext();
        return f7091a;
    }

    private Properties e() {
        Throwable th;
        Properties properties;
        Exception e2;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                File a2 = a();
                properties = new Properties();
                if (a2 != null) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(a2));
                    } catch (Exception e3) {
                        e2 = e3;
                    }
                    try {
                        properties.load(bufferedInputStream);
                        bufferedInputStream2 = bufferedInputStream;
                    } catch (Exception e4) {
                        e2 = e4;
                        bufferedInputStream2 = bufferedInputStream;
                        e2.printStackTrace();
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        return properties;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                return properties;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e8) {
            e2 = e8;
            properties = null;
        }
    }

    public File a() {
        o.a();
        File file = new File(o.s(f7092b), "tbscoreinstall.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return file;
    }

    public void a(int i2) {
        a("dexopt_retry_num", i2);
    }

    public void a(int i2, int i3) {
        a("copy_core_ver", i2);
        a("copy_status", i3);
    }

    public void a(String str) {
        a("install_apk_path", str);
    }

    public void a(String str, int i2) {
        a(str, String.valueOf(i2));
    }

    public void a(String str, String str2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e2;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    Properties e3 = e();
                    if (e3 != null) {
                        e3.setProperty(str, str2);
                        File a2 = a();
                        if (a2 != null) {
                            fileOutputStream = new FileOutputStream(a2);
                            try {
                                e3.store(fileOutputStream, "update " + str + " and status!");
                                fileOutputStream2 = fileOutputStream;
                            } catch (Exception e4) {
                                e2 = e4;
                                fileOutputStream2 = fileOutputStream;
                                e2.printStackTrace();
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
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
            } catch (Exception e6) {
                e2 = e6;
            }
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }

    public int b() {
        return c("install_core_ver");
    }

    public int b(String str) {
        Properties e2 = e();
        if (e2 == null || e2.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e2.getProperty(str));
    }

    public void b(int i2) {
        a("unzip_retry_num", i2);
    }

    public void b(int i2, int i3) {
        a("tpatch_ver", i2);
        a("tpatch_status", i3);
    }

    public int c() {
        return b("install_status");
    }

    public int c(String str) {
        Properties e2 = e();
        if (e2 == null || e2.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e2.getProperty(str));
    }

    public void c(int i2) {
        a("incrupdate_status", i2);
    }

    public void c(int i2, int i3) {
        a("install_core_ver", i2);
        a("install_status", i3);
    }

    public int d() {
        return b("incrupdate_status");
    }

    public String d(String str) {
        Properties e2 = e();
        if (e2 == null || e2.getProperty(str) == null) {
            return null;
        }
        return e2.getProperty(str);
    }

    public void d(int i2) {
        a("unlzma_status", i2);
    }
}
