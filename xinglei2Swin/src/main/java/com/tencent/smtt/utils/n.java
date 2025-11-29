package com.tencent.smtt.utils;

import android.content.Context;
import com.tencent.smtt.sdk.QbSdk;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Properties;

public class n {
    private static n e;
    public boolean a = false;
    private Context b = null;
    private File c = null;
    private boolean d = false;
    private File f = null;

    private n(Context context) {
        this.b = context.getApplicationContext();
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
        File file = null;
        try {
            if (this.c == null) {
                this.c = new File(QbSdk.getTbsFolderDir(this.b), "core_private");
                if (this.c == null || !this.c.isDirectory()) {
                    return null;
                }
            }
            File file2 = new File(this.c, "debug.conf");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            file = file2;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return file;
    }

    public void a(boolean z) {
        this.d = z;
        c();
    }

    public synchronized void b() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream;
        try {
            if (this.f == null) {
                this.f = d();
            }
            if (this.f != null) {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("setting_forceUseSystemWebview", "");
                    if (!"".equals(property)) {
                        this.a = Boolean.parseBoolean(property);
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
                                e.printStackTrace();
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
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
            th.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
        }
    }

    public void c() {
        Throwable th;
        BufferedOutputStream bufferedOutputStream = null;
        BufferedInputStream bufferedInputStream;
        try {
            File d = d();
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
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(d));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.a));
                properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.d));
                OutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(d));
                try {
                    properties.store(bufferedOutputStream2, bufferedOutputStream);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e22) {
                        e22.printStackTrace();
                    }
                } catch (Throwable th2) {
                    OutputStream outputStream = bufferedOutputStream2;
                    th = th2;
                    bufferedOutputStream = outputStream;
                    try {
                        th.printStackTrace();
                        bufferedOutputStream.close();
                    } finally {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (Exception e222) {
                            e222.printStackTrace();
                        }
                    }
                }
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e2222) {
                    e2222.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
                bufferedOutputStream.close();
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = bufferedOutputStream;
            th.printStackTrace();
            bufferedOutputStream.close();
        }
    }
}
