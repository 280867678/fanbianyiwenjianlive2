package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.C3874b;
import com.tencent.imsdk.BaseConstants;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.u */
/* loaded from: classes.dex */
public final class C3965u {

    /* renamed from: a */
    private static C3965u f18572a;

    /* renamed from: c */
    private final Context f18574c;

    /* renamed from: e */
    private long f18576e;

    /* renamed from: f */
    private long f18577f;

    /* renamed from: d */
    private Map<Integer, Long> f18575d = new HashMap();

    /* renamed from: g */
    private LinkedBlockingQueue<Runnable> f18578g = new LinkedBlockingQueue<>();

    /* renamed from: h */
    private LinkedBlockingQueue<Runnable> f18579h = new LinkedBlockingQueue<>();

    /* renamed from: i */
    private final Object f18580i = new Object();

    /* renamed from: j */
    private int f18581j = 0;

    /* renamed from: b */
    private final C3958p f18573b = C3958p.m5937a();

    /* renamed from: b */
    static /* synthetic */ int m5886b(C3965u uVar) {
        int i = uVar.f18581j - 1;
        uVar.f18581j = i;
        return i;
    }

    private C3965u(Context context) {
        this.f18574c = context;
    }

    /* renamed from: a */
    public static synchronized C3965u m5892a(Context context) {
        C3965u uVar;
        synchronized (C3965u.class) {
            if (f18572a == null) {
                f18572a = new C3965u(context);
            }
            uVar = f18572a;
        }
        return uVar;
    }

    /* renamed from: a */
    public static synchronized C3965u m5898a() {
        C3965u uVar;
        synchronized (C3965u.class) {
            uVar = f18572a;
        }
        return uVar;
    }

