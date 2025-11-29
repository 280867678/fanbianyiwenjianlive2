package tencent.p740x3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p676v1.C5708a;
import tencent.p709w3.AbstractC6048c;
import tencent.p709w3.AbstractC6050e;
import tencent.p709w3.C6051f;
import tencent.p709w3.EnumC6049d;
import tencent.p740x3.C6355b7;
import tencent.p740x3.C6372d;
import tencent.p740x3.C6506n2;
import tencent.p740x3.C6591s6;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.a */
/* loaded from: classes.dex */
public final class C6325a extends C6543p2 {

    /* renamed from: j */
    public static AtomicBoolean f24088j = new AtomicBoolean(false);

    /* renamed from: k */
    public static C6325a f24089k = null;

    /* renamed from: i */
    public List<AbstractC6050e> f24090i;

    /* renamed from: tencent.x3.a$a */
    /* loaded from: classes.dex */
    public class C6326a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ String f24091a;

        /* renamed from: b */
        public final /* synthetic */ C6666y3.EnumC6667a f24092b;

        /* renamed from: c */
        public final /* synthetic */ Map f24093c;

        /* renamed from: d */
        public final /* synthetic */ boolean f24094d;

        /* renamed from: e */
        public final /* synthetic */ boolean f24095e;

        /* renamed from: f */
        public final /* synthetic */ long f24096f;

        /* renamed from: g */
        public final /* synthetic */ long f24097g;

