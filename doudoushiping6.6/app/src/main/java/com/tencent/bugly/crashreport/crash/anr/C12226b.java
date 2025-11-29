package com.tencent.bugly.crashreport.crash.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.crash.C12229b;
import com.tencent.bugly.crashreport.crash.C12231c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.proguard.AbstractC12247ac;
import com.tencent.bugly.proguard.C12246ab;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12297y;
import com.tencent.bugly.proguard.C12300z;
import com.tencent.bugly.proguard.RunnableC12245aa;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p477jc.cameralibrary.JCameraView;

/* renamed from: com.tencent.bugly.crashreport.crash.anr.b */
/* loaded from: classes5.dex */
public final class C12226b implements AbstractC12247ac {

    /* renamed from: c */
    private final Context f41580c;

    /* renamed from: d */
    private final C12213a f41581d;

    /* renamed from: e */
    private final C12294w f41582e;

    /* renamed from: f */
    private final C12216a f41583f;

    /* renamed from: g */
    private final String f41584g;

    /* renamed from: h */
    private final C12229b f41585h;

    /* renamed from: i */
    private FileObserver f41586i;

    /* renamed from: k */
    private C12246ab f41588k;

    /* renamed from: l */
    private int f41589l;

    /* renamed from: a */
    private AtomicInteger f41578a = new AtomicInteger(0);

    /* renamed from: b */
    private long f41579b = -1;

    /* renamed from: j */
    private boolean f41587j = true;

    /* renamed from: m */
    private ActivityManager.ProcessErrorStateInfo f41590m = new ActivityManager.ProcessErrorStateInfo();

    public C12226b(Context context, C12216a aVar, C12213a aVar2, C12294w wVar, C12229b bVar) {
        this.f41580c = C12300z.m30546a(context);
        this.f41584g = context.getDir("bugly", 0).getAbsolutePath();
        this.f41581d = aVar2;
        this.f41582e = wVar;
        this.f41583f = aVar;
        this.f41585h = bVar;
    }

