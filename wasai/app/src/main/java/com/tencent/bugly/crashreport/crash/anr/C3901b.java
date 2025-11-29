package com.tencent.bugly.crashreport.crash.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.crash.C3908b;
import com.tencent.bugly.crashreport.crash.C3910c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.proguard.AbstractC3925ac;
import com.tencent.bugly.proguard.C3924ab;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3972y;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.bugly.proguard.RunnableC3923aa;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.qcloud.tim.uikit.component.video.JCameraView;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.anr.b */
/* loaded from: classes.dex */
public final class C3901b implements AbstractC3925ac {

    /* renamed from: m */
    private static C3901b f18238m;

    /* renamed from: c */
    private final Context f18241c;

    /* renamed from: d */
    private final C3888a f18242d;

    /* renamed from: e */
    private final C3969w f18243e;

    /* renamed from: f */
    private String f18244f;

    /* renamed from: g */
    private final C3908b f18245g;

    /* renamed from: h */
    private FileObserver f18246h;

    /* renamed from: j */
    private C3924ab f18248j;

    /* renamed from: k */
    private int f18249k;

    /* renamed from: a */
    private AtomicInteger f18239a = new AtomicInteger(0);

    /* renamed from: b */
    private long f18240b = -1;

    /* renamed from: i */
    private boolean f18247i = true;

    /* renamed from: l */
    private ActivityManager.ProcessErrorStateInfo f18250l = new ActivityManager.ProcessErrorStateInfo();

    /* renamed from: a */
    public static C3901b m6171a(Context context, C3891a aVar, C3888a aVar2, C3969w wVar, C3958p pVar, C3908b bVar, BuglyStrategy.C3872a aVar3) {
        if (f18238m == null) {
            f18238m = new C3901b(context, aVar, aVar2, wVar, bVar);
        }
        return f18238m;
    }

    private C3901b(Context context, C3891a aVar, C3888a aVar2, C3969w wVar, C3908b bVar) {
        this.f18241c = C3975z.m5843a(context);
        this.f18244f = context.getDir("bugly", 0).getAbsolutePath();
        this.f18242d = aVar2;
        this.f18243e = wVar;
        this.f18245g = bVar;
    }

