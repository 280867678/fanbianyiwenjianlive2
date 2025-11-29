package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.m */
public class C4676m {

    /* renamed from: a */
    private static C4676m f2539a;

    /* renamed from: b */
    private static Context f2540b;

    private C4676m() {
    }

    /* renamed from: a */
    static C4676m m2608a(Context context) {
        if (f2539a == null) {
            synchronized (C4676m.class) {
                if (f2539a == null) {
                    f2539a = new C4676m();
                }
            }
        }
        f2540b = context.getApplicationContext();
        return f2539a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x003b A[SYNTHETIC, Splitter:B:26:0x003b] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0046 A[SYNTHETIC, Splitter:B:32:0x0046] */
    /* renamed from: e */
    private Properties m2609e() {
        Throwable th;
        Properties properties;
        Exception e;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            File a = mo52335a();
            properties = new Properties();
            if (a != null) {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(a));
                } catch (Exception e2) {
                    e = e2;
                    try {
                        e.printStackTrace();
                        if (bufferedInputStream2 != null) {
                        }
                        return properties;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                try {
                    properties.load(bufferedInputStream);
                    bufferedInputStream2 = bufferedInputStream;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream2 = bufferedInputStream;
                    e.printStackTrace();
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return properties;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedInputStream2 != null) {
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
        } catch (Exception e7) {
            e = e7;
            properties = null;
            e.printStackTrace();
            if (bufferedInputStream2 != null) {
            }
            return properties;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public File mo52335a() {
        C4678o.m2633a();
        File file = new File(C4678o.m2656s(f2540b), "tbscoreinstall.txt");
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

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52336a(int i) {
        mo52339a("dexopt_retry_num", i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52337a(int i, int i2) {
        mo52339a("copy_core_ver", i);
        mo52339a("copy_status", i2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52338a(String str) {
        mo52340a("install_apk_path", str);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52339a(String str, int i) {
        mo52340a(str, String.valueOf(i));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0051 A[SYNTHETIC, Splitter:B:26:0x0051] */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    public void mo52340a(String str, String str2) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream = null;
        try {
            Properties e2 = m2609e();
            if (e2 != null) {
                e2.setProperty(str, str2);
                File a = mo52335a();
                if (a != null) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(a);
                    try {
                        e2.store(fileOutputStream2, "update " + str + " and status!");
                        fileOutputStream = fileOutputStream2;
                    } catch (Exception e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        try {
                            e.printStackTrace();
                            if (fileOutputStream == null) {
                                fileOutputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileOutputStream2 != null) {
                        }
                        throw th;
                    }
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
        } catch (Exception e6) {
            e = e6;
            e.printStackTrace();
            if (fileOutputStream == null) {
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo52341b() {
        return mo52346c("install_core_ver");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo52342b(String str) {
        Properties e = m2609e();
        if (e == null || e.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo52343b(int i) {
        mo52339a("unzip_retry_num", i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo52344b(int i, int i2) {
        mo52339a("tpatch_ver", i);
        mo52339a("tpatch_status", i2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo52345c() {
        return mo52342b("install_status");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo52346c(String str) {
        Properties e = m2609e();
        if (e == null || e.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(e.getProperty(str));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo52347c(int i) {
        mo52339a("incrupdate_status", i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo52348c(int i, int i2) {
        mo52339a("install_core_ver", i);
        mo52339a("install_status", i2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo52349d() {
        return mo52342b("incrupdate_status");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public String mo52350d(String str) {
        Properties e = m2609e();
        if (e == null || e.getProperty(str) == null) {
            return null;
        }
        return e.getProperty(str);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo52351d(int i) {
        mo52339a("unlzma_status", i);
    }
}
