package com.crashlytics.android.core;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.crashlytics.android.answers.AbstractC4169s;
import com.crashlytics.android.answers.C4144b;
import com.crashlytics.android.core.C4187ab;
import com.crashlytics.android.core.C4208aq;
import com.crashlytics.android.core.C4236i;
import com.crashlytics.android.core.C4247l;
import com.crashlytics.android.core.C4299s;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.umeng.commonsdk.proguard.C16041ao;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17619i;
import io.fabric.sdk.android.services.common.C17630o;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.DeliveryMechanism;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.p463c.AbstractC17599a;
import io.fabric.sdk.android.services.settings.C17710n;
import io.fabric.sdk.android.services.settings.C17712p;
import io.fabric.sdk.android.services.settings.C17713q;
import io.fabric.sdk.android.services.settings.C17714r;
import io.fabric.sdk.android.services.settings.C17719t;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.l */
/* loaded from: classes2.dex */
public class C4247l {

    /* renamed from: A */
    static final int f12396A = 1;

    /* renamed from: C */
    private static final String f12398C = "com.crashlytics.ApiEndpoint";

    /* renamed from: D */
    private static final boolean f12399D = false;

    /* renamed from: F */
    private static final int f12401F = 64;

    /* renamed from: G */
    private static final String f12402G = "Crashlytics Android SDK/%s";

    /* renamed from: H */
    private static final String f12403H = "crash";

    /* renamed from: I */
    private static final String f12404I = "error";

    /* renamed from: J */
    private static final int f12405J = 35;

    /* renamed from: K */
    private static final int f12406K = 1;

    /* renamed from: L */
    private static final String f12407L = "com.crashlytics.CollectCustomKeys";

    /* renamed from: b */
    static final String f12410b = "SessionEvent";

    /* renamed from: c */
    static final String f12411c = "SessionCrash";

    /* renamed from: h */
    static final String f12416h = "SessionMissingBinaryImages";

    /* renamed from: i */
    static final String f12417i = ".json";

    /* renamed from: j */
    static final String f12418j = "fatal";

    /* renamed from: k */
    static final String f12419k = "timestamp";

    /* renamed from: l */
    static final String f12420l = "_ae";

    /* renamed from: m */
    static final String f12421m = "_r";

    /* renamed from: n */
    static final String f12422n = "clx";

    /* renamed from: t */
    static final int f12428t = 8;

    /* renamed from: u */
    static final int f12429u = 4;

    /* renamed from: v */
    static final int f12430v = 1024;

    /* renamed from: w */
    static final int f12431w = 10;

    /* renamed from: x */
    static final String f12432x = "nonfatal-sessions";

    /* renamed from: y */
    static final String f12433y = "fatal-sessions";

    /* renamed from: z */
    static final String f12434z = "invalidClsFiles";

    /* renamed from: O */
    private final C4287m f12436O;

    /* renamed from: P */
    private final C4244k f12437P;

    /* renamed from: Q */
    private final AbstractC17691c f12438Q;

    /* renamed from: R */
    private final IdManager f12439R;

    /* renamed from: S */
    private final C4200ak f12440S;

    /* renamed from: T */
    private final AbstractC17599a f12441T;

    /* renamed from: U */
    private final C4185a f12442U;

    /* renamed from: V */
    private final C4279g f12443V;

    /* renamed from: W */
    private final C4187ab f12444W;

    /* renamed from: Z */
    private final C4307x f12447Z;

    /* renamed from: ab */
    private final String f12449ab;

    /* renamed from: ac */
    private final AbstractC4223b f12450ac;

    /* renamed from: ad */
    private final AbstractC4169s f12451ad;

    /* renamed from: ae */
    private C4299s f12452ae;

    /* renamed from: g */
    static final String f12415g = "BeginSession";

