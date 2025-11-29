package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.exoplayer2.C6240h;
import com.tencent.bugly.C12198b;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.tencent.bugly.proguard.u */
/* loaded from: classes5.dex */
public final class C12289u {

    /* renamed from: b */
    private static C12289u f41907b;

    /* renamed from: a */
    public boolean f41908a;

    /* renamed from: d */
    private final Context f41910d;

    /* renamed from: f */
    private long f41912f;

    /* renamed from: g */
    private long f41913g;

    /* renamed from: k */
    private String f41917k;

    /* renamed from: e */
    private Map<Integer, Long> f41911e = new HashMap();

    /* renamed from: h */
    private LinkedBlockingQueue<Runnable> f41914h = new LinkedBlockingQueue<>();

    /* renamed from: i */
    private LinkedBlockingQueue<Runnable> f41915i = new LinkedBlockingQueue<>();

    /* renamed from: j */
    private final Object f41916j = new Object();

    /* renamed from: l */
    private byte[] f41918l = null;

    /* renamed from: m */
    private long f41919m = 0;

    /* renamed from: n */
    private byte[] f41920n = null;

    /* renamed from: o */
    private long f41921o = 0;

    /* renamed from: p */
    private String f41922p = null;

    /* renamed from: q */
    private long f41923q = 0;

    /* renamed from: r */
    private final Object f41924r = new Object();

    /* renamed from: s */
    private boolean f41925s = false;

    /* renamed from: t */
    private final Object f41926t = new Object();

    /* renamed from: u */
    private int f41927u = 0;

    /* renamed from: c */
    private final C12283p f41909c = C12283p.m30661a();

    /* renamed from: b */
    static /* synthetic */ int m30599b(C12289u uVar) {
        int i = uVar.f41927u - 1;
        uVar.f41927u = i;
        return i;
    }

    private C12289u(Context context) {
        this.f41917k = null;
        this.f41908a = true;
        this.f41910d = context;
        try {
            Class.forName("android.util.Base64");
        } catch (ClassNotFoundException unused) {
            C12296x.m30576a("[UploadManager] Error: Can not find Base64 class, will not use stronger security way to upload", new Object[0]);
            this.f41908a = false;
        }
        if (this.f41908a) {
            this.f41917k = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDP9x32s5pPtZBXzJBz2GWM/sbTvVO2+RvW0PH01IdaBxc/fB6fbHZocC9T3nl1+J5eAFjIRVuV8vHDky7Qo82Mnh0PVvcZIEQvMMVKU8dsMQopxgsOs2gkSHJwgWdinKNS8CmWobo6pFwPUW11lMv714jAUZRq2GBOqiO2vQI6iwIDAQAB";
        }
    }

    /* renamed from: a */
    public static synchronized C12289u m30613a(Context context) {
        C12289u uVar;
        synchronized (C12289u.class) {
            if (f41907b == null) {
                f41907b = new C12289u(context);
            }
            uVar = f41907b;
        }
        return uVar;
    }

    /* renamed from: a */
    public static synchronized C12289u m30621a() {
        C12289u uVar;
        synchronized (C12289u.class) {
            uVar = f41907b;
        }
        return uVar;
    }

