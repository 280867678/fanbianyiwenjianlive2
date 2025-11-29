package com.kwai.filedownloader.e;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final int f3886a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3887b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final boolean g;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final e f3888a = new e((byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d A[Catch: all -> 0x01cb, TryCatch #7 {all -> 0x01cb, blocks: (B:55:0x0033, B:58:0x003a, B:61:0x003e, B:64:0x0042, B:67:0x0046, B:70:0x004a, B:74:0x0079, B:76:0x007d, B:78:0x0081, B:80:0x0089), top: B:54:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0089 A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #7 {all -> 0x01cb, blocks: (B:55:0x0033, B:58:0x003a, B:61:0x003e, B:64:0x0042, B:67:0x0046, B:70:0x004a, B:74:0x0079, B:76:0x007d, B:78:0x0081, B:80:0x0089), top: B:54:0x0033 }] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private e() {
        InputStream inputStream;
        InputStream inputStream2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Object obj;
        int i;
        Object obj2;
        long j;
        Object obj3;
        long j2;
        int i2;
        ?? r4;
        if (c.a() != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Properties properties = new Properties();
            try {
                inputStream2 = c.a().getAssets().open("filedownloader.properties");
                if (inputStream2 != null) {
                    try {
                        try {
                            properties.load(inputStream2);
                            str = properties.getProperty("http.lenient");
                        } catch (IOException e) {
                            e = e;
                            str = null;
                            str2 = null;
                            str3 = null;
                            str4 = null;
                            str5 = null;
                            if (e instanceof FileNotFoundException) {
                                e.printStackTrace();
                            } else if (d.f3885a) {
                                d.c(e.class, "not found filedownloader.properties", new Object[0]);
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                        try {
                            str2 = properties.getProperty("download.min-progress-step");
                        } catch (IOException e2) {
                            e = e2;
                            str2 = null;
                            str3 = null;
                            str4 = null;
                            str5 = null;
                            if (e instanceof FileNotFoundException) {
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                        try {
                            str3 = properties.getProperty("download.min-progress-time");
                        } catch (IOException e3) {
                            e = e3;
                            str3 = null;
                            str4 = null;
                            str5 = null;
                            if (e instanceof FileNotFoundException) {
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                        try {
                            str4 = properties.getProperty("download.max-network-thread-count");
                        } catch (IOException e4) {
                            e = e4;
                            str4 = null;
                            str5 = null;
                            if (e instanceof FileNotFoundException) {
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                        try {
                            str5 = properties.getProperty("file.non-pre-allocation");
                        } catch (IOException e5) {
                            e = e5;
                            str5 = null;
                            if (e instanceof FileNotFoundException) {
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                        try {
                            str8 = properties.getProperty("broadcast.completed");
                            str6 = str;
                        } catch (IOException e6) {
                            e = e6;
                            if (e instanceof FileNotFoundException) {
                            }
                            com.kwad.sdk.crash.utils.b.a(inputStream2);
                            str6 = str;
                            str7 = str5;
                            str8 = null;
                            if (str6 == null) {
                            }
                            this.d = true;
                            if (str2 != null) {
                            }
                            if (str3 != null) {
                            }
                            this.f3887b = j2;
                            if (str4 != null) {
                            }
                            if (str7 == null) {
                            }
                            if (str8 == null) {
                            }
                            if (!d.f3885a) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        com.kwad.sdk.crash.utils.b.a(inputStream);
                        throw th;
                    }
                } else {
                    str8 = null;
                    str6 = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                com.kwad.sdk.crash.utils.b.a(inputStream2);
                str7 = str5;
            } catch (IOException e7) {
                e = e7;
                inputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
            if (str6 == null) {
                obj = "download.max-network-thread-count";
                i = 0;
                this.c = false;
            } else if (!str6.equals("true") && !str6.equals("false")) {
                throw new IllegalStateException(f.a("the value of '%s' must be '%s' or '%s'", "http.lenient", "true", "false"));
            } else {
                obj = "download.max-network-thread-count";
                i = 0;
                this.c = str6.equals("true");
            }
            this.d = true;
            if (str2 != null) {
                this.f3886a = Math.max(i, Integer.valueOf(str2).intValue());
            } else {
                this.f3886a = 65536;
            }
            if (str3 != null) {
                obj2 = "download.min-progress-time";
                j = currentTimeMillis;
                obj3 = "http.lenient";
                j2 = Math.max(0L, Long.valueOf(str3).longValue());
            } else {
                obj2 = "download.min-progress-time";
                j = currentTimeMillis;
                obj3 = "http.lenient";
                j2 = 2000;
            }
            this.f3887b = j2;
            if (str4 != null) {
                this.e = a(Integer.valueOf(str4).intValue());
                i2 = 3;
            } else {
                i2 = 3;
                this.e = 3;
            }
            if (str7 == null) {
                r4 = 0;
                this.f = false;
            } else if (!str7.equals("true") && !str7.equals("false")) {
                Object[] objArr = new Object[i2];
                objArr[0] = "file.non-pre-allocation";
                objArr[1] = "true";
                objArr[2] = "false";
                throw new IllegalStateException(f.a("the value of '%s' must be '%s' or '%s'", objArr));
            } else {
                r4 = 0;
                this.f = str7.equals("true");
            }
            if (str8 == null) {
                this.g = r4;
            } else if (!str8.equals("true") && !str8.equals("false")) {
                Object[] objArr2 = new Object[3];
                objArr2[r4] = "broadcast.completed";
                objArr2[1] = "true";
                objArr2[2] = "false";
                throw new IllegalStateException(f.a("the value of '%s' must be '%s' or '%s'", objArr2));
            } else {
                this.g = str8.equals("true");
            }
            if (!d.f3885a) {
                return;
            }
            Object[] objArr3 = new Object[11];
            Long valueOf = Long.valueOf(System.currentTimeMillis() - j);
            char c = r4 == true ? 1 : 0;
            char c2 = r4 == true ? 1 : 0;
            objArr3[c] = valueOf;
            objArr3[1] = obj3;
            objArr3[2] = Boolean.valueOf(this.c);
            objArr3[3] = "process.non-separate";
            objArr3[4] = true;
            objArr3[5] = "download.min-progress-step";
            objArr3[6] = Integer.valueOf(this.f3886a);
            objArr3[7] = obj2;
            objArr3[8] = Long.valueOf(this.f3887b);
            objArr3[9] = obj;
            objArr3[10] = Integer.valueOf(this.e);
            d.b(e.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d", objArr3);
            return;
        }
        throw new IllegalStateException("Please invoke the 'FileDownloader#setup' before using FileDownloader. If you want to register some components on FileDownloader please invoke the 'FileDownloader#setupOnApplicationOnCreate' on the 'Application#onCreate' first.");
    }

    /* synthetic */ e(byte b2) {
        this();
    }

    public static int a(int i) {
        if (i > 12) {
            d.d(e.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i), 12, 12);
            return 12;
        } else if (i > 0) {
            return i;
        } else {
            d.d(e.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i), 1, 1);
            return 1;
        }
    }

    public static e a() {
        return a.f3888a;
    }
}