        public C6326a(C6325a aVar, String str, C6666y3.EnumC6667a aVar2, Map map, boolean z, boolean z2, long j, long j2) {
            this.f24091a = str;
            this.f24092b = aVar2;
            this.f24093c = map;
            this.f24094d = z;
            this.f24095e = z2;
            this.f24096f = j;
            this.f24097g = j2;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            HashMap hashMap;
            String str = this.f24091a;
            C6666y3.EnumC6667a aVar = this.f24092b;
            Map map = this.f24093c;
            boolean z = this.f24094d;
            boolean z2 = this.f24095e;
            long j = this.f24096f;
            long j2 = this.f24097g;
            AtomicInteger atomicInteger = C6649x3.f24817e;
            if (map.size() > 10) {
                hashMap = new HashMap();
                hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
                map.clear();
            } else {
                hashMap = null;
            }
            String e = C5708a.m2899e(str);
            int incrementAndGet = C6649x3.f24817e.incrementAndGet();
            ArrayList arrayList = new ArrayList();
            C6555q2.m1529a().m1528b(new C6649x3(new C6666y3(C5708a.m2863w(C5708a.m2899e(e)), incrementAndGet, aVar, C6666y3.m1473b(map, arrayList), hashMap != null ? C6666y3.m1473b(hashMap, arrayList) : new HashMap(), z, z2, j, j2, 0L)));
        }
    }

    /* renamed from: tencent.x3.a$b */
    /* loaded from: classes.dex */
    public class C6327b extends AbstractRunnableC6484l2 {
        public C6327b(C6325a aVar, long j, AbstractC6048c cVar) {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6469j7.m1580a().f24363k.f24334m = 10000L;
            Objects.requireNonNull(C6469j7.m1580a().f24363k);
        }
    }

    /* renamed from: tencent.x3.a$c */
    /* loaded from: classes.dex */
    public class C6328c extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ String f24098a;

        /* renamed from: b */
        public final /* synthetic */ long f24099b;

        /* renamed from: c */
        public final /* synthetic */ String f24100c;

        /* renamed from: d */
        public final /* synthetic */ Throwable f24101d;

        /* renamed from: e */
        public final /* synthetic */ Map f24102e;

        public C6328c(C6325a aVar, String str, long j, String str2, Throwable th, Map map) {
            this.f24098a = str;
            this.f24099b = j;
            this.f24100c = str2;
            this.f24101d = th;
            this.f24102e = map;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            Map<String, String> a = C6602t7.m1514a();
            C6357c cVar = C6469j7.m1580a().f24358f;
            String str = this.f24098a;
            long j = this.f24099b;
            String str2 = this.f24100c;
            String name = this.f24101d.getClass().getName();
            Throwable th = this.f24101d;
            Map map = this.f24102e;
            Objects.requireNonNull(cVar);
            cVar.mo1542e(new C6452i7(cVar, new C6344b(str, j, str2, name, th, a, map, Collections.emptyList())));
        }
    }

    /* renamed from: tencent.x3.a$d */
    /* loaded from: classes.dex */
    public class C6329d extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ Context f24103a;

        /* renamed from: b */
        public final /* synthetic */ List f24104b;

        public C6329d(C6325a aVar, Context context, List list) {
            this.f24103a = context;
            this.f24104b = list;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            ArrayList arrayList;
            C6555q2 a = C6555q2.m1529a();
            a.f24556c.mo1483a();
            a.f24554a.f24672a.f24115a.m1611j(null);
            C6355b7 b7Var = a.f24555b;
            File[] listFiles = new File(C5708a.m2865v()).listFiles();
            if (listFiles != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isFile()) {
                        listFiles[i].getName();
                    } else if (listFiles[i].isDirectory()) {
                        listFiles[i].getName();
                    }
                }
            }
            System.out.println();
            int length = listFiles.length;
            List asList = Arrays.asList(listFiles);
            Objects.requireNonNull(b7Var);
            if (!(asList == null || asList.size() == 0)) {
                b7Var.mo1542e(new C6371c7(b7Var, asList));
            }
            b7Var.mo1542e(new C6355b7.C6356a(b7Var));
            synchronized (C5708a.class) {
                if (!C5708a.f21683a) {
                    try {
                        C6505n1.m1567b(Class.forName("com.flurry.android.bridge.FlurryBridgeModule"));
                    } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                    }
                    C5708a.f21683a = true;
                }
            }
            Context context = this.f24103a;
            Map<Class<? extends AbstractC6525o1>, C6492m1> map = C6505n1.f24436b;
            synchronized (map) {
                arrayList = new ArrayList(map.values());
                C6505n1.f24437c = arrayList;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C6492m1 m1Var = (C6492m1) it.next();
                "registration ".concat(String.valueOf(m1Var));
                try {
                    Class<? extends AbstractC6525o1> cls = m1Var.f24407a;
                    if (cls != null) {
                        AbstractC6525o1 newInstance = cls.newInstance();
                        newInstance.m1547a(context);
                        C6505n1.f24438d.put(m1Var.f24407a, newInstance);
                    }
                } catch (Exception e) {
                    String str = "Flurry Module for class " + m1Var.f24407a + " is not available:";
                    Log.getStackTraceString(e);
                }
            }
            List<AbstractC6050e> list = this.f24104b;
            synchronized (C5708a.class) {
                if (!C5708a.f21684b) {
                    if (list != null) {
                        for (AbstractC6050e eVar : list) {
                            C6505n1.m1568a((AbstractC6525o1) eVar);
                        }
                    }
                    C5708a.f21684b = true;
                }
            }
            Context context2 = this.f24103a;
            synchronized (C5708a.class) {
                C6505n1.m1566c(context2);
            }
        }
    }

    /* renamed from: tencent.x3.a$e */
    /* loaded from: classes.dex */
    public class C6330e extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ int f24105a;

        /* renamed from: b */
        public final /* synthetic */ Context f24106b;

        public C6330e(C6325a aVar, int i, Context context) {
            this.f24105a = i;
            this.f24106b = context;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            int i = this.f24105a;
            int i2 = C6051f.f23247a;
            if (i != 0) {
                C6634w1.m1498a().m1497b(this.f24106b, null);
            }
            if ((this.f24105a & 1) == 1) {
                C6618v1 a = C6618v1.m1510a();
                a.f24704f = true;
                if (a.f24705g) {
                    a.m1508c();
                }
            }
            if ((this.f24105a & 2) == 2) {
                C6677z1.m1466a().f24884d = true;
            }
        }
    }

    /* renamed from: tencent.x3.a$f */
    /* loaded from: classes.dex */
    public class C6331f extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ String f24107a;

        /* renamed from: b */
        public final /* synthetic */ String f24108b;

        public C6331f(C6325a aVar, String str, String str2) {
            this.f24107a = str;
            this.f24108b = str2;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            String str = this.f24107a;
            String str2 = this.f24108b;
            AtomicInteger atomicInteger = C6577r6.f24609e;
            C6555q2.m1529a().m1528b(new C6577r6(new C6591s6(C6577r6.f24609e.incrementAndGet(), SystemClock.elapsedRealtime(), str, str2 == null ? Collections.emptyList() : Collections.singletonList(str2), C6591s6.EnumC6592a.Assign)));
        }
    }

    /* renamed from: tencent.x3.a$g */
    /* loaded from: classes.dex */
    public class C6332g extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ boolean f24109a;

        public C6332g(C6325a aVar, boolean z) {
            this.f24109a = z;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6550p7 p7Var = C6469j7.m1580a().f24368p;
            p7Var.mo1542e(new C6452i7(p7Var, new C6533o7(this.f24109a ? 2 : 1)));
        }
    }

    /* renamed from: tencent.x3.a$h */
    /* loaded from: classes.dex */
    public class C6333h extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ boolean f24110a;

        public C6333h(C6325a aVar, boolean z, boolean z2) {
            this.f24110a = z;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            String str;
            int i;
            String str2;
            Map<String, List<String>> a;
            int identifier;
            C6372d dVar = C6469j7.m1580a().f24360h;
            String b = C6595t0.m1516a().m1515b();
            boolean z = this.f24110a;
            dVar.f24161j = b;
            dVar.f24162k = z;
            dVar.mo1542e(new C6372d.C6376c());
            String property = System.getProperty("os.arch");
            if (TextUtils.isEmpty(property)) {
                property = "";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("device.model", Build.MODEL);
            hashMap.put("build.brand", Build.BRAND);
            hashMap.put("build.id", Build.ID);
            hashMap.put("version.release", Build.VERSION.RELEASE);
            hashMap.put("build.device", Build.DEVICE);
            hashMap.put("build.product", Build.PRODUCT);
            synchronized (C6606u0.class) {
                if (C6606u0.f24668a == null) {
                    C6606u0.f24668a = new C6606u0();
                }
            }
            Context context = C6431h0.f24264a;
            hashMap.put("proguard.build.uuid", (context == null || (identifier = context.getResources().getIdentifier("com.flurry.crash.map_id", "string", context.getPackageName())) == 0) ? "" : context.getResources().getString(identifier));
            hashMap.put("device.arch", property);
            C6555q2.m1529a().m1528b(new C6559q5(new C6576r5(hashMap)));
            C6633w0 a2 = C6633w0.m1499a();
            synchronized (a2) {
                str = null;
                i = 0;
                if (!TextUtils.isEmpty(null)) {
                    str2 = null;
                } else if (!TextUtils.isEmpty(a2.f24788a)) {
                    str2 = a2.f24788a;
                } else {
                    Context context2 = C6431h0.f24264a;
                    PackageInfo packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
                    String str3 = packageInfo.versionName;
                    if (str3 != null) {
                        str2 = str3;
                    } else {
                        int i2 = packageInfo.versionCode;
                        str2 = i2 != 0 ? Integer.toString(i2) : "Unknown";
                    }
                    a2.f24788a = str2;
                }
            }
            Objects.requireNonNull(C6633w0.m1499a());
            if (TextUtils.isEmpty(null)) {
                str = "";
            }
            Context context3 = C6431h0.f24264a;
            try {
                i = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
            C6555q2.m1529a().m1528b(new C6421g5(new C6438h5(str2, str, String.valueOf(i), C5708a.m2901d(C6431h0.f24264a))));
            C6555q2.m1529a().m1528b(new C6590s5(new C6600t5("13010000")));
            C6393e1 e1Var = new C6393e1();
            synchronized (e1Var) {
                if (!e1Var.f24206b) {
                    e1Var.f24206b = true;
                    e1Var.f24205a.getAbsolutePath();
                    String c = C6462j2.m1583c(e1Var.f24205a);
                    C6483l1.m1574a(3, "InstallLogger", "Referrer file contents: ".concat(String.valueOf(c)));
                    if (c != null) {
                        e1Var.f24207c = c;
                    }
                }
                a = C6404f1.m1606a(e1Var.f24207c);
            }
            if (a.size() > 0) {
                C6555q2.m1529a().m1528b(new C6468j6(new C6479k6(a)));
            }
            C6450i5.m1592h(C6469j7.m1580a().f24355c.f24546j);
        }
    }

    public C6325a() {
        super("FlurryAgentImpl", C6506n2.m1565a(C6506n2.EnumC6508b.PUBLIC_API));
        new ArrayList();
    }

    /* renamed from: l */
    public static C6325a m1623l() {
        if (f24089k == null) {
            f24089k = new C6325a();
        }
        return f24089k;
    }

    /* renamed from: m */
    public static boolean m1622m() {
        return f24088j.get();
    }

    /* renamed from: j */
    public final EnumC6049d m1625j(String str, C6666y3.EnumC6667a aVar, Map<String, String> map) {
        if (!C5708a.m2881n(16)) {
            return EnumC6049d.kFlurryEventFailed;
        }
        return m1624k(str, aVar, map, false, false);
    }

    /* renamed from: k */
    public final EnumC6049d m1624k(String str, C6666y3.EnumC6667a aVar, Map<String, String> map, boolean z, boolean z2) {
        EnumC6049d dVar;
        if (!f24088j.get()) {
            C6483l1.m1574a(2, "FlurryAgentImpl", "Invalid call to logEvent. Flurry is not initialized");
            return null;
        } else if (C5708a.m2899e(str).length() == 0) {
            return EnumC6049d.kFlurryEventFailed;
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            if (hashMap.size() > 10) {
                dVar = EnumC6049d.kFlurryEventParamsCountExceeded;
            } else {
                dVar = EnumC6049d.kFlurryEventRecorded;
            }
            mo1542e(new C6326a(this, str, aVar, hashMap, z, z2, currentTimeMillis, elapsedRealtime));
            return dVar;
        }
    }
}