    /* renamed from: a */
    public final void m5895a(int i, C3935am amVar, String str, String str2, AbstractC3964t tVar, long j, boolean z) {
        Throwable th;
        try {
            try {
                m5889a(new RunnableC3968v(this.f18574c, i, amVar.f18430g, C3922a.m6054a((Object) amVar), str, str2, tVar, true, z), true, true, j);
            } catch (Throwable th2) {
                th = th2;
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final void m5894a(int i, C3935am amVar, String str, String str2, AbstractC3964t tVar, boolean z) {
        Throwable th;
        try {
            try {
                m5889a(new RunnableC3968v(this.f18574c, i, amVar.f18430g, C3922a.m6054a((Object) amVar), str, str2, tVar, 0, 0, false, null), z, false, 0L);
            } catch (Throwable th2) {
                th = th2;
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final long m5888a(boolean z) {
        long j;
        long b = C3975z.m5819b();
        int i = z ? 5 : 3;
        List<C3961r> a = this.f18573b.m5936a(i);
        if (a == null || a.size() <= 0) {
            j = z ? this.f18577f : this.f18576e;
        } else {
            j = 0;
            try {
                C3961r rVar = a.get(0);
                if (rVar.f18566e >= b) {
                    j = C3975z.m5811b(rVar.f18568g);
                    if (i == 3) {
                        this.f18576e = j;
                    } else {
                        this.f18577f = j;
                    }
                    a.remove(rVar);
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
            if (a.size() > 0) {
                this.f18573b.m5916a(a);
            }
        }
        C3971x.m5866c("[UploadManager] Local network consume: %d KB", Long.valueOf(j / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final synchronized void m5893a(long j, boolean z) {
        int i = z ? 5 : 3;
        C3961r rVar = new C3961r();
        rVar.f18563b = i;
        rVar.f18566e = C3975z.m5819b();
        rVar.f18564c = "";
        rVar.f18565d = "";
        rVar.f18568g = C3975z.m5809c(j);
        this.f18573b.m5914b(i);
        this.f18573b.m5922a(rVar);
        if (z) {
            this.f18577f = j;
        } else {
            this.f18576e = j;
        }
        C3971x.m5866c("[UploadManager] Network total consume: %d KB", Long.valueOf(j / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
    }

    /* renamed from: a */
    public final synchronized void m5896a(int i, long j) {
        if (i >= 0) {
            this.f18575d.put(Integer.valueOf(i), Long.valueOf(j));
            C3961r rVar = new C3961r();
            rVar.f18563b = i;
            rVar.f18566e = j;
            rVar.f18564c = "";
            rVar.f18565d = "";
            rVar.f18568g = new byte[0];
            this.f18573b.m5914b(i);
            this.f18573b.m5922a(rVar);
            C3971x.m5866c("[UploadManager] Uploading(ID:%d) time: %s", Integer.valueOf(i), C3975z.m5844a(j));
            return;
        }
        C3971x.m5864e("[UploadManager] Unknown uploading ID: %d", Integer.valueOf(i));
    }

    /* renamed from: a */
    public final synchronized long m5897a(int i) {
        if (i >= 0) {
            Long l = this.f18575d.get(Integer.valueOf(i));
            if (l != null) {
                return l.longValue();
            }
        } else {
            C3971x.m5864e("[UploadManager] Unknown upload ID: %d", Integer.valueOf(i));
        }
        return 0L;
    }

    /* renamed from: b */
    public final boolean m5887b(int i) {
        if (C3874b.f18001c) {
            C3971x.m5866c("Uploading frequency will not be checked if SDK is in debug mode.", new Object[0]);
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - m5897a(i);
        C3971x.m5866c("[UploadManager] Time interval is %d seconds since last uploading(ID: %d).", Long.valueOf(currentTimeMillis / 1000), Integer.valueOf(i));
        if (currentTimeMillis >= BaseConstants.DEFAULT_MSG_TIMEOUT) {
            return true;
        }
        C3971x.m5871a("[UploadManager] Data only be uploaded once in %d seconds.", 30L);
        return false;
    }

    /* renamed from: c */
    private void m5885c(int i) {
        C3969w a = C3969w.m5879a();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        final LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        synchronized (this.f18580i) {
            C3971x.m5866c("[UploadManager] Try to poll all upload task need and put them into temp queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            int size = this.f18578g.size();
            final int size2 = this.f18579h.size();
            if (size == 0 && size2 == 0) {
                C3971x.m5866c("[UploadManager] There is no upload task in queue.", new Object[0]);
                return;
            }
            if (a == null || !a.m5875c()) {
                size2 = 0;
            }
            for (int i2 = 0; i2 < size; i2++) {
                Runnable peek = this.f18578g.peek();
                if (peek == null) {
                    break;
                }
                linkedBlockingQueue.put(peek);
                this.f18578g.poll();
            }
            for (int i3 = 0; i3 < size2; i3++) {
                Runnable peek2 = this.f18579h.peek();
                if (peek2 == null) {
                    break;
                }
                linkedBlockingQueue2.put(peek2);
                this.f18579h.poll();
            }
            if (size > 0) {
                C3971x.m5866c("[UploadManager] Execute urgent upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(size), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            }
            for (int i4 = 0; i4 < size; i4++) {
                final Runnable runnable = (Runnable) linkedBlockingQueue.poll();
                if (runnable == null) {
                    break;
                }
                synchronized (this.f18580i) {
                    if (this.f18581j < 2 || a == null) {
                        C3971x.m5871a("[UploadManager] Create and start a new thread to execute a upload task: %s", "BUGLY_ASYNC_UPLOAD");
                        if (C3975z.m5829a(new Runnable() { // from class: com.tencent.bugly.proguard.u.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                runnable.run();
                                synchronized (C3965u.this.f18580i) {
                                    C3965u.m5886b(C3965u.this);
                                }
                            }
                        }, "BUGLY_ASYNC_UPLOAD") != null) {
                            synchronized (this.f18580i) {
                                this.f18581j++;
                            }
                        } else {
                            C3971x.m5865d("[UploadManager] Failed to start a thread to execute asynchronous upload task, will try again next time.", new Object[0]);
                            m5890a(runnable, true);
                        }
                    } else {
                        a.m5878a(runnable);
                    }
                }
            }
            if (size2 > 0) {
                C3971x.m5866c("[UploadManager] Execute upload tasks of queue which has %d tasks (pid=%d | tid=%d)", Integer.valueOf(size2), Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            }
            if (a != null) {
                a.m5878a(new Runnable(this) { // from class: com.tencent.bugly.proguard.u.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Runnable runnable2;
                        for (int i5 = 0; i5 < size2 && (runnable2 = (Runnable) linkedBlockingQueue2.poll()) != null; i5++) {
                            runnable2.run();
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private boolean m5890a(Runnable runnable, boolean z) {
        if (runnable == null) {
            C3971x.m5871a("[UploadManager] Upload task should not be null", new Object[0]);
            return false;
        }
        try {
            C3971x.m5866c("[UploadManager] Add upload task to queue (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            synchronized (this.f18580i) {
                if (z) {
                    this.f18578g.put(runnable);
                } else {
                    this.f18579h.put(runnable);
                }
            }
            return true;
        } catch (Throwable th) {
            C3971x.m5864e("[UploadManager] Failed to add upload task to queue: %s", th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private void m5889a(Runnable runnable, boolean z, boolean z2, long j) {
        if (runnable == null) {
            C3971x.m5865d("[UploadManager] Upload task should not be null", new Object[0]);
        }
        C3971x.m5866c("[UploadManager] Add upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        if (!z2) {
            m5890a(runnable, z);
            m5885c(0);
        } else if (runnable == null) {
            C3971x.m5865d("[UploadManager] Upload task should not be null", new Object[0]);
        } else {
            C3971x.m5866c("[UploadManager] Execute synchronized upload task (pid=%d | tid=%d)", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            Thread a = C3975z.m5829a(runnable, "BUGLY_SYNC_UPLOAD");
            if (a == null) {
                C3971x.m5864e("[UploadManager] Failed to start a thread to execute synchronized upload task, add it to queue.", new Object[0]);
                m5890a(runnable, true);
                return;
            }
            try {
                a.join(j);
            } catch (Throwable th) {
                C3971x.m5864e("[UploadManager] Failed to join upload synchronized task with message: %s. Add it to queue.", th.getMessage());
                m5890a(runnable, true);
                m5885c(0);
            }
        }
    }
}
