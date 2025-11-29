package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.tencent.bugly.proguard.y */
/* loaded from: classes5.dex */
public final class C12297y {

    /* renamed from: a */
    public static boolean f41962a = true;

    /* renamed from: b */
    private static boolean f41963b = true;

    /* renamed from: c */
    private static SimpleDateFormat f41964c = null;

    /* renamed from: d */
    private static int f41965d = 30720;

    /* renamed from: e */
    private static StringBuilder f41966e;

    /* renamed from: f */
    private static StringBuilder f41967f;

    /* renamed from: g */
    private static boolean f41968g;

    /* renamed from: h */
    private static C12299a f41969h;

    /* renamed from: i */
    private static String f41970i;

    /* renamed from: j */
    private static String f41971j;

    /* renamed from: k */
    private static Context f41972k;

    /* renamed from: l */
    private static String f41973l;

    /* renamed from: m */
    private static boolean f41974m;

    /* renamed from: n */
    private static boolean f41975n;

    /* renamed from: o */
    private static ExecutorService f41976o;

    /* renamed from: p */
    private static int f41977p;

    /* renamed from: q */
    private static final Object f41978q = new Object();

    static {
        try {
            f41964c = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_8);
        } catch (Throwable th) {
            C12296x.m30572b(th.getCause());
        }
    }

    /* renamed from: a */
    public static synchronized void m30566a(Context context) {
        synchronized (C12297y.class) {
            if (!f41974m && context != null && f41962a) {
                try {
                    f41976o = Executors.newSingleThreadExecutor();
                    f41967f = new StringBuilder(0);
                    f41966e = new StringBuilder(0);
                    f41972k = context;
                    C12213a a = C12213a.m30993a(context);
                    f41970i = a.f41437d;
                    a.getClass();
                    f41971j = "";
                    f41973l = f41972k.getFilesDir().getPath() + "/buglylog_" + f41970i + AbstractC17582d.f55805a + f41971j + ".txt";
                    f41977p = Process.myPid();
                } catch (Throwable unused) {
                }
                f41974m = true;
            }
        }
    }

    /* renamed from: a */
    public static void m30567a(int i) {
        synchronized (f41978q) {
            f41965d = i;
            if (i < 0) {
                f41965d = 0;
            } else if (i > 30720) {
                f41965d = 30720;
            }
        }
    }

    /* renamed from: a */
    public static void m30563a(String str, String str2, Throwable th) {
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            m30565a(str, str2, message + '\n' + C12300z.m30513b(th));
        }
    }

    /* renamed from: a */
    public static synchronized void m30565a(final String str, final String str2, final String str3) {
        synchronized (C12297y.class) {
            if (f41974m && f41962a) {
                try {
                    f41976o.execute(new Runnable() { // from class: com.tencent.bugly.proguard.y.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C12297y.m30560c(str, str2, str3);
                        }
                    });
                } catch (Exception e) {
                    C12296x.m30572b(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m30560c(String str, String str2, String str3) {
        synchronized (C12297y.class) {
            if (f41963b) {
                m30559d(str, str2, str3);
            } else {
                m30558e(str, str2, str3);
            }
        }
    }

    /* renamed from: d */
    private static synchronized void m30559d(String str, String str2, String str3) {
        synchronized (C12297y.class) {
            String a = m30564a(str, str2, str3, Process.myTid());
            synchronized (f41978q) {
                f41967f.append(a);
                if (f41967f.length() >= f41965d) {
                    f41967f = f41967f.delete(0, f41967f.indexOf("\u0001\r\n") + 1);
                }
            }
        }
    }

    /* renamed from: e */
    private static synchronized void m30558e(String str, String str2, String str3) {
        synchronized (C12297y.class) {
            String a = m30564a(str, str2, str3, Process.myTid());
            synchronized (f41978q) {
                try {
                    f41967f.append(a);
                } catch (Throwable unused) {
                }
                if (f41967f.length() > f41965d) {
                    if (!f41968g) {
                        f41968g = true;
                        if (f41969h == null) {
                            f41969h = new C12299a(f41973l);
                        } else if (f41969h.f41983b == null || f41969h.f41983b.length() + f41967f.length() > f41969h.f41986e) {
                            f41969h.m30557a();
                        }
                        if (f41969h.m30555a(f41967f.toString())) {
                            f41967f.setLength(0);
                            f41968g = false;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m30564a(String str, String str2, String str3, long j) {
        String str4;
        f41966e.setLength(0);
        if (str3.length() > 30720) {
            str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = f41964c;
        if (simpleDateFormat != null) {
            str4 = simpleDateFormat.format(date);
        } else {
            str4 = date.toString();
        }
        StringBuilder sb = f41966e;
        sb.append(str4);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(f41977p);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(j);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(str);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(str2);
        sb.append(": ");
        sb.append(str3);
        sb.append("\u0001\r\n");
        return f41966e.toString();
    }

    /* renamed from: a */
    public static byte[] m30568a() {
        if (!f41963b) {
            return m30562b();
        }
        if (!f41962a) {
            return null;
        }
        return C12300z.m30536a((File) null, f41967f.toString(), "BuglyLog.txt");
    }

    /* renamed from: b */
    private static byte[] m30562b() {
        if (!f41962a) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        synchronized (f41978q) {
            if (f41969h != null && f41969h.f41982a && f41969h.f41983b != null && f41969h.f41983b.length() > 0) {
                sb.append(C12300z.m30538a(f41969h.f41983b, 30720, true));
            }
            if (f41967f != null && f41967f.length() > 0) {
                sb.append(f41967f.toString());
            }
        }
        return C12300z.m30536a((File) null, sb.toString(), "BuglyLog.txt");
    }

    /* renamed from: com.tencent.bugly.proguard.y$a */
    /* loaded from: classes5.dex */
    public static class C12299a {

        /* renamed from: a */
        private boolean f41982a;

        /* renamed from: b */
        private File f41983b;

        /* renamed from: c */
        private String f41984c;

        /* renamed from: d */
        private long f41985d;

        /* renamed from: e */
        private long f41986e = 30720;

        public C12299a(String str) {
            if (str != null && !str.equals("")) {
                this.f41984c = str;
                this.f41982a = m30557a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m30557a() {
            try {
                this.f41983b = new File(this.f41984c);
                if (this.f41983b.exists() && !this.f41983b.delete()) {
                    this.f41982a = false;
                    return false;
                } else if (this.f41983b.createNewFile()) {
                    return true;
                } else {
                    this.f41982a = false;
                    return false;
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
                this.f41982a = false;
                return false;
            }
        }

        /* renamed from: a */
        public final boolean m30555a(String str) {
            Throwable th;
            byte[] bytes;
            if (!this.f41982a) {
                return false;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f41983b, true);
                try {
                    fileOutputStream2.write(str.getBytes("UTF-8"));
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    this.f41985d += bytes.length;
                    this.f41982a = true;
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        C12296x.m30575a(th);
                        this.f41982a = false;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        FileOutputStream fileOutputStream3 = fileOutputStream;
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}