    /* renamed from: a */
    public final void m30617a(int i, C12260ap apVar, String str, String str2, AbstractC12288t tVar, long j, boolean z) {
        try {
            m30605a(new RunnableC12293v(this.f41910d, i, apVar.f41765g, C12244a.m30781a((Object) apVar), str, str2, tVar, this.f41908a, z), true, true, j);
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m30619a(int i, int i2, byte[] bArr, String str, String str2, AbstractC12288t tVar, int i3, int i4, boolean z, Map<String, String> map) {
        try {
            m30605a(new RunnableC12293v(this.f41910d, i, i2, bArr, str, str2, tVar, this.f41908a, i3, i4, false, map), z, false, 0L);
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m30616a(int i, C12260ap apVar, String str, String str2, AbstractC12288t tVar, boolean z) {
        m30619a(i, apVar.f41765g, C12244a.m30781a((Object) apVar), str, str2, tVar, 0, 0, z, null);
    }

    /* renamed from: a */
    public final long m30603a(boolean z) {
        long j;
        long b = C12300z.m30521b();
        int i = z ? 5 : 3;
        List<C12286r> a = this.f41909c.m30660a(i);
        if (a == null || a.size() <= 0) {
            j = z ? this.f41913g : this.f41912f;
        } else {
            j = 0;
            try {
                C12286r rVar = a.get(0);
                if (rVar.f41901e >= b) {
                    j = C12300z.m30505c(rVar.f41903g);
                    if (i == 3) {
                        this.f41912f = j;
                    } else {
                        this.f41913g = j;
                    }
                    a.remove(rVar);
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
            if (a.size() > 0) {
                this.f41909c.m30639a(a);
            }
        }
        C12296x.m30571c("[UploadManager] Local network consume: %d KB", Long.valueOf(j / 1024));
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final synchronized void m30614a(long j, boolean z) {
        int i = z ? 5 : 3;
        C12286r rVar = new C12286r();
        rVar.f41898b = i;
        rVar.f41901e = C12300z.m30521b();
        rVar.f41899c = "";
        rVar.f41900d = "";
        rVar.f41903g = C12300z.m30508c(j);
        this.f41909c.m30637b(i);
        this.f41909c.m30645a(rVar);
        if (z) {
            this.f41913g = j;
        } else {
            this.f41912f = j;
        }
        C12296x.m30571c("[UploadManager] Network total consume: %d KB", Long.valueOf(j / 1024));
    }

    /* renamed from: a */
    public final synchronized void m30618a(int i, long j) {
        if (i >= 0) {
            this.f41911e.put(Integer.valueOf(i), Long.valueOf(j));
            C12286r rVar = new C12286r();
            rVar.f41898b = i;
            rVar.f41901e = j;
            rVar.f41899c = "";
            rVar.f41900d = "";
            rVar.f41903g = new byte[0];
            this.f41909c.m30637b(i);
            this.f41909c.m30645a(rVar);
            C12296x.m30571c("[UploadManager] Uploading(ID:%d) time: %s", Integer.valueOf(i), C12300z.m30547a(j));
            return;
        }
        C12296x.m30569e("[UploadManager] Unknown uploading ID: %d", Integer.valueOf(i));
    }

    /* renamed from: a */
    public final synchronized long m30620a(int i) {
        long j = 0;
        if (i >= 0) {
            Long l = this.f41911e.get(Integer.valueOf(i));
            if (l != null) {
                return l.longValue();
            }
            List<C12286r> a = this.f41909c.m30660a(i);
            if (a != null && a.size() > 0) {
                if (a.size() > 1) {
                    for (C12286r rVar : a) {
                        if (rVar.f41901e > j) {
                            j = rVar.f41901e;
                        }
                    }
                    this.f41909c.m30637b(i);
                } else {
                    j = a.get(0).f41901e;
                }
            }
        } else {
            C12296x.m30569e("[UploadManager] Unknown upload ID: %d", Integer.valueOf(i));
        }
        return j;
    }

    /* renamed from: b */
    public final boolean m30600b(int i) {
        if (C12198b.f41323c) {
            C12296x.m30571c("Uploading frequency will not be checked if SDK is in debug mode.", new Object[0]);
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - m30620a(i);
        C12296x.m30571c("[UploadManager] Time interval is %d seconds since last uploading(ID: %d).", Long.valueOf(currentTimeMillis / 1000), Integer.valueOf(i));
        if (currentTimeMillis >= 30000) {
            return true;
        }
        C12296x.m30576a("[UploadManager] Data only be uploaded once in %d seconds.", 30L);
        return false;
    }

    /* renamed from: c */
    private static boolean m30596c() {
        C12296x.m30571c("[UploadManager] Drop security info of database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            C12283p a = C12283p.m30661a();
            if (a != null) {
                return a.m30656a(555, "security_info", (AbstractC12282o) null, true);
            }
            C12296x.m30570d("[UploadManager] Failed to get Database", new Object[0]);
            return false;
        } catch (Throwable th) {
            C12296x.m30575a(th);
            return false;
        }
    }

    /* renamed from: d */
    private boolean m30593d() {
        C12296x.m30571c("[UploadManager] Record security info to database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            C12283p a = C12283p.m30661a();
            if (a == null) {
                C12296x.m30570d("[UploadManager] Failed to get database", new Object[0]);
                return false;
            }
            StringBuilder sb = new StringBuilder();
            if (this.f41920n != null) {
                sb.append(Base64.encodeToString(this.f41920n, 0));
                sb.append("#");
                if (this.f41921o != 0) {
                    sb.append(Long.toString(this.f41921o));
                } else {
                    sb.append(Constants.f8361n);
                }
                sb.append("#");
                if (this.f41922p != null) {
                    sb.append(this.f41922p);
                } else {
                    sb.append(Constants.f8361n);
                }
                sb.append("#");
                if (this.f41923q != 0) {
                    sb.append(Long.toString(this.f41923q));
                } else {
                    sb.append(Constants.f8361n);
                }
                a.m30654a(555, "security_info", sb.toString().getBytes(), (AbstractC12282o) null, true);
                return true;
            }
            C12296x.m30571c("[UploadManager] AES key is null, will not record", new Object[0]);
            return false;
        } catch (Throwable th) {
            C12296x.m30575a(th);
            m30596c();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m30591e() {
        boolean z;
        C12296x.m30571c("[UploadManager] Load security info from database (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            C12283p a = C12283p.m30661a();
            if (a == null) {
                C12296x.m30570d("[UploadManager] Failed to get database", new Object[0]);
                return false;
            }
            Map<String, byte[]> a2 = a.m30658a(555, (AbstractC12282o) null, true);
            if (a2 != null && a2.containsKey("security_info")) {
                String str = new String(a2.get("security_info"));
                String[] split = str.split("#");
                if (split.length == 4) {
                    if (!split[0].isEmpty() && !split[0].equals(Constants.f8361n)) {
                        this.f41920n = Base64.decode(split[0], 0);
                    }
                    z = false;
                    if (0 == 0 && !split[1].isEmpty() && !split[1].equals(Constants.f8361n)) {
                        this.f41921o = Long.parseLong(split[1]);
                    }
                    if (0 == 0 && !split[2].isEmpty() && !split[2].equals(Constants.f8361n)) {
                        this.f41922p = split[2];
                    }
                    if (0 == 0 && !split[3].isEmpty() && !split[3].equals(Constants.f8361n)) {
                        this.f41923q = Long.parseLong(split[3]);
                    }
                } else {
                    C12296x.m30576a("SecurityInfo = %s, Strings.length = %d", str, Integer.valueOf(split.length));
                    z = true;
                }
                if (z) {
                    m30596c();
                }
            }
            return true;
        } catch (Throwable th) {
            C12296x.m30575a(th);
            return false;
        }
    }

    /* renamed from: b */
    protected final boolean m30601b() {
        if (this.f41922p == null || this.f41923q == 0) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() + this.f41919m;
        long j = this.f41923q;
        if (j >= currentTimeMillis) {
            return true;
        }
        C12296x.m30571c("[UploadManager] Session ID expired time from server is: %d(%s), but now is: %d(%s)", Long.valueOf(j), new Date(this.f41923q).toString(), Long.valueOf(currentTimeMillis), new Date(currentTimeMillis).toString());
        return false;
    }

    /* renamed from: b */
    public final void m30598b(boolean z) {
        synchronized (this.f41924r) {
            C12296x.m30571c("[UploadManager] Clear security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            this.f41920n = null;
            this.f41922p = null;
            this.f41923q = 0L;
        }
        if (z) {
            m30596c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #3 {, blocks: (B:8:0x001c, B:11:0x0049, B:12:0x0050, B:17:0x0059, B:19:0x005d, B:22:0x0062, B:27:0x006c, B:30:0x008d, B:33:0x0093, B:36:0x00b4, B:37:0x00b7, B:29:0x0076, B:35:0x009d), top: B:74:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #3 {, blocks: (B:8:0x001c, B:11:0x0049, B:12:0x0050, B:17:0x0059, B:19:0x005d, B:22:0x0062, B:27:0x006c, B:30:0x008d, B:33:0x0093, B:36:0x00b4, B:37:0x00b7, B:29:0x0076, B:35:0x009d), top: B:74:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m30595c(int r13) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12289u.m30595c(int):void");
    }

    /* renamed from: a */
    private boolean m30606a(Runnable runnable, boolean z) {
        if (runnable == null) {
            C12296x.m30576a("[UploadManager] Upload task should not be null", new Object[0]);
            return false;
        }
        try {
            C12296x.m30571c("[UploadManager] Add upload task to queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            synchronized (this.f41916j) {
                if (z) {
                    this.f41914h.put(runnable);
                } else {
                    this.f41915i.put(runnable);
                }
            }
            return true;
        } catch (Throwable th) {
            C12296x.m30569e("[UploadManager] Failed to add upload task to queue: %s", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30607a(Runnable runnable, long j) {
        if (runnable == null) {
            C12296x.m30570d("[UploadManager] Upload task should not be null", new Object[0]);
            return;
        }
        C12296x.m30571c("[UploadManager] Execute synchronized upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        Thread a = C12300z.m30533a(runnable, "BUGLY_SYNC_UPLOAD");
        if (a == null) {
            C12296x.m30569e("[UploadManager] Failed to start a thread to execute synchronized upload task, add it to queue.", new Object[0]);
            m30606a(runnable, true);
            return;
        }
        try {
            a.join(j);
        } catch (Throwable th) {
            C12296x.m30569e("[UploadManager] Failed to join upload synchronized task with message: %s. Add it to queue.", th.getMessage());
            m30606a(runnable, true);
            m30595c(0);
        }
    }

    /* renamed from: a */
    private void m30605a(Runnable runnable, boolean z, boolean z2, long j) {
        if (runnable == null) {
            C12296x.m30570d("[UploadManager] Upload task should not be null", new Object[0]);
        }
        C12296x.m30571c("[UploadManager] Add upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (this.f41922p != null) {
            if (m30601b()) {
                C12296x.m30571c("[UploadManager] Sucessfully got session ID, try to execute upload task now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                if (z2) {
                    m30607a(runnable, j);
                    return;
                }
                m30606a(runnable, z);
                m30595c(0);
                return;
            }
            C12296x.m30576a("[UploadManager] Session ID is expired, drop it (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            m30598b(false);
        }
        synchronized (this.f41926t) {
            if (this.f41925s) {
                m30606a(runnable, z);
                return;
            }
            this.f41925s = true;
            C12296x.m30571c("[UploadManager] Initialize security context now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            if (z2) {
                m30607a(new RunnableC12292a(this.f41910d, runnable, j), 0L);
                return;
            }
            m30606a(runnable, z);
            RunnableC12292a aVar = new RunnableC12292a(this.f41910d);
            C12296x.m30576a("[UploadManager] Create and start a new thread to execute a task of initializing security context: %s", "BUGLY_ASYNC_UPLOAD");
            if (C12300z.m30533a(aVar, "BUGLY_ASYNC_UPLOAD") == null) {
                C12296x.m30570d("[UploadManager] Failed to start a thread to execute task of initializing security context, try to post it into thread pool.", new Object[0]);
                C12294w a = C12294w.m30584a();
                if (a != null) {
                    a.m30583a(aVar);
                    return;
                }
                C12296x.m30569e("[UploadManager] Asynchronous thread pool is unavailable now, try next time.", new Object[0]);
                synchronized (this.f41926t) {
                    this.f41925s = false;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m30615a(int i, C12261aq aqVar) {
        if (this.f41908a) {
            boolean z = true;
            if (i == 2) {
                C12296x.m30571c("[UploadManager] Session ID is invalid, will clear security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                m30598b(true);
            } else {
                synchronized (this.f41926t) {
                    if (this.f41925s) {
                        if (aqVar != null) {
                            C12296x.m30571c("[UploadManager] Record security context (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                            try {
                                Map<String, String> map = aqVar.f41791g;
                                if (map != null && map.containsKey("S1") && map.containsKey("S2")) {
                                    this.f41919m = aqVar.f41789e - System.currentTimeMillis();
                                    C12296x.m30571c("[UploadManager] Time lag of server is: %d", Long.valueOf(this.f41919m));
                                    this.f41922p = map.get("S1");
                                    C12296x.m30571c("[UploadManager] Session ID from server is: %s", this.f41922p);
                                    if (this.f41922p.length() > 0) {
                                        try {
                                            this.f41923q = Long.parseLong(map.get("S2"));
                                            C12296x.m30571c("[UploadManager] Session expired time from server is: %d(%s)", Long.valueOf(this.f41923q), new Date(this.f41923q).toString());
                                            if (this.f41923q < 1000) {
                                                C12296x.m30570d("[UploadManager] Session expired time from server is less than 1 second, will set to default value", new Object[0]);
                                                this.f41923q = 259200000L;
                                            }
                                        } catch (NumberFormatException unused) {
                                            C12296x.m30570d("[UploadManager] Session expired time is invalid, will set to default value", new Object[0]);
                                            this.f41923q = 259200000L;
                                        }
                                        if (m30593d()) {
                                            z = false;
                                        } else {
                                            C12296x.m30571c("[UploadManager] Failed to record database", new Object[0]);
                                        }
                                        m30595c(0);
                                    } else {
                                        C12296x.m30571c("[UploadManager] Session ID from server is invalid, try next time", new Object[0]);
                                    }
                                }
                            } catch (Throwable th) {
                                C12296x.m30575a(th);
                            }
                            if (z) {
                                m30598b(false);
                            }
                        } else {
                            C12296x.m30571c("[UploadManager] Fail to init security context and clear local info (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                            m30598b(false);
                        }
                    } else {
                        return;
                    }
                }
            }
            synchronized (this.f41926t) {
                if (this.f41925s) {
                    this.f41925s = false;
                    C12300z.m30518b(this.f41910d, "security_info");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.proguard.u$a */
    /* loaded from: classes5.dex */
    public class RunnableC12292a implements Runnable {

        /* renamed from: a */
        private final Context f41932a;

        /* renamed from: b */
        private final Runnable f41933b;

        /* renamed from: c */
        private final long f41934c;

        public RunnableC12292a(Context context) {
            this.f41932a = context;
            this.f41933b = null;
            this.f41934c = 0L;
        }

        public RunnableC12292a(Context context, Runnable runnable, long j) {
            this.f41932a = context;
            this.f41933b = runnable;
            this.f41934c = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!C12300z.m30543a(this.f41932a, "security_info", 30000L)) {
                C12296x.m30571c("[UploadManager] Sleep %d try to lock security file again (pid=%d | tid=%d)", 5000, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                C12300z.m30519b((long) C6240h.f19327a);
                if (C12300z.m30533a(this, "BUGLY_ASYNC_UPLOAD") == null) {
                    C12296x.m30570d("[UploadManager] Failed to start a thread to execute task of initializing security context, try to post it into thread pool.", new Object[0]);
                    C12294w a = C12294w.m30584a();
                    if (a != null) {
                        a.m30583a(this);
                    } else {
                        C12296x.m30569e("[UploadManager] Asynchronous thread pool is unavailable now, try next time.", new Object[0]);
                    }
                }
            } else {
                if (!C12289u.this.m30591e()) {
                    C12296x.m30570d("[UploadManager] Failed to load security info from database", new Object[0]);
                    C12289u.this.m30598b(false);
                }
                if (C12289u.this.f41922p != null) {
                    if (C12289u.this.m30601b()) {
                        C12296x.m30571c("[UploadManager] Sucessfully got session ID, try to execute upload tasks now (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                        Runnable runnable = this.f41933b;
                        if (runnable != null) {
                            C12289u.this.m30607a(runnable, this.f41934c);
                        }
                        C12289u.this.m30595c(0);
                        C12300z.m30518b(this.f41932a, "security_info");
                        synchronized (C12289u.this.f41926t) {
                            C12289u.this.f41925s = false;
                        }
                        return;
                    }
                    C12296x.m30576a("[UploadManager] Session ID is expired, drop it.", new Object[0]);
                    C12289u.this.m30598b(true);
                }
                byte[] a2 = C12300z.m30550a(128);
                if (a2 == null || (a2.length << 3) != 128) {
                    C12296x.m30570d("[UploadManager] Failed to create AES key (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                    C12289u.this.m30598b(false);
                    C12300z.m30518b(this.f41932a, "security_info");
                    synchronized (C12289u.this.f41926t) {
                        C12289u.this.f41925s = false;
                    }
                    return;
                }
                C12289u.this.f41920n = a2;
                C12296x.m30571c("[UploadManager] Execute one upload task for requesting session ID (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                Runnable runnable2 = this.f41933b;
                if (runnable2 != null) {
                    C12289u.this.m30607a(runnable2, this.f41934c);
                } else {
                    C12289u.this.m30595c(1);
                }
            }
        }
    }

    /* renamed from: a */
    public final byte[] m30602a(byte[] bArr) {
        byte[] bArr2 = this.f41920n;
        if (bArr2 != null && (bArr2.length << 3) == 128) {
            return C12300z.m30548a(1, bArr, bArr2);
        }
        C12296x.m30570d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    /* renamed from: b */
    public final byte[] m30597b(byte[] bArr) {
        byte[] bArr2 = this.f41920n;
        if (bArr2 != null && (bArr2.length << 3) == 128) {
            return C12300z.m30548a(2, bArr, bArr2);
        }
        C12296x.m30570d("[UploadManager] AES key is invalid (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        return null;
    }

    /* renamed from: a */
    public final boolean m30604a(Map<String, String> map) {
        if (map == null) {
            return false;
        }
        C12296x.m30571c("[UploadManager] Integrate security to HTTP headers (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        String str = this.f41922p;
        if (str != null) {
            map.put("secureSessionId", str);
            return true;
        }
        byte[] bArr = this.f41920n;
        if (bArr == null || (bArr.length << 3) != 128) {
            C12296x.m30570d("[UploadManager] AES key is invalid", new Object[0]);
            return false;
        }
        if (this.f41918l == null) {
            this.f41918l = Base64.decode(this.f41917k, 0);
            if (this.f41918l == null) {
                C12296x.m30570d("[UploadManager] Failed to decode RSA public key", new Object[0]);
                return false;
            }
        }
        byte[] b = C12300z.m30520b(1, this.f41920n, this.f41918l);
        if (b == null) {
            C12296x.m30570d("[UploadManager] Failed to encrypt AES key", new Object[0]);
            return false;
        }
        String encodeToString = Base64.encodeToString(b, 0);
        if (TextUtils.isEmpty(encodeToString)) {
            C12296x.m30569e("[UploadManager] Failed to encode AES key", new Object[0]);
            return false;
        }
        map.put("raKey", encodeToString);
        return true;
    }
}