    /* renamed from: a */
    private ActivityManager.ProcessErrorStateInfo m30893a(Context context, long j) {
        try {
            C12296x.m30571c("to find!", new Object[0]);
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            int i = 0;
            while (true) {
                C12296x.m30571c("waiting!", new Object[0]);
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                        if (processErrorStateInfo.condition == 2) {
                            C12296x.m30571c("found!", new Object[0]);
                            return processErrorStateInfo;
                        }
                    }
                }
                C12300z.m30519b(500L);
                i++;
                if (i >= 20) {
                    C12296x.m30571c("end!", new Object[0]);
                    return null;
                }
            }
        } catch (Exception e) {
            C12296x.m30572b(e);
            return null;
        } catch (OutOfMemoryError e2) {
            this.f41590m.pid = Process.myPid();
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo2 = this.f41590m;
            processErrorStateInfo2.shortMsg = "bugly sdk waitForAnrProcessStateChanged encount error:" + e2.getMessage();
            return this.f41590m;
        }
    }

    /* renamed from: a */
    private CrashDetailBean m30891a(C12225a aVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.f41508C = C12214b.m30933k();
            crashDetailBean.f41509D = C12214b.m30937i();
            crashDetailBean.f41510E = C12214b.m30929m();
            crashDetailBean.f41511F = this.f41581d.m30965p();
            crashDetailBean.f41512G = this.f41581d.m30966o();
            crashDetailBean.f41513H = this.f41581d.m30964q();
            Context context = this.f41580c;
            if (!C12214b.m30922t()) {
                crashDetailBean.f41552w = C12300z.m30545a(this.f41580c, C12231c.f41606e, (String) null);
            }
            crashDetailBean.f41531b = 3;
            crashDetailBean.f41534e = this.f41581d.m30973h();
            crashDetailBean.f41535f = this.f41581d.f41444k;
            crashDetailBean.f41536g = this.f41581d.m30958w();
            crashDetailBean.f41542m = this.f41581d.m30975g();
            crashDetailBean.f41543n = "ANR_EXCEPTION";
            crashDetailBean.f41544o = aVar.f41576f;
            crashDetailBean.f41546q = aVar.f41577g;
            crashDetailBean.f41521P = new HashMap();
            crashDetailBean.f41521P.put("BUGLY_CR_01", aVar.f41575e);
            int i = -1;
            if (crashDetailBean.f41546q != null) {
                i = crashDetailBean.f41546q.indexOf("\n");
            }
            crashDetailBean.f41545p = i > 0 ? crashDetailBean.f41546q.substring(0, i) : "GET_FAIL";
            crashDetailBean.f41547r = aVar.f41573c;
            if (crashDetailBean.f41546q != null) {
                crashDetailBean.f41550u = C12300z.m30512b(crashDetailBean.f41546q.getBytes());
            }
            crashDetailBean.f41555z = aVar.f41572b;
            crashDetailBean.f41506A = aVar.f41571a;
            crashDetailBean.f41507B = "main(1)";
            crashDetailBean.f41514I = this.f41581d.m30956y();
            crashDetailBean.f41537h = this.f41581d.m30959v();
            crashDetailBean.f41538i = this.f41581d.m31006J();
            crashDetailBean.f41551v = aVar.f41574d;
            crashDetailBean.f41517L = this.f41581d.f41448o;
            crashDetailBean.f41518M = this.f41581d.f41407a;
            crashDetailBean.f41519N = this.f41581d.m30995a();
            crashDetailBean.f41522Q = this.f41581d.m31008H();
            crashDetailBean.f41523R = this.f41581d.m31007I();
            crashDetailBean.f41524S = this.f41581d.m31014B();
            crashDetailBean.f41525T = this.f41581d.m31009G();
            Context context2 = this.f41580c;
            if (!C12214b.m30922t()) {
                this.f41585h.m30860d(crashDetailBean);
            }
            crashDetailBean.f41554y = C12297y.m30568a();
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
        }
        return crashDetailBean;
    }

    /* renamed from: a */
    private static boolean m30889a(String str, String str2, String str3) {
        IOException e;
        BufferedWriter bufferedWriter;
        Throwable th;
        TraceFileHelper.C12223a readTargetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (readTargetDumpInfo == null || readTargetDumpInfo.f41570d == null || readTargetDumpInfo.f41570d.size() <= 0) {
            C12296x.m30569e("not found trace dump for %s", str3);
            return false;
        }
        File file = new File(str2);
        try {
            if (!file.exists()) {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
            if (!file.exists() || !file.canWrite()) {
                C12296x.m30569e("backup file create fail %s", str2);
                return false;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = null;
                }
            } catch (IOException e2) {
                e = e2;
            }
            try {
                String[] strArr = readTargetDumpInfo.f41570d.get("main");
                int i = 3;
                if (strArr != null && strArr.length >= 3) {
                    String str4 = strArr[0];
                    String str5 = strArr[1];
                    bufferedWriter.write("\"main\" tid=" + strArr[2] + " :\n" + str4 + "\n" + str5 + "\n\n");
                    bufferedWriter.flush();
                }
                for (Map.Entry<String, String[]> entry : readTargetDumpInfo.f41570d.entrySet()) {
                    if (!entry.getKey().equals("main")) {
                        if (entry.getValue() != null && entry.getValue().length >= i) {
                            String str6 = entry.getValue()[0];
                            String str7 = entry.getValue()[1];
                            bufferedWriter.write("\"" + entry.getKey() + "\" tid=" + entry.getValue()[2] + " :\n" + str6 + "\n" + str7 + "\n\n");
                            bufferedWriter.flush();
                        }
                        i = 3;
                    }
                }
                try {
                    bufferedWriter.close();
                } catch (IOException e3) {
                    if (!C12296x.m30575a(e3)) {
                        e3.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e4) {
                e = e4;
                bufferedWriter2 = bufferedWriter;
                if (!C12296x.m30575a(e)) {
                    e.printStackTrace();
                }
                C12296x.m30569e("dump trace fail %s", e.getClass().getName() + C16737c.f52579I + e.getMessage());
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e5) {
                        if (!C12296x.m30575a(e5)) {
                            e5.printStackTrace();
                        }
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e6) {
                        if (!C12296x.m30575a(e6)) {
                            e6.printStackTrace();
                        }
                    }
                }
                throw th4;
            }
        } catch (Exception e7) {
            if (!C12296x.m30575a(e7)) {
                e7.printStackTrace();
            }
            C12296x.m30569e("backup file create error! %s  %s", e7.getClass().getName() + C16737c.f52579I + e7.getMessage(), str2);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m30894a() {
        return this.f41578a.get() != 0;
    }

    /* renamed from: a */
    private boolean m30892a(Context context, String str, ActivityManager.ProcessErrorStateInfo processErrorStateInfo, long j, Map<String, String> map) {
        File filesDir = context.getFilesDir();
        File file = new File(filesDir, "bugly/bugly_trace_" + j + ".txt");
        C12225a aVar = new C12225a();
        aVar.f41573c = j;
        aVar.f41574d = file.getAbsolutePath();
        String str2 = "";
        aVar.f41571a = processErrorStateInfo != null ? processErrorStateInfo.processName : str2;
        aVar.f41576f = processErrorStateInfo != null ? processErrorStateInfo.shortMsg : str2;
        if (processErrorStateInfo != null) {
            str2 = processErrorStateInfo.longMsg;
        }
        aVar.f41575e = str2;
        aVar.f41572b = map;
        Thread thread = Looper.getMainLooper().getThread();
        if (map != null) {
            Iterator<String> it2 = map.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String next = it2.next();
                if (next.startsWith(thread.getName())) {
                    aVar.f41577g = map.get(next);
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(aVar.f41577g)) {
            aVar.f41577g = "main stack is null , some error may be encountered.";
        }
        Object[] objArr = new Object[7];
        objArr[0] = Long.valueOf(aVar.f41573c);
        objArr[1] = aVar.f41574d;
        objArr[2] = aVar.f41571a;
        objArr[3] = aVar.f41577g;
        objArr[4] = aVar.f41576f;
        objArr[5] = aVar.f41575e;
        objArr[6] = Integer.valueOf(aVar.f41572b == null ? 0 : aVar.f41572b.size());
        C12296x.m30571c("anr tm:%d\ntr:%s\nproc:%s\nmain stack:%s\nsMsg:%s\n lMsg:%s\n threads:%d", objArr);
        if (!this.f41583f.m30907c().f41474j) {
            C12296x.m30570d("ANR Report is closed! print local for helpful!", new Object[0]);
            C12229b.m30871a("ANR", C12300z.m30551a(), aVar.f41571a, "main", aVar.f41577g, null);
            return false;
        }
        C12296x.m30576a("found visiable anr , start to upload!", new Object[0]);
        CrashDetailBean a = m30891a(aVar);
        if (a == null) {
            C12296x.m30569e("pack anr fail!", new Object[0]);
            return false;
        }
        C12231c.m30856a().m30851a(a);
        if (a.f41530a >= 0) {
            C12296x.m30576a("backup anr record success!", new Object[0]);
        } else {
            C12296x.m30570d("backup anr record fail!", new Object[0]);
        }
        if (str != null && new File(str).exists()) {
            this.f41578a.set(3);
            if (m30889a(str, aVar.f41574d, aVar.f41571a)) {
                C12296x.m30576a("backup trace success", new Object[0]);
            }
        }
        C12229b.m30871a("ANR", C12300z.m30551a(), aVar.f41571a, "main", aVar.f41577g, a);
        if (!this.f41585h.m30874a(a)) {
            this.f41585h.m30873a(a, 3000L, true);
        }
        this.f41585h.m30862c(a);
        return true;
    }

    /* renamed from: a */
    public final void m30890a(String str) {
        synchronized (this) {
            if (this.f41578a.get() != 0) {
                C12296x.m30571c("trace started return ", new Object[0]);
                return;
            }
            this.f41578a.set(1);
            try {
                C12296x.m30571c("read trace first dump for create time!", new Object[0]);
                TraceFileHelper.C12223a readFirstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                long j = readFirstDumpInfo != null ? readFirstDumpInfo.f41569c : -1L;
                if (j == -1) {
                    C12296x.m30570d("trace dump fail could not get time!", new Object[0]);
                    j = System.currentTimeMillis();
                }
                long j2 = j;
                if (Math.abs(j2 - this.f41579b) < 10000) {
                    C12296x.m30570d("should not process ANR too Fre in %d", 10000);
                } else {
                    this.f41579b = j2;
                    this.f41578a.set(1);
                    Map<String, String> a = C12300z.m30549a(C12231c.f41607f, false);
                    if (a != null && a.size() > 0) {
                        this.f41590m = m30893a(this.f41580c, 10000L);
                        if (this.f41590m == null) {
                            C12296x.m30571c("proc state is unvisiable!", new Object[0]);
                        } else if (this.f41590m.pid != Process.myPid()) {
                            C12296x.m30571c("not mind proc!", this.f41590m.processName);
                        } else {
                            C12296x.m30576a("found visiable anr , start to process!", new Object[0]);
                            m30892a(this.f41580c, str, this.f41590m, j2, a);
                        }
                    }
                    C12296x.m30570d("can't get all thread skip this anr", new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                    C12296x.m30569e("handle anr error %s", th.getClass().toString());
                } finally {
                    this.f41578a.set(0);
                }
            }
        }
    }

    /* renamed from: f */
    private synchronized void m30881f() {
        if (m30879h()) {
            C12296x.m30570d("start when started!", new Object[0]);
            return;
        }
        this.f41586i = new FileObserver("/data/anr/", 8) { // from class: com.tencent.bugly.crashreport.crash.anr.b.1
            @Override // android.os.FileObserver
            public final void onEvent(int i, String str) {
                if (str != null) {
                    String str2 = "/data/anr/" + str;
                    if (!str2.contains("trace")) {
                        C12296x.m30570d("not anr file %s", str2);
                    } else {
                        C12226b.this.m30890a(str2);
                    }
                }
            }
        };
        this.f41586i.startWatching();
        C12296x.m30576a("start anr monitor!", new Object[0]);
        this.f41582e.m30583a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.2
            @Override // java.lang.Runnable
            public final void run() {
                C12226b.this.m30887b();
            }
        });
    }

    /* renamed from: g */
    private synchronized void m30880g() {
        if (!m30879h()) {
            C12296x.m30570d("close when closed!", new Object[0]);
            return;
        }
        this.f41586i.stopWatching();
        this.f41586i = null;
        C12296x.m30570d("close anr monitor!", new Object[0]);
    }

    /* renamed from: h */
    private synchronized boolean m30879h() {
        return this.f41586i != null;
    }

    /* renamed from: b */
    private synchronized void m30886b(boolean z) {
        if (z) {
            m30881f();
        } else {
            m30880g();
        }
    }

    /* renamed from: i */
    private synchronized boolean m30878i() {
        return this.f41587j;
    }

    /* renamed from: c */
    private synchronized void m30884c(boolean z) {
        if (this.f41587j != z) {
            C12296x.m30576a("user change anr %b", Boolean.valueOf(z));
            this.f41587j = z;
        }
    }

    /* renamed from: a */
    public final void m30888a(boolean z) {
        m30884c(z);
        boolean i = m30878i();
        C12216a a = C12216a.m30917a();
        if (a != null) {
            i = i && a.m30907c().f41471g;
        }
        if (i != m30879h()) {
            C12296x.m30576a("anr changed to %b", Boolean.valueOf(i));
            m30886b(i);
        }
    }

    /* renamed from: b */
    protected final void m30887b() {
        int indexOf;
        long b = C12300z.m30521b() - C12231c.f41608g;
        File file = new File(this.f41584g);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    int i = 0;
                    for (File file2 : listFiles) {
                        String name = file2.getName();
                        if (name.startsWith("bugly_trace_") && (((indexOf = name.indexOf(".txt")) <= 0 || Long.parseLong(name.substring(12, indexOf)) < b) && file2.delete())) {
                            i++;
                        }
                    }
                    C12296x.m30571c("Number of overdue trace files that has deleted: " + i, new Object[0]);
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m30885c() {
        C12296x.m30570d("customer decides whether to open or close.", new Object[0]);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12247ac
    /* renamed from: a */
    public final boolean mo30757a(RunnableC12245aa aaVar) {
        Map<String, String> hashMap = new HashMap<>();
        if (aaVar.m30767e().equals(Looper.getMainLooper())) {
            this.f41590m = m30893a(this.f41580c, 10000L);
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo = this.f41590m;
            if (processErrorStateInfo == null) {
                C12296x.m30571c("anr handler onThreadBlock proc state is unvisiable!", new Object[0]);
                return false;
            } else if (processErrorStateInfo.pid != Process.myPid()) {
                C12296x.m30571c("onThreadBlock not mind proc!", this.f41590m.processName);
                return false;
            } else {
                try {
                    hashMap = C12300z.m30549a((int) JCameraView.MEDIA_QUALITY_DESPAIR, false);
                } catch (Throwable th) {
                    C12296x.m30572b(th);
                    hashMap.put("main", th.getMessage());
                }
                Map<String, String> map = hashMap;
                C12296x.m30571c("onThreadBlock found visiable anr , start to process!", new Object[0]);
                m30892a(this.f41580c, "", this.f41590m, System.currentTimeMillis(), map);
            }
        } else {
            C12296x.m30571c("anr handler onThreadBlock only care main thread ,current thread is: %s", aaVar.m30768d());
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m30883d() {
        C12246ab abVar = this.f41588k;
        if (abVar != null && abVar.isAlive()) {
            return false;
        }
        this.f41588k = new C12246ab();
        C12246ab abVar2 = this.f41588k;
        StringBuilder sb = new StringBuilder("Bugly-ThreadMonitor");
        int i = this.f41589l;
        this.f41589l = i + 1;
        sb.append(i);
        abVar2.setName(sb.toString());
        this.f41588k.m30765a();
        this.f41588k.m30763a(this);
        return this.f41588k.m30759d();
    }

    /* renamed from: e */
    public final boolean m30882e() {
        C12246ab abVar = this.f41588k;
        if (abVar == null) {
            return false;
        }
        boolean c = abVar.m30760c();
        this.f41588k.m30762b();
        this.f41588k.m30761b(this);
        this.f41588k = null;
        return c;
    }
}
