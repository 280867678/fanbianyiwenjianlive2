package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.info.C3888a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.y */
/* loaded from: classes.dex */
public final class C3972y {

    /* renamed from: a */
    public static boolean f18611a = true;

    /* renamed from: b */
    private static boolean f18612b = true;

    /* renamed from: c */
    private static SimpleDateFormat f18613c = null;

    /* renamed from: d */
    private static int f18614d = 30720;

    /* renamed from: e */
    private static StringBuilder f18615e = null;

    /* renamed from: f */
    private static StringBuilder f18616f = null;

    /* renamed from: g */
    private static boolean f18617g = false;

    /* renamed from: h */
    private static C3974a f18618h = null;

    /* renamed from: i */
    private static String f18619i = null;

    /* renamed from: j */
    private static String f18620j = null;

    /* renamed from: k */
    private static Context f18621k = null;

    /* renamed from: l */
    private static String f18622l = null;

    /* renamed from: m */
    private static boolean f18623m = false;

    /* renamed from: n */
    private static boolean f18624n = false;

    /* renamed from: o */
    private static ExecutorService f18625o;

    /* renamed from: p */
    private static int f18626p;

    /* renamed from: q */
    private static final Object f18627q = new Object();

    static {
        try {
            f18613c = new SimpleDateFormat("MM-dd HH:mm:ss");
        } catch (Throwable th) {
            C3971x.m5867b(th.getCause());
        }
    }

    /* renamed from: a */
    public static synchronized void m5861a(Context context) {
        synchronized (C3972y.class) {
            if (!f18623m && context != null && f18611a) {
                try {
                    f18625o = Executors.newSingleThreadExecutor();
                    f18616f = new StringBuilder(0);
                    f18615e = new StringBuilder(0);
                    f18621k = context;
                    C3888a a = C3888a.m6262a(context);
                    f18619i = a.f18102d;
                    a.getClass();
                    f18620j = "";
                    f18622l = f18621k.getFilesDir().getPath() + "/buglylog_" + f18619i + "_" + f18620j + ".txt";
                    f18626p = Process.myPid();
                } catch (Throwable unused) {
                }
                f18623m = true;
            }
        }
    }

    /* renamed from: a */
    public static void m5862a(int i) {
        synchronized (f18627q) {
            f18614d = i;
            if (i < 0) {
                f18614d = 0;
            } else if (i > 30720) {
                f18614d = 30720;
            }
        }
    }

    /* renamed from: a */
    public static void m5858a(String str, String str2, Throwable th) {
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            m5860a(str, str2, message + '\n' + C3975z.m5812b(th));
        }
    }

    /* renamed from: a */
    public static synchronized void m5860a(final String str, final String str2, final String str3) {
        synchronized (C3972y.class) {
            if (f18623m && f18611a) {
                try {
                    f18625o.execute(new Runnable() { // from class: com.tencent.bugly.proguard.y.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C3972y.m5855c(str, str2, str3);
                        }
                    });
                } catch (Exception e) {
                    C3971x.m5867b(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m5855c(String str, String str2, String str3) {
        synchronized (C3972y.class) {
            if (f18612b) {
                m5854d(str, str2, str3);
            } else {
                m5853e(str, str2, str3);
            }
        }
    }

    /* renamed from: d */
    private static synchronized void m5854d(String str, String str2, String str3) {
        synchronized (C3972y.class) {
            String a = m5859a(str, str2, str3, Process.myTid());
            synchronized (f18627q) {
                f18616f.append(a);
                if (f18616f.length() >= f18614d) {
                    f18616f = f18616f.delete(0, f18616f.indexOf("\u0001\r\n") + 1);
                }
            }
        }
    }

    /* renamed from: e */
    private static synchronized void m5853e(String str, String str2, String str3) {
        synchronized (C3972y.class) {
            String a = m5859a(str, str2, str3, Process.myTid());
            synchronized (f18627q) {
                try {
                    f18616f.append(a);
                } catch (Throwable unused) {
                }
                if (f18616f.length() > f18614d) {
                    if (!f18617g) {
                        f18617g = true;
                        if (f18618h == null) {
                            f18618h = new C3974a(f18622l);
                        } else if (f18618h.f18632b == null || f18618h.f18632b.length() + f18616f.length() > f18618h.f18635e) {
                            f18618h.m5852a();
                        }
                        if (f18618h.m5850a(f18616f.toString())) {
                            f18616f.setLength(0);
                            f18617g = false;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static String m5859a(String str, String str2, String str3, long j) {
        String str4;
        f18615e.setLength(0);
        if (str3.length() > 30720) {
            str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = f18613c;
        if (simpleDateFormat != null) {
            str4 = simpleDateFormat.format(date);
        } else {
            str4 = date.toString();
        }
        StringBuilder sb = f18615e;
        sb.append(str4);
        sb.append(" ");
        sb.append(f18626p);
        sb.append(" ");
        sb.append(j);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        sb.append(": ");
        sb.append(str3);
        sb.append("\u0001\r\n");
        return f18615e.toString();
    }

    /* renamed from: a */
    public static byte[] m5863a() {
        if (!f18612b) {
            return m5857b();
        }
        if (!f18611a) {
            return null;
        }
        return C3975z.m5832a((File) null, f18616f.toString(), "BuglyLog.txt");
    }

    /* renamed from: b */
    private static byte[] m5857b() {
        if (!f18611a) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        synchronized (f18627q) {
            if (f18618h != null && f18618h.f18631a && f18618h.f18632b != null && f18618h.f18632b.length() > 0) {
                sb.append(C3975z.m5834a(f18618h.f18632b, 30720, true));
            }
            if (f18616f != null && f18616f.length() > 0) {
                sb.append(f18616f.toString());
            }
        }
        return C3975z.m5832a((File) null, sb.toString(), "BuglyLog.txt");
    }

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.proguard.y$a */
    /* loaded from: classes.dex */
    public static class C3974a {

        /* renamed from: a */
        private boolean f18631a;

        /* renamed from: b */
        private File f18632b;

        /* renamed from: c */
        private String f18633c;

        /* renamed from: d */
        private long f18634d;

        /* renamed from: e */
        private long f18635e = 30720;

        public C3974a(String str) {
            if (str != null && !str.equals("")) {
                this.f18633c = str;
                this.f18631a = m5852a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m5852a() {
            try {
                this.f18632b = new File(this.f18633c);
                if (this.f18632b.exists() && !this.f18632b.delete()) {
                    this.f18631a = false;
                    return false;
                } else if (this.f18632b.createNewFile()) {
                    return true;
                } else {
                    this.f18631a = false;
                    return false;
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
                this.f18631a = false;
                return false;
            }
        }

        /* renamed from: a */
        public final boolean m5850a(String str) {
            Throwable th;
            byte[] bytes;
            if (!this.f18631a) {
                return false;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f18632b, true);
                try {
                    fileOutputStream2.write(str.getBytes("UTF-8"));
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    this.f18634d += bytes.length;
                    this.f18631a = true;
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        C3971x.m5870a(th);
                        this.f18631a = false;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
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