    /* renamed from: o */
    static final FilenameFilter f12423o = new C4276d(f12415g) { // from class: com.crashlytics.android.core.l.1
        @Override // com.crashlytics.android.core.C4247l.C4276d, java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return super.accept(file, str) && str.endsWith(C4232g.f12371a);
        }
    };

    /* renamed from: p */
    static final FilenameFilter f12424p = new FilenameFilter() { // from class: com.crashlytics.android.core.l.12
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.length() == 39 && str.endsWith(C4232g.f12371a);
        }
    };

    /* renamed from: q */
    static final FileFilter f12425q = new FileFilter() { // from class: com.crashlytics.android.core.l.19
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isDirectory() && file.getName().length() == 35;
        }
    };

    /* renamed from: r */
    static final Comparator<File> f12426r = new Comparator<File>() { // from class: com.crashlytics.android.core.l.20
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file2.getName().compareTo(file.getName());
        }
    };

    /* renamed from: s */
    static final Comparator<File> f12427s = new Comparator<File>() { // from class: com.crashlytics.android.core.l.21
        /* renamed from: a */
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    };

    /* renamed from: B */
    private static final Pattern f12397B = Pattern.compile("([\\d|A-Z|a-z]{12}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{12}).+");

    /* renamed from: E */
    private static final Map<String, String> f12400E = Collections.singletonMap("X-CRASHLYTICS-SEND-FLAGS", "1");

    /* renamed from: a */
    static final String f12409a = "SessionUser";

    /* renamed from: d */
    static final String f12412d = "SessionApp";

    /* renamed from: e */
    static final String f12413e = "SessionOS";

    /* renamed from: f */
    static final String f12414f = "SessionDevice";

    /* renamed from: M */
    private static final String[] f12408M = {f12409a, f12412d, f12413e, f12414f};

    /* renamed from: N */
    private final AtomicInteger f12435N = new AtomicInteger(0);

    /* renamed from: X */
    private final C4208aq.AbstractC4211c f12445X = new C4283i();

    /* renamed from: Y */
    private final C4208aq.AbstractC4210b f12446Y = new C4284j();

    /* renamed from: aa */
    private final AbstractC4217au f12448aa = new C4194ae(1024, new C4207ap(10));

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.l$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4274b {
        /* renamed from: a */
        void mo56336a(CodedOutputStream codedOutputStream) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.l$e */
    /* loaded from: classes2.dex */
    public interface AbstractC4277e {
        /* renamed from: a */
        void mo56335a(FileOutputStream fileOutputStream) throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$d */
    /* loaded from: classes2.dex */
    public static class C4276d implements FilenameFilter {

        /* renamed from: a */
        private final String f12523a;

        public C4276d(String str) {
            this.f12523a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.contains(this.f12523a) && !str.endsWith(C4232g.f12372b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$l */
    /* loaded from: classes2.dex */
    public static class C4286l implements FilenameFilter {

        /* renamed from: a */
        private final String f12537a;

        public C4286l(String str) {
            this.f12537a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f12537a);
            sb.append(C4232g.f12371a);
            return !str.equals(sb.toString()) && str.contains(this.f12537a) && !str.endsWith(C4232g.f12372b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.l$a */
    /* loaded from: classes2.dex */
    public static class C4273a implements FilenameFilter {
        private C4273a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return !C4247l.f12424p.accept(file, str) && C4247l.f12397B.matcher(str).matches();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$f */
    /* loaded from: classes2.dex */
    public static class C4278f implements FilenameFilter {
        C4278f() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return C4232g.f12373c.accept(file, str) || str.contains(C4247l.f12416h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4247l(C4287m mVar, C4244k kVar, AbstractC17691c cVar, IdManager idManager, C4200ak akVar, AbstractC17599a aVar, C4185a aVar2, AbstractC4219aw awVar, AbstractC4223b bVar, AbstractC4169s sVar) {
        this.f12436O = mVar;
        this.f12437P = kVar;
        this.f12438Q = cVar;
        this.f12439R = idManager;
        this.f12440S = akVar;
        this.f12441T = aVar;
        this.f12442U = aVar2;
        this.f12449ab = awVar.mo56504a();
        this.f12450ac = bVar;
        this.f12451ad = sVar;
        Context u = mVar.m18028u();
        this.f12443V = new C4279g(aVar);
        this.f12444W = new C4187ab(u, this.f12443V);
        this.f12447Z = new C4307x(u);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56398a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, boolean z) {
        m56437a();
        this.f12452ae = new C4299s(new C4299s.AbstractC4300a() { // from class: com.crashlytics.android.core.l.22
            @Override // com.crashlytics.android.core.C4299s.AbstractC4300a
            /* renamed from: a */
            public void mo56271a(C4299s.AbstractC4301b bVar, Thread thread, Throwable th, boolean z2) {
                C4247l.this.m56417a(bVar, thread, th, z2);
            }
        }, new C4275c(), z, uncaughtExceptionHandler);
        Thread.setDefaultUncaughtExceptionHandler(this.f12452ae);
    }

    /* renamed from: a */
    synchronized void m56417a(final C4299s.AbstractC4301b bVar, final Thread thread, final Throwable th, final boolean z) {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4287m.f12538a, "Crashlytics is handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        this.f12447Z.m56253c();
        final Date date = new Date();
        this.f12437P.m56439a(new Callable<Void>() { // from class: com.crashlytics.android.core.l.23
            /* renamed from: a */
            public Void call() throws Exception {
                C17710n nVar;
                C17713q qVar;
                C4247l.this.f12436O.m56289r();
                C4247l.this.m56396a(date, thread, th);
                C17719t a = bVar.mo56270a();
                if (a != null) {
                    qVar = a.f56259b;
                    nVar = a.f56261d;
                } else {
                    qVar = null;
                    nVar = null;
                }
                boolean z2 = false;
                if ((nVar == null || nVar.f56232e) || z) {
                    C4247l.this.m56434a(date.getTime());
                }
                C4247l.this.m56384b(qVar);
                C4247l.this.m56349p();
                if (qVar != null) {
                    C4247l.this.m56435a(qVar.f56250g);
                }
                if (new C17630o().m17795c(C4247l.this.f12436O.m18028u()) && !C4247l.this.m56383b(a)) {
                    z2 = true;
                }
                if (z2) {
                    C4247l.this.m56374c(a);
                }
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56436a(float f, C17719t tVar) {
        if (tVar == null) {
            C17558d.m18063i().mo17995d(C4287m.f12538a, "Could not send reports. Settings are not available.");
            return;
        }
        new C4208aq(this.f12442U.f12258a, m56380b(tVar.f56258a.f56203g, tVar.f56258a.f56204h), this.f12445X, this.f12446Y).m56551a(f, m56383b(tVar) ? new C4280h(this.f12436O, this.f12440S, tVar.f56260c) : new C4208aq.C4209a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56433a(final long j, final String str) {
        this.f12437P.m56438b(new Callable<Void>() { // from class: com.crashlytics.android.core.l.24
            /* renamed from: a */
            public Void call() throws Exception {
                if (C4247l.this.m56360g()) {
                    return null;
                }
                C4247l.this.f12444W.m56595a(j, str);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56397a(final Thread thread, final Throwable th) {
        final Date date = new Date();
        this.f12437P.m56440a(new Runnable() { // from class: com.crashlytics.android.core.l.25
            @Override // java.lang.Runnable
            public void run() {
                if (!C4247l.this.m56360g()) {
                    C4247l.this.m56379b(date, thread, th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56401a(final String str, final String str2, final String str3) {
        this.f12437P.m56438b(new Callable<Void>() { // from class: com.crashlytics.android.core.l.2
            /* renamed from: a */
            public Void call() throws Exception {
                new C4192ad(C4247l.this.m56357h()).m56585a(C4247l.this.m56351n(), new C4220ax(str, str2, str3));
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56395a(final Map<String, String> map) {
        this.f12437P.m56438b(new Callable<Void>() { // from class: com.crashlytics.android.core.l.3
            /* renamed from: a */
            public Void call() throws Exception {
                new C4192ad(C4247l.this.m56357h()).m56584a(C4247l.this.m56351n(), map);
                return null;
            }
        });
    }

    /* renamed from: a */
    void m56437a() {
        this.f12437P.m56438b(new Callable<Void>() { // from class: com.crashlytics.android.core.l.4
            /* renamed from: a */
            public Void call() throws Exception {
                C4247l.this.m56349p();
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public String m56351n() {
        File[] q = m56348q();
        if (q.length > 0) {
            return m56413a(q[0]);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public String m56350o() {
        File[] q = m56348q();
        if (q.length > 1) {
            return m56413a(q[1]);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m56413a(File file) {
        return file.getName().substring(0, 35);
    }

    /* renamed from: b */
    boolean m56389b() {
        return m56366e().length > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m56416a(final C17713q qVar) {
        return ((Boolean) this.f12437P.m56439a(new Callable<Boolean>() { // from class: com.crashlytics.android.core.l.5
            /* renamed from: a */
            public Boolean call() throws Exception {
                if (C4247l.this.m56360g()) {
                    C17558d.m18063i().mo18001a(C4287m.f12538a, "Skipping session finalization because a crash has already occurred.");
                    return Boolean.FALSE;
                }
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Finalizing previously open sessions.");
                C4247l.this.m56415a(qVar, true);
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Closed all previously open sessions");
                return Boolean.TRUE;
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m56349p() throws Exception {
        Date date = new Date();
        String fVar = new C4231f(this.f12439R).toString();
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4287m.f12538a, "Opening a new session with ID " + fVar);
        m56400a(fVar, date);
        m56372c(fVar);
        m56368d(fVar);
        m56364e(fVar);
        this.f12444W.m56592a(fVar);
    }

    /* renamed from: b */
    void m56384b(C17713q qVar) throws Exception {
        m56415a(qVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m56415a(C17713q qVar, boolean z) throws Exception {
        m56388b((z ? 1 : 0) + 8);
        File[] q = m56348q();
        if (q.length <= z) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "No open sessions to be closed.");
            return;
        }
        m56361f(m56413a(q[z ? 1 : 0]));
        if (qVar == null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Unable to close session. Settings are not loaded.");
        } else {
            m56391a(q, (int) z, qVar.f56246c);
        }
    }

    /* renamed from: a */
    private void m56391a(File[] fileArr, int i, int i2) {
        C17558d.m18063i().mo18001a(C4287m.f12538a, "Closing open sessions.");
        while (i < fileArr.length) {
            File file = fileArr[i];
            String a = m56413a(file);
            AbstractC17571l i3 = C17558d.m18063i();
            i3.mo18001a(C4287m.f12538a, "Closing session: " + a);
            m56411a(file, a, i2);
            i++;
        }
    }

    /* renamed from: a */
    private void m56427a(C4232g gVar) {
        if (gVar != null) {
            try {
                gVar.m56459a();
            } catch (IOException e) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "Error closing session file stream in the presence of an exception", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56394a(Set<File> set) {
        for (File file : set) {
            m56382b(file);
        }
    }

    /* renamed from: b */
    private void m56382b(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m56382b(file2);
            }
        }
        file.delete();
    }

    /* renamed from: a */
    private void m56406a(String str) {
        for (File file : m56381b(str)) {
            file.delete();
        }
    }

    /* renamed from: b */
    private File[] m56381b(String str) {
        return m56408a(new C4286l(str));
    }

    /* renamed from: c */
    File[] m56376c() {
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, m56412a(m56356i(), f12424p));
        Collections.addAll(linkedList, m56412a(m56355j(), f12424p));
        Collections.addAll(linkedList, m56412a(m56357h(), f12424p));
        return (File[]) linkedList.toArray(new File[linkedList.size()]);
    }

    /* renamed from: d */
    File[] m56370d() {
        return m56409a(f12425q);
    }

    /* renamed from: e */
    File[] m56366e() {
        return m56408a(f12423o);
    }

    /* renamed from: q */
    private File[] m56348q() {
        File[] e = m56366e();
        Arrays.sort(e, f12426r);
        return e;
    }

    /* renamed from: a */
    private File[] m56409a(FileFilter fileFilter) {
        return m56377b(m56357h().listFiles(fileFilter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File[] m56408a(FilenameFilter filenameFilter) {
        return m56412a(m56357h(), filenameFilter);
    }

    /* renamed from: a */
    private File[] m56412a(File file, FilenameFilter filenameFilter) {
        return m56377b(file.listFiles(filenameFilter));
    }

    /* renamed from: c */
    private File[] m56373c(File file) {
        return m56377b(file.listFiles());
    }

    /* renamed from: b */
    private File[] m56377b(File[] fileArr) {
        return fileArr == null ? new File[0] : fileArr;
    }

    /* renamed from: a */
    private void m56405a(String str, int i) {
        File h = m56357h();
        C4221ay.m56501a(h, new C4276d(str + f12410b), i, f12427s);
    }

    /* renamed from: a */
    void m56435a(int i) {
        int a = i - C4221ay.m56502a(m56356i(), i, f12427s);
        C4221ay.m56501a(m56357h(), f12424p, a - C4221ay.m56502a(m56355j(), a, f12427s), f12427s);
    }

    /* renamed from: b */
    private void m56388b(int i) {
        HashSet hashSet = new HashSet();
        File[] q = m56348q();
        int min = Math.min(i, q.length);
        for (int i2 = 0; i2 < min; i2++) {
            hashSet.add(m56413a(q[i2]));
        }
        this.f12444W.m56591a(hashSet);
        m56390a(m56408a(new C4273a()), hashSet);
    }

    /* renamed from: a */
    private void m56390a(File[] fileArr, Set<String> set) {
        for (File file : fileArr) {
            String name = file.getName();
            Matcher matcher = f12397B.matcher(name);
            if (!matcher.matches()) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Deleting unknown file: " + name);
                file.delete();
            } else if (!set.contains(matcher.group(1))) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Trimming session file: " + name);
                file.delete();
            }
        }
    }

    /* renamed from: a */
    private File[] m56399a(String str, File[] fileArr, int i) {
        if (fileArr.length <= i) {
            return fileArr;
        }
        C17558d.m18063i().mo18001a(C4287m.f12538a, String.format(Locale.US, "Trimming down to %d logged exceptions.", Integer.valueOf(i)));
        m56405a(str, i);
        return m56408a(new C4276d(str + f12410b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m56363f() {
        this.f12437P.m56440a(new Runnable() { // from class: com.crashlytics.android.core.l.6
            @Override // java.lang.Runnable
            public void run() {
                C4247l lVar = C4247l.this;
                lVar.m56392a(lVar.m56408a(new C4278f()));
            }
        });
    }

    /* renamed from: a */
    void m56392a(File[] fileArr) {
        File[] a;
        final HashSet hashSet = new HashSet();
        for (File file : fileArr) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Found invalid session part file: " + file);
            hashSet.add(m56413a(file));
        }
        if (!hashSet.isEmpty()) {
            File k = m56354k();
            if (!k.exists()) {
                k.mkdir();
            }
            for (File file2 : m56408a(new FilenameFilter() { // from class: com.crashlytics.android.core.l.7
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    if (str.length() < 35) {
                        return false;
                    }
                    return hashSet.contains(str.substring(0, 35));
                }
            })) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Moving session file: " + file2);
                if (!file2.renameTo(new File(k, file2.getName()))) {
                    C17558d.m18063i().mo18001a(C4287m.f12538a, "Could not move session file. Deleting " + file2);
                    file2.delete();
                }
            }
            m56347r();
        }
    }

    /* renamed from: r */
    private void m56347r() {
        File k = m56354k();
        if (k.exists()) {
            File[] a = m56412a(k, new C4278f());
            Arrays.sort(a, Collections.reverseOrder());
            HashSet hashSet = new HashSet();
            for (int i = 0; i < a.length && hashSet.size() < 4; i++) {
                hashSet.add(m56413a(a[i]));
            }
            m56390a(m56373c(k), hashSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56432a(Context context, File file, String str) throws IOException {
        byte[] b = C4197ah.m56569b(file);
        byte[] c = C4197ah.m56567c(file);
        byte[] a = C4197ah.m56572a(file, context);
        if (b == null || b.length == 0) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo17995d(C4287m.f12538a, "No minidump data found in directory " + file);
            return;
        }
        m56367d(str, "<native-crash: minidump>");
        byte[] a2 = m56404a(str, "BeginSession.json");
        byte[] a3 = m56404a(str, "SessionApp.json");
        byte[] a4 = m56404a(str, "SessionDevice.json");
        byte[] a5 = m56404a(str, "SessionOS.json");
        byte[] a6 = C4197ah.m56573a(new C4192ad(m56357h()).m56580c(str));
        C4187ab abVar = new C4187ab(this.f12436O.m18028u(), this.f12443V, str);
        byte[] b2 = abVar.m56590b();
        abVar.m56588c();
        byte[] a7 = C4197ah.m56573a(new C4192ad(m56357h()).m56579d(str));
        File file2 = new File(this.f12441T.mo17933c(), str);
        if (!file2.mkdir()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Couldn't create native sessions directory");
            return;
        }
        m56393a(b, new File(file2, "minidump"));
        m56393a(c, new File(file2, C6639b.f21516l));
        m56393a(a, new File(file2, "binaryImages"));
        m56393a(a2, new File(file2, C17720u.f56332e));
        m56393a(a3, new File(file2, C17720u.f56329b));
        m56393a(a4, new File(file2, "device"));
        m56393a(a5, new File(file2, "os"));
        m56393a(a6, new File(file2, "user"));
        m56393a(b2, new File(file2, "logs"));
        m56393a(a7, new File(file2, "keys"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m56418a(final C4296p pVar) {
        if (pVar == null) {
            return true;
        }
        return ((Boolean) this.f12437P.m56439a(new Callable<Boolean>() { // from class: com.crashlytics.android.core.l.8
            /* renamed from: a */
            public Boolean call() throws Exception {
                File first;
                TreeSet<File> treeSet = pVar.f12574a;
                String o = C4247l.this.m56350o();
                if (!(o == null || treeSet.isEmpty() || (first = treeSet.first()) == null)) {
                    C4247l lVar = C4247l.this;
                    lVar.m56432a(lVar.f12436O.m18028u(), first, o);
                }
                C4247l.this.m56394a(treeSet);
                return Boolean.TRUE;
            }
        })).booleanValue();
    }

    /* renamed from: a */
    private void m56393a(byte[] bArr, File file) throws IOException {
        if (bArr != null && bArr.length > 0) {
            m56378b(bArr, file);
        }
    }

    /* renamed from: b */
    private void m56378b(byte[] bArr, File file) throws IOException {
        Throwable th;
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            try {
                gZIPOutputStream2.write(bArr);
                gZIPOutputStream2.finish();
                CommonUtils.m17909a(gZIPOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = gZIPOutputStream2;
                CommonUtils.m17909a(gZIPOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56396a(Date date, Thread thread, Throwable th) {
        C4232g gVar;
        Throwable th2;
        Exception e;
        String n;
        CodedOutputStream codedOutputStream = null;
        try {
            try {
                n = m56351n();
            } catch (Throwable th3) {
                th2 = th3;
                CommonUtils.m17906a(codedOutputStream, "Failed to flush to session begin file.");
                CommonUtils.m17908a((Closeable) gVar, "Failed to close fatal exception file output stream.");
                throw th2;
            }
        } catch (Exception e2) {
            e = e2;
            gVar = null;
        } catch (Throwable th4) {
            th2 = th4;
            gVar = null;
            CommonUtils.m17906a(codedOutputStream, "Failed to flush to session begin file.");
            CommonUtils.m17908a((Closeable) gVar, "Failed to close fatal exception file output stream.");
            throw th2;
        }
        if (n == null) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Tried to write a fatal exception while no session was open.", null);
            CommonUtils.m17906a((Flushable) null, "Failed to flush to session begin file.");
            CommonUtils.m17908a((Closeable) null, "Failed to close fatal exception file output stream.");
            return;
        }
        m56367d(n, th.getClass().getName());
        gVar = new C4232g(m56357h(), n + f12411c);
        try {
            codedOutputStream = CodedOutputStream.m56675a(gVar);
            m56429a(codedOutputStream, date, thread, th, "crash", true);
        } catch (Exception e3) {
            e = e3;
            C17558d.m18063i().mo17992e(C4287m.f12538a, "An error occurred in the fatal exception logger", e);
            CommonUtils.m17906a(codedOutputStream, "Failed to flush to session begin file.");
            CommonUtils.m17908a((Closeable) gVar, "Failed to close fatal exception file output stream.");
        }
        CommonUtils.m17906a(codedOutputStream, "Failed to flush to session begin file.");
        CommonUtils.m17908a((Closeable) gVar, "Failed to close fatal exception file output stream.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m56379b(Date date, Thread thread, Throwable th) {
        C4232g gVar;
        Throwable th2;
        Exception e;
        CodedOutputStream a;
        String n = m56351n();
        CodedOutputStream codedOutputStream = null;
        if (n == null) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Tried to write a non-fatal exception while no session was open.", null);
            return;
        }
        m56371c(n, th.getClass().getName());
        try {
            try {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Crashlytics is logging non-fatal exception \"" + th + "\" from thread " + thread.getName());
                gVar = new C4232g(m56357h(), n + f12410b + CommonUtils.m17921a(this.f12435N.getAndIncrement()));
                try {
                    a = CodedOutputStream.m56675a(gVar);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                C4247l lVar = this;
                lVar.m56429a(a, date, thread, th, "error", false);
                CommonUtils.m17906a(a, "Failed to flush to non-fatal file.");
                codedOutputStream = lVar;
            } catch (Exception e3) {
                e = e3;
                codedOutputStream = a;
                C17558d.m18063i().mo17992e(C4287m.f12538a, "An error occurred in the non-fatal exception logger", e);
                CommonUtils.m17906a(codedOutputStream, "Failed to flush to non-fatal file.");
                codedOutputStream = codedOutputStream;
                CommonUtils.m17908a((Closeable) gVar, "Failed to close non-fatal file output stream.");
                m56405a(n, 64);
            } catch (Throwable th4) {
                th2 = th4;
                codedOutputStream = a;
                CommonUtils.m17906a(codedOutputStream, "Failed to flush to non-fatal file.");
                CommonUtils.m17908a((Closeable) gVar, "Failed to close non-fatal file output stream.");
                throw th2;
            }
        } catch (Exception e4) {
            e = e4;
            gVar = null;
        } catch (Throwable th5) {
            th2 = th5;
            gVar = null;
        }
        CommonUtils.m17908a((Closeable) gVar, "Failed to close non-fatal file output stream.");
        try {
            m56405a(n, 64);
        } catch (Exception e5) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "An error occurred when trimming non-fatal files.", e5);
        }
    }

    /* renamed from: a */
    private void m56403a(String str, String str2, AbstractC4274b bVar) throws Exception {
        Throwable th;
        C4232g gVar;
        CodedOutputStream codedOutputStream = null;
        try {
            gVar = new C4232g(m56357h(), str + str2);
            try {
                codedOutputStream = CodedOutputStream.m56675a(gVar);
                bVar.mo56336a(codedOutputStream);
                CommonUtils.m17906a(codedOutputStream, "Failed to flush to session " + str2 + " file.");
                CommonUtils.m17908a((Closeable) gVar, "Failed to close session " + str2 + " file.");
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17906a(codedOutputStream, "Failed to flush to session " + str2 + " file.");
                CommonUtils.m17908a((Closeable) gVar, "Failed to close session " + str2 + " file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            gVar = null;
        }
    }

    /* renamed from: a */
    private void m56402a(String str, String str2, AbstractC4277e eVar) throws Exception {
        Throwable th;
        FileOutputStream fileOutputStream = null;
        try {
            File h = m56357h();
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(h, str + str2));
            try {
                eVar.mo56335a(fileOutputStream2);
                CommonUtils.m17908a((Closeable) fileOutputStream2, "Failed to close " + str2 + " file.");
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                CommonUtils.m17908a((Closeable) fileOutputStream, "Failed to close " + str2 + " file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private byte[] m56404a(String str, String str2) {
        File h = m56357h();
        return C4197ah.m56573a(new File(h, str + str2));
    }

    /* renamed from: a */
    private void m56400a(final String str, Date date) throws Exception {
        final String format = String.format(Locale.US, f12402G, this.f12436O.mo18019a());
        final long time = date.getTime() / 1000;
        m56403a(str, f12415g, new AbstractC4274b() { // from class: com.crashlytics.android.core.l.9
            @Override // com.crashlytics.android.core.C4247l.AbstractC4274b
            /* renamed from: a */
            public void mo56336a(CodedOutputStream codedOutputStream) throws Exception {
                C4214ar.m56533a(codedOutputStream, str, format, time);
            }
        });
        m56402a(str, "BeginSession.json", new C424910(str, format, time));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$10 */
    /* loaded from: classes2.dex */
    public class C424910 implements AbstractC4277e {

        /* renamed from: a */
        final /* synthetic */ String f12453a;

        /* renamed from: b */
        final /* synthetic */ String f12454b;

        /* renamed from: c */
        final /* synthetic */ long f12455c;

        C424910(String str, String str2, long j) {
            this.f12453a = str;
            this.f12454b = str2;
            this.f12455c = j;
        }

        @Override // com.crashlytics.android.core.C4247l.AbstractC4277e
        /* renamed from: a */
        public void mo56335a(FileOutputStream fileOutputStream) throws Exception {
            fileOutputStream.write(new JSONObject(new HashMap<String, Object>() { // from class: com.crashlytics.android.core.CrashlyticsController$18$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    put("session_id", C4247l.C424910.this.f12453a);
                    put("generator", C4247l.C424910.this.f12454b);
                    put("started_at_seconds", Long.valueOf(C4247l.C424910.this.f12455c));
                }
            }).toString().getBytes());
        }
    }

    /* renamed from: c */
    private void m56372c(String str) throws Exception {
        final String c = this.f12439R.m17857c();
        final String str2 = this.f12442U.f12262e;
        final String str3 = this.f12442U.f12263f;
        final String b = this.f12439R.m17860b();
        final int id = DeliveryMechanism.determineFrom(this.f12442U.f12260c).getId();
        m56403a(str, f12412d, new AbstractC4274b() { // from class: com.crashlytics.android.core.l.11
            @Override // com.crashlytics.android.core.C4247l.AbstractC4274b
            /* renamed from: a */
            public void mo56336a(CodedOutputStream codedOutputStream) throws Exception {
                C4214ar.m56531a(codedOutputStream, c, C4247l.this.f12442U.f12258a, str2, str3, b, id, C4247l.this.f12449ab);
            }
        });
        m56402a(str, "SessionApp.json", new C425213(c, str2, str3, b, id));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$13 */
    /* loaded from: classes2.dex */
    public class C425213 implements AbstractC4277e {

        /* renamed from: a */
        final /* synthetic */ String f12463a;

        /* renamed from: b */
        final /* synthetic */ String f12464b;

        /* renamed from: c */
        final /* synthetic */ String f12465c;

        /* renamed from: d */
        final /* synthetic */ String f12466d;

        /* renamed from: e */
        final /* synthetic */ int f12467e;

        C425213(String str, String str2, String str3, String str4, int i) {
            this.f12463a = str;
            this.f12464b = str2;
            this.f12465c = str3;
            this.f12466d = str4;
            this.f12467e = i;
        }

        @Override // com.crashlytics.android.core.C4247l.AbstractC4277e
        /* renamed from: a */
        public void mo56335a(FileOutputStream fileOutputStream) throws Exception {
            fileOutputStream.write(new JSONObject(new HashMap<String, Object>() { // from class: com.crashlytics.android.core.CrashlyticsController$20$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    put("app_identifier", C4247l.C425213.this.f12463a);
                    put("api_key", C4247l.this.f12442U.f12258a);
                    put(C16041ao.f49891s, C4247l.C425213.this.f12464b);
                    put("version_name", C4247l.C425213.this.f12465c);
                    put("install_uuid", C4247l.C425213.this.f12466d);
                    put("delivery_mechanism", Integer.valueOf(C4247l.C425213.this.f12467e));
                    put("unity_version", TextUtils.isEmpty(C4247l.this.f12449ab) ? "" : C4247l.this.f12449ab);
                }
            }).toString().getBytes());
        }
    }

    /* renamed from: d */
    private void m56368d(String str) throws Exception {
        final boolean h = CommonUtils.m17875h(this.f12436O.m18028u());
        m56403a(str, f12413e, new AbstractC4274b() { // from class: com.crashlytics.android.core.l.14
            @Override // com.crashlytics.android.core.C4247l.AbstractC4274b
            /* renamed from: a */
            public void mo56336a(CodedOutputStream codedOutputStream) throws Exception {
                C4214ar.m56530a(codedOutputStream, Build.VERSION.RELEASE, Build.VERSION.CODENAME, h);
            }
        });
        m56402a(str, "SessionOS.json", new C425415(h));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$15 */
    /* loaded from: classes2.dex */
    public class C425415 implements AbstractC4277e {

        /* renamed from: a */
        final /* synthetic */ boolean f12471a;

        C425415(boolean z) {
            this.f12471a = z;
        }

        @Override // com.crashlytics.android.core.C4247l.AbstractC4277e
        /* renamed from: a */
        public void mo56335a(FileOutputStream fileOutputStream) throws Exception {
            fileOutputStream.write(new JSONObject(new HashMap<String, Object>() { // from class: com.crashlytics.android.core.CrashlyticsController$22$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    put("version", Build.VERSION.RELEASE);
                    put("build_version", Build.VERSION.CODENAME);
                    put("is_rooted", Boolean.valueOf(C4247l.C425415.this.f12471a));
                }
            }).toString().getBytes());
        }
    }

    /* renamed from: e */
    private void m56364e(String str) throws Exception {
        Context u = this.f12436O.m18028u();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        final int a = CommonUtils.m17922a();
        final int availableProcessors = Runtime.getRuntime().availableProcessors();
        final long b = CommonUtils.m17895b();
        final long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        final boolean g = CommonUtils.m17876g(u);
        final Map<IdManager.DeviceIdentifierType, String> h = this.f12439R.m17852h();
        final int i = CommonUtils.m17874i(u);
        m56403a(str, f12414f, new AbstractC4274b() { // from class: com.crashlytics.android.core.l.16
            @Override // com.crashlytics.android.core.C4247l.AbstractC4274b
            /* renamed from: a */
            public void mo56336a(CodedOutputStream codedOutputStream) throws Exception {
                C4214ar.m56540a(codedOutputStream, a, Build.MODEL, availableProcessors, b, blockCount, g, h, i, Build.MANUFACTURER, Build.PRODUCT);
            }
        });
        m56402a(str, "SessionDevice.json", new C425617(a, availableProcessors, b, blockCount, g, h, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.crashlytics.android.core.l$17 */
    /* loaded from: classes2.dex */
    public class C425617 implements AbstractC4277e {

        /* renamed from: a */
        final /* synthetic */ int f12481a;

        /* renamed from: b */
        final /* synthetic */ int f12482b;

        /* renamed from: c */
        final /* synthetic */ long f12483c;

        /* renamed from: d */
        final /* synthetic */ long f12484d;

        /* renamed from: e */
        final /* synthetic */ boolean f12485e;

        /* renamed from: f */
        final /* synthetic */ Map f12486f;

        /* renamed from: g */
        final /* synthetic */ int f12487g;

        C425617(int i, int i2, long j, long j2, boolean z, Map map, int i3) {
            this.f12481a = i;
            this.f12482b = i2;
            this.f12483c = j;
            this.f12484d = j2;
            this.f12485e = z;
            this.f12486f = map;
            this.f12487g = i3;
        }

        @Override // com.crashlytics.android.core.C4247l.AbstractC4277e
        /* renamed from: a */
        public void mo56335a(FileOutputStream fileOutputStream) throws Exception {
            fileOutputStream.write(new JSONObject(new HashMap<String, Object>() { // from class: com.crashlytics.android.core.CrashlyticsController$24$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    put("arch", Integer.valueOf(C4247l.C425617.this.f12481a));
                    put("build_model", Build.MODEL);
                    put("available_processors", Integer.valueOf(C4247l.C425617.this.f12482b));
                    put("total_ram", Long.valueOf(C4247l.C425617.this.f12483c));
                    put("disk_space", Long.valueOf(C4247l.C425617.this.f12484d));
                    put("is_emulator", Boolean.valueOf(C4247l.C425617.this.f12485e));
                    put("ids", C4247l.C425617.this.f12486f);
                    put(TransferTable.f7661e, Integer.valueOf(C4247l.C425617.this.f12487g));
                    put("build_manufacturer", Build.MANUFACTURER);
                    put("build_product", Build.PRODUCT);
                }
            }).toString().getBytes());
        }
    }

    /* renamed from: f */
    private void m56361f(String str) throws Exception {
        final C4220ax g = m56358g(str);
        m56403a(str, f12409a, new AbstractC4274b() { // from class: com.crashlytics.android.core.l.18
            @Override // com.crashlytics.android.core.C4247l.AbstractC4274b
            /* renamed from: a */
            public void mo56336a(CodedOutputStream codedOutputStream) throws Exception {
                C4214ar.m56532a(codedOutputStream, g.f12346b, g.f12347c, g.f12348d);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* renamed from: a */
    private void m56429a(CodedOutputStream codedOutputStream, Date date, Thread thread, Throwable th, String str, boolean z) throws Exception {
        Thread[] threadArr;
        ?? r6;
        TreeMap treeMap;
        Map<String, String> map;
        C4218av avVar = new C4218av(th, this.f12448aa);
        Context u = this.f12436O.m18028u();
        long time = date.getTime() / 1000;
        Float c = CommonUtils.m17886c(u);
        int a = CommonUtils.m17910a(u, this.f12447Z.m56254b());
        boolean d = CommonUtils.m17882d(u);
        int i = u.getResources().getConfiguration().orientation;
        long b = CommonUtils.m17895b() - CommonUtils.m17893b(u);
        long c2 = CommonUtils.m17884c(Environment.getDataDirectory().getPath());
        ActivityManager.RunningAppProcessInfo a2 = CommonUtils.m17901a(u.getPackageName(), u);
        LinkedList linkedList = new LinkedList();
        StackTraceElement[] stackTraceElementArr = avVar.f12343c;
        String str2 = this.f12442U.f12259b;
        String c3 = this.f12439R.m17857c();
        int i2 = 0;
        if (z) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            Thread[] threadArr2 = new Thread[allStackTraces.size()];
            for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                threadArr2[i2] = entry.getKey();
                linkedList.add(this.f12448aa.mo56505a(entry.getValue()));
                i2++;
            }
            r6 = 1;
            threadArr = threadArr2;
        } else {
            r6 = 1;
            threadArr = new Thread[0];
        }
        if (!CommonUtils.m17911a(u, f12407L, (boolean) r6)) {
            map = new TreeMap<>();
        } else {
            map = this.f12436O.m56298h();
            if (map != null && map.size() > r6) {
                treeMap = new TreeMap(map);
                C4214ar.m56539a(codedOutputStream, time, str, avVar, thread, stackTraceElementArr, threadArr, linkedList, treeMap, this.f12444W, a2, i, c3, str2, c, a, d, b, c2);
            }
        }
        treeMap = map;
        C4214ar.m56539a(codedOutputStream, time, str, avVar, thread, stackTraceElementArr, threadArr, linkedList, treeMap, this.f12444W, a2, i, c3, str2, c, a, d, b, c2);
    }

    /* renamed from: a */
    private void m56411a(File file, String str, int i) {
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo18001a(C4287m.f12538a, "Collecting session parts for ID " + str);
        File[] a = m56408a(new C4276d(str + f12411c));
        boolean z = a != null && a.length > 0;
        C17558d.m18063i().mo18001a(C4287m.f12538a, String.format(Locale.US, "Session %s has fatal exception: %s", str, Boolean.valueOf(z)));
        File[] a2 = m56408a(new C4276d(str + f12410b));
        boolean z2 = a2 != null && a2.length > 0;
        C17558d.m18063i().mo18001a(C4287m.f12538a, String.format(Locale.US, "Session %s has non-fatal exceptions: %s", str, Boolean.valueOf(z2)));
        if (z || z2) {
            m56410a(file, str, m56399a(str, a2, i), z ? a[0] : null);
        } else {
            AbstractC17571l i3 = C17558d.m18063i();
            i3.mo18001a(C4287m.f12538a, "No events present for session ID " + str);
        }
        AbstractC17571l i4 = C17558d.m18063i();
        i4.mo18001a(C4287m.f12538a, "Removing session part files for ID " + str);
        m56406a(str);
    }

    /* renamed from: a */
    private void m56410a(File file, String str, File[] fileArr, File file2) {
        C4232g gVar;
        Throwable th;
        Exception e;
        boolean z = file2 != null;
        File i = z ? m56356i() : m56355j();
        if (!i.exists()) {
            i.mkdirs();
        }
        CodedOutputStream codedOutputStream = null;
        try {
            gVar = new C4232g(i, str);
            try {
                try {
                    codedOutputStream = CodedOutputStream.m56675a(gVar);
                    C17558d.m18063i().mo18001a(C4287m.f12538a, "Collecting SessionStart data for session ID " + str);
                    m56431a(codedOutputStream, file);
                    codedOutputStream.m56682a(4, new Date().getTime() / 1000);
                    codedOutputStream.m56679a(5, z);
                    codedOutputStream.m56650c(11, 1);
                    codedOutputStream.m56644d(12, 3);
                    m56430a(codedOutputStream, str);
                    m56428a(codedOutputStream, fileArr, str);
                    if (z) {
                        m56431a(codedOutputStream, file2);
                    }
                    CommonUtils.m17906a(codedOutputStream, "Error flushing session file stream");
                    CommonUtils.m17908a((Closeable) gVar, "Failed to close CLS file");
                } catch (Exception e2) {
                    e = e2;
                    C17558d.m18063i().mo17992e(C4287m.f12538a, "Failed to write session file for session ID: " + str, e);
                    CommonUtils.m17906a(codedOutputStream, "Error flushing session file stream");
                    m56427a(gVar);
                }
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17906a(codedOutputStream, "Error flushing session file stream");
                CommonUtils.m17908a((Closeable) gVar, "Failed to close CLS file");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            gVar = null;
        } catch (Throwable th3) {
            th = th3;
            gVar = null;
            CommonUtils.m17906a(codedOutputStream, "Error flushing session file stream");
            CommonUtils.m17908a((Closeable) gVar, "Failed to close CLS file");
            throw th;
        }
    }

    /* renamed from: a */
    private static void m56428a(CodedOutputStream codedOutputStream, File[] fileArr, String str) {
        Arrays.sort(fileArr, CommonUtils.f55867r);
        for (File file : fileArr) {
            try {
                C17558d.m18063i().mo18001a(C4287m.f12538a, String.format(Locale.US, "Found Non Fatal for session ID %s in %s ", str, file.getName()));
                m56431a(codedOutputStream, file);
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "Error writting non-fatal to session.", e);
            }
        }
    }

    /* renamed from: a */
    private void m56430a(CodedOutputStream codedOutputStream, String str) throws IOException {
        String[] strArr;
        for (String str2 : f12408M) {
            File[] a = m56408a(new C4276d(str + str2 + C4232g.f12371a));
            if (a.length == 0) {
                C17558d.m18063i().mo17992e(C4287m.f12538a, "Can't find " + str2 + " data for session ID " + str, null);
            } else {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Collecting " + str2 + " data for session ID " + str);
                m56431a(codedOutputStream, a[0]);
            }
        }
    }

    /* renamed from: a */
    private static void m56431a(CodedOutputStream codedOutputStream, File file) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        if (!file.exists()) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Tried to include a file that doesn't exist: " + file.getName(), null);
            return;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                m56407a(fileInputStream, codedOutputStream, (int) file.length());
                CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close file input stream.");
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17908a((Closeable) fileInputStream, "Failed to close file input stream.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    private static void m56407a(InputStream inputStream, CodedOutputStream codedOutputStream, int i) throws IOException {
        int read;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < bArr.length && (read = inputStream.read(bArr, i2, bArr.length - i2)) >= 0) {
            i2 += read;
        }
        codedOutputStream.m56654b(bArr);
    }

    /* renamed from: g */
    private C4220ax m56358g(String str) {
        if (m56360g()) {
            return new C4220ax(this.f12436O.m56296k(), this.f12436O.m56294m(), this.f12436O.m56295l());
        }
        return new C4192ad(m56357h()).m56586a(str);
    }

    /* renamed from: g */
    boolean m56360g() {
        C4299s sVar = this.f12452ae;
        return sVar != null && sVar.m56272a();
    }

    /* renamed from: h */
    File m56357h() {
        return this.f12441T.mo17933c();
    }

    /* renamed from: i */
    File m56356i() {
        return new File(m56357h(), f12433y);
    }

    /* renamed from: j */
    File m56355j() {
        return new File(m56357h(), f12432x);
    }

    /* renamed from: k */
    File m56354k() {
        return new File(m56357h(), f12434z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56414a(C17719t tVar) {
        if (tVar.f56261d.f56232e && this.f12450ac.mo56269a()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Registered Firebase Analytics event listener");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m56353l() {
        this.f12447Z.m56256a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m56383b(C17719t tVar) {
        return tVar != null && tVar.f56261d.f56228a && !this.f12440S.m56561a();
    }

    /* renamed from: b */
    private AbstractC4303u m56380b(String str, String str2) {
        String b = CommonUtils.m17891b(this.f12436O.m18028u(), f12398C);
        return new C4234h(new C4306w(this.f12436O, b, str, this.f12438Q), new C4196ag(this.f12436O, b, str2, this.f12438Q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m56374c(C17719t tVar) {
        if (tVar == null) {
            C17558d.m18063i().mo17995d(C4287m.f12538a, "Cannot send reports. Settings are unavailable.");
            return;
        }
        Context u = this.f12436O.m18028u();
        C4208aq aqVar = new C4208aq(this.f12442U.f12258a, m56380b(tVar.f56258a.f56203g, tVar.f56258a.f56204h), this.f12445X, this.f12446Y);
        for (File file : m56376c()) {
            this.f12437P.m56440a(new RunnableC4285k(u, new C4215as(file, f12400E), aqVar));
        }
    }

    /* renamed from: c */
    private static void m56371c(String str, String str2) {
        C4144b bVar = (C4144b) C17558d.m18081a(C4144b.class);
        if (bVar == null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Answers is not available");
        } else {
            bVar.m56804a(new AbstractC17619i.C17621b(str, str2));
        }
    }

    /* renamed from: d */
    private static void m56367d(String str, String str2) {
        C4144b bVar = (C4144b) C17558d.m18081a(C4144b.class);
        if (bVar == null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Answers is not available");
        } else {
            bVar.m56805a(new AbstractC17619i.C17620a(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56434a(long j) {
        if (m56346s()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
        } else if (this.f12451ad != null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Logging Crashlytics event to Firebase");
            Bundle bundle = new Bundle();
            bundle.putInt(f12421m, 1);
            bundle.putInt(f12418j, 1);
            bundle.putLong("timestamp", j);
            this.f12451ad.mo56747a(f12422n, f12420l, bundle);
        } else {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
        }
    }

    /* renamed from: s */
    private boolean m56346s() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: com.crashlytics.android.core.l$j */
    /* loaded from: classes2.dex */
    private final class C4284j implements C4208aq.AbstractC4210b {
        private C4284j() {
        }

        @Override // com.crashlytics.android.core.C4208aq.AbstractC4210b
        /* renamed from: a */
        public boolean mo56327a() {
            return C4247l.this.m56360g();
        }
    }

    /* renamed from: com.crashlytics.android.core.l$i */
    /* loaded from: classes2.dex */
    private final class C4283i implements C4208aq.AbstractC4211c {
        private C4283i() {
        }

        @Override // com.crashlytics.android.core.C4208aq.AbstractC4211c
        /* renamed from: a */
        public File[] mo56330a() {
            return C4247l.this.m56376c();
        }

        @Override // com.crashlytics.android.core.C4208aq.AbstractC4211c
        /* renamed from: b */
        public File[] mo56329b() {
            return C4247l.this.m56354k().listFiles();
        }

        @Override // com.crashlytics.android.core.C4208aq.AbstractC4211c
        /* renamed from: c */
        public File[] mo56328c() {
            return C4247l.this.m56370d();
        }
    }

    /* renamed from: com.crashlytics.android.core.l$h */
    /* loaded from: classes2.dex */
    private static final class C4280h implements C4208aq.AbstractC4212d {

        /* renamed from: a */
        private final AbstractC17568i f12526a;

        /* renamed from: b */
        private final C4200ak f12527b;

        /* renamed from: c */
        private final C17712p f12528c;

        public C4280h(AbstractC17568i iVar, C4200ak akVar, C17712p pVar) {
            this.f12526a = iVar;
            this.f12527b = akVar;
            this.f12528c = pVar;
        }

        @Override // com.crashlytics.android.core.C4208aq.AbstractC4212d
        /* renamed from: a */
        public boolean mo56333a() {
            Activity b = this.f12526a.m18027v().m18077b();
            if (b == null || b.isFinishing()) {
                return true;
            }
            final C4236i a = C4236i.m56454a(b, this.f12528c, new C4236i.AbstractC4240a() { // from class: com.crashlytics.android.core.l.h.1
                @Override // com.crashlytics.android.core.C4236i.AbstractC4240a
                /* renamed from: a */
                public void mo56331a(boolean z) {
                    C4280h.this.f12527b.m56559a(z);
                }
            });
            b.runOnUiThread(new Runnable() { // from class: com.crashlytics.android.core.l.h.2
                @Override // java.lang.Runnable
                public void run() {
                    a.m56456a();
                }
            });
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Waiting for user opt-in.");
            a.m56452b();
            return a.m56451c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.l$k */
    /* loaded from: classes2.dex */
    public static final class RunnableC4285k implements Runnable {

        /* renamed from: a */
        private final Context f12534a;

        /* renamed from: b */
        private final Report f12535b;

        /* renamed from: c */
        private final C4208aq f12536c;

        public RunnableC4285k(Context context, Report report, C4208aq aqVar) {
            this.f12534a = context;
            this.f12535b = report;
            this.f12536c = aqVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CommonUtils.m17868o(this.f12534a)) {
                C17558d.m18063i().mo18001a(C4287m.f12538a, "Attempting to send crash report at time of crash...");
                this.f12536c.m56550a(this.f12535b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.crashlytics.android.core.l$g */
    /* loaded from: classes2.dex */
    public static final class C4279g implements C4187ab.AbstractC4189a {

        /* renamed from: a */
        private static final String f12524a = "log-files";

        /* renamed from: b */
        private final AbstractC17599a f12525b;

        public C4279g(AbstractC17599a aVar) {
            this.f12525b = aVar;
        }

        @Override // com.crashlytics.android.core.C4187ab.AbstractC4189a
        /* renamed from: a */
        public File mo56334a() {
            File file = new File(this.f12525b.mo17933c(), f12524a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    /* renamed from: com.crashlytics.android.core.l$c */
    /* loaded from: classes2.dex */
    private static final class C4275c implements C4299s.AbstractC4301b {
        private C4275c() {
        }

        @Override // com.crashlytics.android.core.C4299s.AbstractC4301b
        /* renamed from: a */
        public C17719t mo56270a() {
            return C17714r.m17441a().m17435c();
        }
    }
}
