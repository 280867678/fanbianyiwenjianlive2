package com.crashlytics.android.core;

import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractRunnableC17618h;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.aq */
/* loaded from: classes2.dex */
public class C4208aq {

    /* renamed from: a */
    static final Map<String, String> f12324a = Collections.singletonMap("X-CRASHLYTICS-INVALID-SESSION", "1");

    /* renamed from: b */
    private static final short[] f12325b = {10, 20, 30, 60, 120, 300};

    /* renamed from: c */
    private final Object f12326c = new Object();

    /* renamed from: d */
    private final AbstractC4303u f12327d;

    /* renamed from: e */
    private final String f12328e;

    /* renamed from: f */
    private final AbstractC4211c f12329f;

    /* renamed from: g */
    private final AbstractC4210b f12330g;

    /* renamed from: h */
    private Thread f12331h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.aq$a */
    /* loaded from: classes2.dex */
    public static final class C4209a implements AbstractC4212d {
        @Override // com.crashlytics.android.core.C4208aq.AbstractC4212d
        /* renamed from: a */
        public boolean mo56333a() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.aq$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4210b {
        /* renamed from: a */
        boolean mo56327a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.aq$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4211c {
        /* renamed from: a */
        File[] mo56330a();

        /* renamed from: b */
        File[] mo56329b();

        /* renamed from: c */
        File[] mo56328c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.aq$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4212d {
        /* renamed from: a */
        boolean mo56333a();
    }

    public C4208aq(String str, AbstractC4303u uVar, AbstractC4211c cVar, AbstractC4210b bVar) {
        if (uVar != null) {
            this.f12327d = uVar;
            this.f12328e = str;
            this.f12329f = cVar;
            this.f12330g = bVar;
            return;
        }
        throw new IllegalArgumentException("createReportCall must not be null.");
    }

    /* renamed from: a */
    public synchronized void m56551a(float f, AbstractC4212d dVar) {
        if (this.f12331h != null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Report upload has already been started.");
            return;
        }
        this.f12331h = new Thread(new C4213e(f, dVar), "Crashlytics Report Uploader");
        this.f12331h.start();
    }

    /* renamed from: a */
    boolean m56552a() {
        return this.f12331h != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m56550a(Report report) {
        boolean z;
        synchronized (this.f12326c) {
            z = false;
            try {
                boolean a = this.f12327d.mo56259a(new C4302t(this.f12328e, report));
                AbstractC17571l i = C17558d.m18063i();
                StringBuilder sb = new StringBuilder();
                sb.append("Crashlytics report upload ");
                sb.append(a ? "complete: " : "FAILED: ");
                sb.append(report.mo56512b());
                i.mo17997c(C4287m.f12538a, sb.toString());
                if (a) {
                    report.mo56508f();
                    z = true;
                }
            } catch (Exception e) {
                AbstractC17571l i2 = C17558d.m18063i();
                i2.mo17992e(C4287m.f12538a, "Error occurred sending report " + report, e);
            }
        }
        return z;
    }

    /* renamed from: b */
    List<Report> m56547b() {
        File[] a;
        File[] b;
        File[] c;
        C17558d.m18063i().mo18001a(C4287m.f12538a, "Checking for crash reports...");
        synchronized (this.f12326c) {
            a = this.f12329f.mo56330a();
            b = this.f12329f.mo56329b();
            c = this.f12329f.mo56328c();
        }
        LinkedList linkedList = new LinkedList();
        if (a != null) {
            for (File file : a) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Found crash report " + file.getPath());
                linkedList.add(new C4215as(file));
            }
        }
        HashMap hashMap = new HashMap();
        if (b != null) {
            for (File file2 : b) {
                String a2 = C4247l.m56413a(file2);
                if (!hashMap.containsKey(a2)) {
                    hashMap.put(a2, new LinkedList());
                }
                ((List) hashMap.get(a2)).add(file2);
            }
        }
        for (String str : hashMap.keySet()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Found invalid session: " + str);
            List list = (List) hashMap.get(str);
            linkedList.add(new C4186aa(str, (File[]) list.toArray(new File[list.size()])));
        }
        if (c != null) {
            for (File file3 : c) {
                linkedList.add(new C4198ai(file3));
            }
        }
        if (linkedList.isEmpty()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "No reports found.");
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.aq$e */
    /* loaded from: classes2.dex */
    public class C4213e extends AbstractRunnableC17618h {

        /* renamed from: b */
        private final float f12333b;

        /* renamed from: c */
        private final AbstractC4212d f12334c;

        C4213e(float f, AbstractC4212d dVar) {
            this.f12333b = f;
            this.f12334c = dVar;
        }

        @Override // io.fabric.sdk.android.services.common.AbstractRunnableC17618h
        /* renamed from: a */
        public void mo17801a() {
            try {
                m56545b();
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "An unexpected error occurred while attempting to upload crash reports.", e);
            }
            C4208aq.this.f12331h = null;
        }

        /* renamed from: b */
        private void m56545b() {
            float f;
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Starting report processing in " + this.f12333b + " second(s)...");
            if (this.f12333b > 0.0f) {
                try {
                    Thread.sleep(f * 1000.0f);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            List<Report> b = C4208aq.this.m56547b();
            if (!C4208aq.this.f12330g.mo56327a()) {
                if (b.isEmpty() || this.f12334c.mo56333a()) {
                    int i = 0;
                    while (!b.isEmpty() && !C4208aq.this.f12330g.mo56327a()) {
                        C17558d.m18063i().mo18001a(C4287m.f12538a, "Attempting to send " + b.size() + " report(s)");
                        for (Report report : b) {
                            C4208aq.this.m56550a(report);
                        }
                        b = C4208aq.this.m56547b();
                        if (!b.isEmpty()) {
                            i++;
                            long j = C4208aq.f12325b[Math.min(i, C4208aq.f12325b.length - 1)];
                            C17558d.m18063i().mo18001a(C4287m.f12538a, "Report submisson: scheduling delayed retry in " + j + " seconds");
                            try {
                                Thread.sleep(j * 1000);
                            } catch (InterruptedException unused2) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }
                    }
                    return;
                }
                C17558d.m18063i().mo18001a(C4287m.f12538a, "User declined to send. Removing " + b.size() + " Report(s).");
                for (Report report2 : b) {
                    report2.mo56508f();
                }
            }
        }
    }
}