    /* renamed from: a */
    private ActivityManager.ProcessErrorStateInfo m6172a(Context context, long j) {
        try {
            C3971x.m5866c("to find!", new Object[0]);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            int i = 0;
            while (true) {
                C3971x.m5866c("waiting!", new Object[0]);
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                        if (processErrorStateInfo.condition == 2) {
                            C3971x.m5866c("found!", new Object[0]);
                            return processErrorStateInfo;
                        }
                    }
                }
                C3975z.m5818b(500L);
                i++;
                if (i >= 40) {
                    C3971x.m5866c("end!", new Object[0]);
                    return null;
                }
            }
        } catch (Exception e) {
            C3971x.m5867b(e);
            return null;
        } catch (OutOfMemoryError e2) {
            this.f18250l.pid = Process.myPid();
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo2 = this.f18250l;
            processErrorStateInfo2.shortMsg = "bugly sdk waitForAnrProcessStateChanged encount error:" + e2.getMessage();
            return this.f18250l;
        }
    }

    /* renamed from: a */
    private CrashDetailBean m6169a(C3900a aVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.f18168C = C3889b.m6209g();
            crashDetailBean.f18169D = C3889b.m6213e();
            crashDetailBean.f18170E = C3889b.m6205i();
            crashDetailBean.f18171F = this.f18242d.m6237l();
            crashDetailBean.f18172G = this.f18242d.m6238k();
            crashDetailBean.f18173H = this.f18242d.m6236m();
            Context context = this.f18241c;
            if (!C3889b.m6201m()) {
                crashDetailBean.f18212w = C3975z.m5842a(this.f18241c, C3910c.f18271e, (String) null);
            }
            crashDetailBean.f18191b = 3;
            crashDetailBean.f18194e = this.f18242d.m6242h();
            crashDetailBean.f18195f = this.f18242d.f18108j;
            crashDetailBean.f18196g = this.f18242d.m6231r();
            crashDetailBean.f18202m = this.f18242d.m6244g();
            crashDetailBean.f18203n = "ANR_EXCEPTION";
            crashDetailBean.f18204o = aVar.f18236f;
            crashDetailBean.f18206q = aVar.f18237g;
            crashDetailBean.f18181P = new HashMap();
            crashDetailBean.f18181P.put("BUGLY_CR_01", aVar.f18235e);
            int i = -1;
            if (crashDetailBean.f18206q != null) {
                i = crashDetailBean.f18206q.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
            }
            crashDetailBean.f18205p = i > 0 ? crashDetailBean.f18206q.substring(0, i) : "GET_FAIL";
            crashDetailBean.f18207r = aVar.f18233c;
            if (crashDetailBean.f18206q != null) {
                crashDetailBean.f18210u = C3975z.m5822a(crashDetailBean.f18206q.getBytes());
            }
            crashDetailBean.f18215z = aVar.f18232b;
            crashDetailBean.f18166A = aVar.f18231a;
            crashDetailBean.f18167B = "main(1)";
            crashDetailBean.f18174I = this.f18242d.m6229t();
            crashDetailBean.f18197h = this.f18242d.m6232q();
            crashDetailBean.f18198i = this.f18242d.m6268C();
            crashDetailBean.f18211v = aVar.f18234d;
            crashDetailBean.f18177L = this.f18242d.f18112n;
            crashDetailBean.f18178M = this.f18242d.f18084a;
            crashDetailBean.f18179N = this.f18242d.m6264a();
            Context context2 = this.f18241c;
            if (!C3889b.m6201m()) {
                this.f18245g.m6134d(crashDetailBean);
            }
            crashDetailBean.f18182Q = this.f18242d.m6270A();
            crashDetailBean.f18183R = this.f18242d.m6269B();
            crashDetailBean.f18184S = this.f18242d.m6228u();
            crashDetailBean.f18185T = this.f18242d.m6223z();
            crashDetailBean.f18214y = C3972y.m5863a();
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
        }
        return crashDetailBean;
    }

    /* renamed from: a */
    private static boolean m6165a(String str, String str2, String str3) {
        Throwable th;
        IOException e;
        TraceFileHelper.C3898a readTargetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (readTargetDumpInfo == null || readTargetDumpInfo.f18230d == null || readTargetDumpInfo.f18230d.size() <= 0) {
            C3971x.m5864e("not found trace dump for %s", str3);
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
                C3971x.m5864e("backup file create fail %s", str2);
                return false;
            }
            BufferedWriter bufferedWriter = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                String[] strArr = readTargetDumpInfo.f18230d.get("main");
                if (strArr != null && strArr.length >= 3) {
                    String str4 = strArr[0];
                    String str5 = strArr[1];
                    String str6 = strArr[2];
                    bufferedWriter.write("\"main\" tid=" + str6 + " :\n" + str4 + IOUtils.LINE_SEPARATOR_UNIX + str5 + "\n\n");
                    bufferedWriter.flush();
                }
                for (Map.Entry<String, String[]> entry : readTargetDumpInfo.f18230d.entrySet()) {
                    if (!entry.getKey().equals("main") && entry.getValue() != null && entry.getValue().length >= 3) {
                        String str7 = entry.getValue()[0];
                        String str8 = entry.getValue()[1];
                        String str9 = entry.getValue()[2];
                        bufferedWriter.write("\"" + entry.getKey() + "\" tid=" + str9 + " :\n" + str7 + IOUtils.LINE_SEPARATOR_UNIX + str8 + "\n\n");
                        bufferedWriter.flush();
                    }
                }
                try {
                    bufferedWriter.close();
                } catch (IOException e3) {
                    if (!C3971x.m5870a(e3)) {
                        e3.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e4) {
                e = e4;
                bufferedWriter = bufferedWriter;
                if (!C3971x.m5870a(e)) {
                    e.printStackTrace();
                }
                C3971x.m5864e("dump trace fail %s", e.getClass().getName() + ":" + e.getMessage());
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e5) {
                        if (!C3971x.m5870a(e5)) {
                            e5.printStackTrace();
                        }
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (IOException e6) {
                        if (!C3971x.m5870a(e6)) {
                            e6.printStackTrace();
                        }
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            if (!C3971x.m5870a(e7)) {
                e7.printStackTrace();
            }
            C3971x.m5864e("backup file create error! %s  %s", e7.getClass().getName() + ":" + e7.getMessage(), str2);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m6173a() {
        return this.f18239a.get() != 0;
    }

    /* renamed from: a */
    private boolean m6170a(Context context, String str, ActivityManager.ProcessErrorStateInfo processErrorStateInfo, long j, Map<String, String> map) {
        C3900a aVar = new C3900a();
        aVar.f18233c = j;
        aVar.f18231a = processErrorStateInfo != null ? processErrorStateInfo.processName : AppInfo.m6278a(Process.myPid());
        aVar.f18236f = processErrorStateInfo != null ? processErrorStateInfo.shortMsg : "";
        aVar.f18235e = processErrorStateInfo != null ? processErrorStateInfo.longMsg : "";
        aVar.f18232b = map;
        Thread thread = Looper.getMainLooper().getThread();
        if (map != null) {
            Iterator<String> it2 = map.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String next = it2.next();
                if (next.startsWith(thread.getName())) {
                    aVar.f18237g = map.get(next);
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(aVar.f18237g)) {
            aVar.f18237g = "main stack is null , some error may be encountered.";
        }
        Object[] objArr = new Object[7];
        objArr[0] = Long.valueOf(aVar.f18233c);
        objArr[1] = aVar.f18234d;
        objArr[2] = aVar.f18231a;
        objArr[3] = aVar.f18237g;
        objArr[4] = aVar.f18236f;
        objArr[5] = aVar.f18235e;
        objArr[6] = Integer.valueOf(aVar.f18232b == null ? 0 : aVar.f18232b.size());
        C3971x.m5866c("anr tm:%d\ntr:%s\nproc:%s\nmain stack:%s\nsMsg:%s\n lMsg:%s\n threads:%d", objArr);
        C3971x.m5871a("found visiable anr , start to upload!", new Object[0]);
        CrashDetailBean a = m6169a(aVar);
        if (a == null) {
            C3971x.m5864e("pack anr fail!", new Object[0]);
            return false;
        }
        C3910c.m6130a().m6125a(a);
        if (a.f18190a >= 0) {
            C3971x.m5871a("backup anr record success!", new Object[0]);
        } else {
            C3971x.m5865d("backup anr record fail!", new Object[0]);
        }
        if (str == null || !new File(str).exists()) {
            File h = m6154h();
            C3971x.m5871a("traceFile is %s", h);
            if (h != null) {
                a.f18211v = h.getAbsolutePath();
            }
        } else {
            String str2 = this.f18244f;
            aVar.f18234d = new File(str2, "bugly_trace_" + j + ".txt").getAbsolutePath();
            this.f18239a.set(3);
            if (m6165a(str, aVar.f18234d, aVar.f18231a)) {
                C3971x.m5871a("backup trace success", new Object[0]);
            }
        }
        C3908b.m6145a("ANR", C3975z.m5846a(), aVar.f18231a, "main", aVar.f18237g, a);
        if (!this.f18245g.m6148a(a)) {
            this.f18245g.m6147a(a, 3000L, true);
        }
        this.f18245g.m6136c(a);
        return true;
    }

    /* renamed from: a */
    public final void m6166a(String str) {
        long j;
        synchronized (this) {
            if (this.f18239a.get() != 0) {
                C3971x.m5866c("trace started return ", new Object[0]);
                return;
            }
            this.f18239a.set(1);
            try {
                C3971x.m5866c("read trace first dump for create time!", new Object[0]);
                TraceFileHelper.C3898a readFirstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                long j2 = readFirstDumpInfo != null ? readFirstDumpInfo.f18229c : -1L;
                if (j2 == -1) {
                    C3971x.m5865d("trace dump fail could not get time!", new Object[0]);
                    j = System.currentTimeMillis();
                } else {
                    j = j2;
                }
            } catch (Throwable th) {
                try {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                    C3971x.m5864e("handle anr error %s", th.getClass().toString());
                } finally {
                    this.f18239a.set(0);
                }
            }
            if (Math.abs(j - this.f18240b) < 10000) {
                C3971x.m5865d("should not process ANR too Fre in %d", 10000);
            } else {
                this.f18240b = j;
                this.f18239a.set(1);
                Map<String, String> a = C3975z.m5845a(C3910c.f18272f, false);
                if (a != null && a.size() > 0) {
                    this.f18250l = m6172a(this.f18241c, 20000L);
                    if (this.f18250l == null) {
                        C3971x.m5866c("proc state is unvisiable!", new Object[0]);
                    } else if (this.f18250l.pid != Process.myPid()) {
                        C3971x.m5866c("not mind proc!", this.f18250l.processName);
                    } else {
                        C3971x.m5871a("found visiable anr , start to process!", new Object[0]);
                        m6170a(this.f18241c, str, this.f18250l, j, a);
                        return;
                    }
                }
                C3971x.m5865d("can't get all thread skip this anr", new Object[0]);
            }
        }
    }

    /* renamed from: d */
    private synchronized void m6158d() {
        if (m6156f()) {
            C3971x.m5865d("start when started!", new Object[0]);
            return;
        }
        this.f18246h = new FileObserver("/data/anr/", 8) { // from class: com.tencent.bugly.crashreport.crash.anr.b.1
            @Override // android.os.FileObserver
            public final void onEvent(int i, String str) {
                if (str != null) {
                    final String str2 = "/data/anr/" + str;
                    C3971x.m5865d("watching file %s", str2);
                    if (!str2.contains("trace")) {
                        C3971x.m5865d("not anr file %s", str2);
                    } else {
                        C3901b.this.f18243e.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C3901b.this.m6166a(str2);
                            }
                        });
                    }
                }
            }
        };
        this.f18246h.startWatching();
        C3971x.m5871a("start anr monitor!", new Object[0]);
        this.f18243e.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.2
            @Override // java.lang.Runnable
            public final void run() {
                C3901b.this.m6163b();
            }
        });
    }

    /* renamed from: e */
    private synchronized void m6157e() {
        if (!m6156f()) {
            C3971x.m5865d("close when closed!", new Object[0]);
            return;
        }
        this.f18246h.stopWatching();
        this.f18246h = null;
        C3971x.m5865d("close anr monitor!", new Object[0]);
    }

    /* renamed from: f */
    private synchronized boolean m6156f() {
        return this.f18246h != null;
    }

    /* renamed from: b */
    private synchronized void m6161b(boolean z) {
        if (Build.VERSION.SDK_INT <= 19) {
            if (z) {
                m6158d();
            } else {
                m6157e();
            }
        } else if (z) {
            m6153i();
        } else {
            m6152j();
        }
    }

    /* renamed from: g */
    private synchronized boolean m6155g() {
        return this.f18247i;
    }

    /* renamed from: c */
    private synchronized void m6159c(boolean z) {
        if (this.f18247i != z) {
            C3971x.m5871a("user change anr %b", Boolean.valueOf(z));
            this.f18247i = z;
        }
    }

    /* renamed from: a */
    public final void m6164a(boolean z) {
        m6159c(z);
        boolean g = m6155g();
        C3891a a = C3891a.m6196a();
        if (a != null) {
            g = g && a.m6186c().f18132e;
        }
        if (g != m6156f()) {
            C3971x.m5871a("anr changed to %b", Boolean.valueOf(g));
            m6161b(g);
        }
    }

    /* renamed from: b */
    protected final void m6163b() {
        int indexOf;
        long b = C3975z.m5819b() - C3910c.f18273g;
        File file = new File(this.f18244f);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : listFiles) {
                        String name = file2.getName();
                        boolean z = true;
                        if (name.startsWith("bugly_trace_")) {
                            i2 = 12;
                        } else if (name.startsWith("bugly_trace_")) {
                            i2 = 12;
                        } else {
                            z = false;
                        }
                        C3971x.m5866c("Number Trace file : " + name, new Object[0]);
                        if (z && (((indexOf = name.indexOf(".txt")) <= 0 || Long.parseLong(name.substring(i2, indexOf)) < b) && file2.delete())) {
                            i++;
                        }
                    }
                    C3971x.m5866c("Number of overdue trace files that has deleted: " + i, new Object[0]);
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m6160c() {
        C3971x.m5865d("customer decides whether to open or close.", new Object[0]);
    }

    @Override // com.tencent.bugly.proguard.AbstractC3925ac
    /* renamed from: a */
    public final boolean mo6030a(RunnableC3923aa aaVar) {
        HashMap hashMap;
        HashMap hashMap2 = new HashMap();
        if (aaVar.m6040e().equals(Looper.getMainLooper())) {
            try {
                hashMap = C3975z.m5845a((int) JCameraView.MEDIA_QUALITY_DESPAIR, false);
            } catch (Throwable th) {
                C3971x.m5867b(th);
                hashMap2.put("main", th.getMessage());
                hashMap = hashMap2;
            }
            C3971x.m5866c("onThreadBlock found visiable anr , start to process!", new Object[0]);
            String c = C3889b.m6216c(this.f18241c);
            if (!TextUtils.isEmpty(c) && (c.contains("XiaoMi") || c.contains("samsung"))) {
                this.f18250l = m6172a(this.f18241c, 20000L);
            }
            m6170a(this.f18241c, "", this.f18250l, System.currentTimeMillis(), hashMap);
        } else {
            C3971x.m5866c("anr handler onThreadBlock only care main thread ,current thread is: %s", aaVar.m6041d());
        }
        return true;
    }

    /* renamed from: h */
    private File m6154h() {
        int indexOf;
        long currentTimeMillis = System.currentTimeMillis();
        File file = new File(this.f18244f);
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        try {
            File[] listFiles = file.listFiles();
            if (!(listFiles == null || listFiles.length == 0)) {
                int i = 24;
                int length = listFiles.length;
                int i2 = 0;
                while (i2 < length) {
                    File file2 = listFiles[i2];
                    String name = file2.getName();
                    if (name.startsWith("jni_mannual_bugly_trace_") && (indexOf = name.indexOf(".txt")) > 0) {
                        long parseLong = Long.parseLong(name.substring(i, indexOf));
                        long j = (currentTimeMillis - parseLong) / 1000;
                        C3971x.m5866c("current time %d trace time is %d s", Long.valueOf(currentTimeMillis), Long.valueOf(parseLong));
                        C3971x.m5866c("current time minus trace time is %d s", Long.valueOf(j));
                        if (j < 30) {
                            return file2;
                        }
                    }
                    i2++;
                    i = 24;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            C3971x.m5870a(th);
            return null;
        }
    }

    /* renamed from: i */
    private synchronized void m6153i() {
        if (m6156f()) {
            C3971x.m5865d("start when started!", new Object[0]);
        } else if (!TextUtils.isEmpty(this.f18244f)) {
            if (this.f18248j == null || !this.f18248j.isAlive()) {
                this.f18248j = new C3924ab();
                C3924ab abVar = this.f18248j;
                StringBuilder sb = new StringBuilder("Bugly-ThreadMonitor");
                int i = this.f18249k;
                this.f18249k = i + 1;
                sb.append(i);
                abVar.setName(sb.toString());
                this.f18248j.m6039a();
                this.f18248j.m6037a(this);
                this.f18248j.m6032d();
                this.f18243e.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3901b.this.m6163b();
                    }
                });
            }
            this.f18246h = new FileObserver(this.f18244f, 256) { // from class: com.tencent.bugly.crashreport.crash.anr.b.4
                @Override // android.os.FileObserver
                public final void onEvent(int i2, String str) {
                    if (str != null) {
                        C3971x.m5865d("startWatchingPrivateAnrDir %s", str);
                        C3901b bVar = C3901b.this;
                        if (!str.startsWith("bugly_trace_")) {
                            C3971x.m5866c("trace file not caused by sigquit , ignore ", new Object[0]);
                        } else if (C3901b.this.f18248j != null) {
                            C3901b.this.f18248j.m6036a(true);
                        }
                    }
                }
            };
            this.f18246h.startWatching();
            C3971x.m5871a("startWatchingPrivateAnrDir! dumFilePath is %s", this.f18244f);
            this.f18243e.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    C3901b.this.m6163b();
                }
            });
        }
    }

    /* renamed from: j */
    private synchronized void m6152j() {
        if (!m6156f()) {
            C3971x.m5865d("close when closed!", new Object[0]);
            return;
        }
        if (this.f18248j != null) {
            this.f18248j.m6033c();
            this.f18248j.m6035b();
            this.f18248j.m6034b(this);
            this.f18248j = null;
        }
        C3971x.m5871a("stopWatchingPrivateAnrDir", new Object[0]);
        this.f18246h.stopWatching();
        this.f18246h = null;
        C3971x.m5865d("close anr monitor!", new Object[0]);
    }
}
