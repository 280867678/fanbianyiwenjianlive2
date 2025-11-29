package tencent.p558r7;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.dataflow.qual.Pure;
import tencent.p279i7.AbstractC2383b;
import tencent.p279i7.C2384c;
import tencent.p465o7.AbstractC3673a6;
import tencent.p465o7.AbstractC3688b6;
import tencent.p465o7.AbstractC3763g6;
import tencent.p465o7.C3703c6;
import tencent.p465o7.C3788i1;
import tencent.p465o7.C3792i5;
import tencent.p465o7.C3837l5;
import tencent.p465o7.C3927r5;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i5 */
/* loaded from: classes.dex */
public final class C4866i5 implements AbstractC4819e6 {

    /* renamed from: H */
    public static volatile C4866i5 f18941H;

    /* renamed from: A */
    public volatile Boolean f18942A;

    /* renamed from: B */
    public Boolean f18943B;

    /* renamed from: C */
    public Boolean f18944C;

    /* renamed from: E */
    public int f18946E;

    /* renamed from: G */
    public final long f18948G;

    /* renamed from: a */
    public final Context f18949a;

    /* renamed from: b */
    public final String f18950b;

    /* renamed from: c */
    public final String f18951c;

    /* renamed from: d */
    public final String f18952d;

    /* renamed from: e */
    public final boolean f18953e;

    /* renamed from: f */
    public final C4776b f18954f;

    /* renamed from: g */
    public final C4836g f18955g;

    /* renamed from: h */
    public final C4925n4 f18956h;

    /* renamed from: i */
    public final C5068z3 f18957i;

    /* renamed from: j */
    public final C4830f5 f18958j;

    /* renamed from: k */
    public final C4966q9 f18959k;

    /* renamed from: l */
    public final C4943oa f18960l;

    /* renamed from: m */
    public final C5008u3 f18961m;

    /* renamed from: n */
    public final AbstractC2383b f18962n;

    /* renamed from: o */
    public final C4772a8 f18963o;

    /* renamed from: p */
    public final C4904l7 f18964p;

    /* renamed from: q */
    public final C4791c2 f18965q;

    /* renamed from: r */
    public final C4952p7 f18966r;

    /* renamed from: s */
    public final String f18967s;

    /* renamed from: t */
    public C4996t3 f18968t;

    /* renamed from: u */
    public C4773a9 f18969u;

    /* renamed from: v */
    public C4944p f18970v;

    /* renamed from: w */
    public C4972r3 f18971w;

    /* renamed from: y */
    public Boolean f18973y;

    /* renamed from: z */
    public long f18974z;

    /* renamed from: x */
    public boolean f18972x = false;

    /* renamed from: F */
    public final AtomicInteger f18947F = new AtomicInteger(0);

    /* renamed from: D */
    public volatile boolean f18945D = true;

    public C4866i5(C4891k6 k6Var) {
        long j;
        Context context;
        Bundle bundle;
        boolean z = false;
        Context context2 = k6Var.f19023a;
        C4776b bVar = new C4776b();
        this.f18954f = bVar;
        C5817h0.f22365f = bVar;
        this.f18949a = context2;
        this.f18950b = k6Var.f19024b;
        this.f18951c = k6Var.f19025c;
        this.f18952d = k6Var.f19026d;
        this.f18953e = k6Var.f19030h;
        this.f18942A = k6Var.f19027e;
        this.f18967s = k6Var.f19032j;
        C3788i1 i1Var = k6Var.f19029g;
        if (!(i1Var == null || (bundle = i1Var.f15703g) == null)) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f18943B = (Boolean) obj;
            }
            Object obj2 = i1Var.f15703g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f18944C = (Boolean) obj2;
            }
        }
        if (AbstractC3688b6.f15524g == null) {
            Object obj3 = AbstractC3688b6.f15523f;
            synchronized (obj3) {
                if (AbstractC3688b6.f15524g == null) {
                    synchronized (obj3) {
                        AbstractC3673a6 a6Var = AbstractC3688b6.f15524g;
                        final Context applicationContext = context2.getApplicationContext();
                        if (applicationContext == null) {
                            applicationContext = context2;
                        }
                        if (a6Var == null || a6Var.mo6166a() != applicationContext) {
                            C3837l5.m5993c();
                            C3703c6.m6320a();
                            synchronized (C3927r5.class) {
                                C3927r5 r5Var = C3927r5.f16041c;
                                if (!(r5Var == null || (context = r5Var.f16042a) == null || r5Var.f16043b == null)) {
                                    context.getContentResolver().unregisterContentObserver(C3927r5.f16041c.f16043b);
                                }
                                C3927r5.f16041c = null;
                            }
                            AbstractC3688b6.f15524g = new C3792i5(applicationContext, C5817h0.m2417v0(new AbstractC3763g6() { // from class: tencent.o7.u5
                                @Override // tencent.p465o7.AbstractC3763g6
                                /* renamed from: c */
                                public final Object mo5443c() {
                                    AbstractC3733e6 e6Var;
                                    Object obj4;
                                    Context context3 = applicationContext;
                                    Object obj5 = AbstractC3688b6.f15523f;
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                        return C3718d6.f15601a;
                                    }
                                    if (!context3.isDeviceProtectedStorage()) {
                                        context3 = context3.createDeviceProtectedStorageContext();
                                    }
                                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        StrictMode.allowThreadDiskWrites();
                                        try {
                                            File file = new File(context3.getDir("phenotype_hermetic", 0), "overrides.txt");
                                            if (file.exists()) {
                                                e6Var = new C3748f6(file);
                                            } else {
                                                e6Var = C3718d6.f15601a;
                                            }
                                        } catch (RuntimeException e) {
                                            Log.e("HermeticFileOverrides", "no data dir", e);
                                            e6Var = C3718d6.f15601a;
                                        }
                                        if (e6Var.mo6192b()) {
                                            File file2 = (File) e6Var.mo6193a();
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                                try {
                                                    HashMap hashMap = new HashMap();
                                                    HashMap hashMap2 = new HashMap();
                                                    while (true) {
                                                        String readLine = bufferedReader.readLine();
                                                        if (readLine == null) {
                                                            break;
                                                        }
                                                        String[] split = readLine.split(" ", 3);
                                                        if (split.length != 3) {
                                                            Log.e("HermeticFileOverrides", "Invalid: " + readLine);
                                                        } else {
                                                            String str3 = new String(split[0]);
                                                            String decode = Uri.decode(new String(split[1]));
                                                            String str4 = (String) hashMap2.get(split[2]);
                                                            if (str4 == null) {
                                                                String str5 = new String(split[2]);
                                                                str4 = Uri.decode(str5);
                                                                if (str4.length() < 1024 || str4 == str5) {
                                                                    hashMap2.put(str5, str4);
                                                                }
                                                            }
                                                            if (!hashMap.containsKey(str3)) {
                                                                hashMap.put(str3, new HashMap());
                                                            }
                                                            ((Map) hashMap.get(str3)).put(decode, str4);
                                                        }
                                                    }
                                                    String obj6 = file2.toString();
                                                    Log.i("HermeticFileOverrides", "Parsed " + obj6);
                                                    C3867n5 n5Var = new C3867n5(hashMap);
                                                    bufferedReader.close();
                                                    obj4 = new C3748f6(n5Var);
                                                } catch (Throwable th) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable th2) {
                                                        try {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e2) {
                                                throw new RuntimeException(e2);
                                            }
                                        } else {
                                            obj4 = C3718d6.f15601a;
                                        }
                                        return obj4;
                                    } finally {
                                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                                    }
                                }
                            }));
                            AbstractC3688b6.f15525h.incrementAndGet();
                        }
                    }
                }
            }
        }
        this.f18962n = C2384c.f10799a;
        Long l = k6Var.f19031i;
        if (l != null) {
            j = l.longValue();
        } else {
            j = System.currentTimeMillis();
        }
        this.f18948G = j;
        this.f18955g = new C4836g(this);
        C4925n4 n4Var = new C4925n4(this);
        n4Var.m4275l();
        this.f18956h = n4Var;
        C5068z3 z3Var = new C5068z3(this);
        z3Var.m4275l();
        this.f18957i = z3Var;
        C4943oa oaVar = new C4943oa(this);
        oaVar.m4275l();
        this.f18960l = oaVar;
        this.f18961m = new C5008u3(new C4879j6(this));
        this.f18965q = new C4791c2(this);
        C4772a8 a8Var = new C4772a8(this);
        a8Var.m4333j();
        this.f18963o = a8Var;
        C4904l7 l7Var = new C4904l7(this);
        l7Var.m4333j();
        this.f18964p = l7Var;
        C4966q9 q9Var = new C4966q9(this);
        q9Var.m4333j();
        this.f18959k = q9Var;
        C4952p7 p7Var = new C4952p7(this);
        p7Var.m4275l();
        this.f18966r = p7Var;
        C4830f5 f5Var = new C4830f5(this);
        f5Var.m4275l();
        this.f18958j = f5Var;
        C3788i1 i1Var2 = k6Var.f19029g;
        z = (i1Var2 == null || i1Var2.f15698b == 0) ? true : z;
        if (context2.getApplicationContext() instanceof Application) {
            C4904l7 v = m4156v();
            if (v.f18755a.f18949a.getApplicationContext() instanceof Application) {
                Application application = (Application) v.f18755a.f18949a.getApplicationContext();
                if (v.f19058c == null) {
                    v.f19058c = new C4892k7(v);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(v.f19058c);
                    application.registerActivityLifecycleCallbacks(v.f19058c);
                    v.f18755a.mo4174d().f19586n.m3909a("Registered activity lifecycle callback");
                }
            }
        } else {
            mo4174d().f19581i.m3909a("Application context is not an Application");
        }
        f5Var.m4262r(new RunnableC4854h5(this, k6Var));
    }

    /* renamed from: j */
    public static final void m4168j() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* renamed from: k */
    public static final void m4167k(AbstractC4781b4 b4Var) {
        if (b4Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!b4Var.f18687b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(b4Var.getClass())));
        }
    }

    /* renamed from: l */
    public static final void m4166l(AbstractC4807d6 d6Var) {
        if (d6Var == null) {
            throw new IllegalStateException("Component not created");
        } else if (!d6Var.m4273n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(d6Var.getClass())));
        }
    }

    /* renamed from: u */
    public static C4866i5 m4157u(Context context, C3788i1 i1Var, Long l) {
        Bundle bundle;
        if (i1Var != null && (i1Var.f15701e == null || i1Var.f15702f == null)) {
            i1Var = new C3788i1(i1Var.f15697a, i1Var.f15698b, i1Var.f15699c, i1Var.f15700d, null, null, i1Var.f15703g, null);
        }
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (f18941H == null) {
            synchronized (C4866i5.class) {
                if (f18941H == null) {
                    f18941H = new C4866i5(new C4891k6(context, i1Var, l));
                }
            }
        } else if (!(i1Var == null || (bundle = i1Var.f15703g) == null || !bundle.containsKey("dataCollectionDefaultEnabled"))) {
            Objects.requireNonNull(f18941H, "null reference");
            f18941H.f18942A = Boolean.valueOf(i1Var.f15703g.getBoolean("dataCollectionDefaultEnabled"));
        }
        Objects.requireNonNull(f18941H, "null reference");
        return f18941H;
    }

    @Pure
    /* renamed from: A */
    public final C4943oa m4178A() {
        C4943oa oaVar = this.f18960l;
        if (oaVar != null) {
            return oaVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @Override // tencent.p558r7.AbstractC4819e6
    @Pure
    /* renamed from: a */
    public final C4830f5 mo4177a() {
        m4166l(this.f18958j);
        return this.f18958j;
    }

    /* renamed from: b */
    public final boolean m4176b() {
        return this.f18942A != null && this.f18942A.booleanValue();
    }

    @Override // tencent.p558r7.AbstractC4819e6
    @Pure
    /* renamed from: c */
    public final C4776b mo4175c() {
        return this.f18954f;
    }

    @Override // tencent.p558r7.AbstractC4819e6
    @Pure
    /* renamed from: d */
    public final C5068z3 mo4174d() {
        m4166l(this.f18957i);
        return this.f18957i;
    }

    @Override // tencent.p558r7.AbstractC4819e6
    @Pure
    /* renamed from: e */
    public final Context mo4173e() {
        return this.f18949a;
    }

    @Override // tencent.p558r7.AbstractC4819e6
    @Pure
    /* renamed from: f */
    public final AbstractC2383b mo4172f() {
        return this.f18962n;
    }

    /* renamed from: g */
    public final boolean m4171g() {
        return m4165m() == 0;
    }

    @Pure
    /* renamed from: h */
    public final boolean m4170h() {
        return TextUtils.isEmpty(this.f18950b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r5.f18974z) > 1000) goto L12;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m4169i() {
        /*
            r5 = this;
            boolean r0 = r5.f18972x
            if (r0 == 0) goto Lc8
            tencent.r7.f5 r0 = r5.mo4177a()
            r0.mo4266h()
            java.lang.Boolean r0 = r5.f18973y
            if (r0 == 0) goto L35
            long r1 = r5.f18974z
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L35
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc1
            tencent.i7.b r0 = r5.f18962n
            tencent.i7.c r0 = (tencent.p279i7.C2384c) r0
            java.util.Objects.requireNonNull(r0)
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r5.f18974z
            long r0 = r0 - r2
            long r0 = java.lang.Math.abs(r0)
            r2 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lc1
        L35:
            tencent.i7.b r0 = r5.f18962n
            tencent.i7.c r0 = (tencent.p279i7.C2384c) r0
            java.util.Objects.requireNonNull(r0)
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5.f18974z = r0
            tencent.r7.oa r0 = r5.m4178A()
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r0 = r0.m4021R(r1)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L82
            tencent.r7.oa r0 = r5.m4178A()
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = r0.m4021R(r3)
            if (r0 == 0) goto L82
            android.content.Context r0 = r5.f18949a
            tencent.j7.a r0 = tencent.p310j7.C2601b.m7801a(r0)
            boolean r0 = r0.m7802c()
            if (r0 != 0) goto L80
            tencent.r7.g r0 = r5.f18955g
            boolean r0 = r0.m4256A()
            if (r0 != 0) goto L80
            android.content.Context r0 = r5.f18949a
            boolean r0 = tencent.p558r7.C4943oa.m4015X(r0)
            if (r0 == 0) goto L82
            android.content.Context r0 = r5.f18949a
            boolean r0 = tencent.p558r7.C4943oa.m4014Y(r0)
            if (r0 == 0) goto L82
        L80:
            r0 = r1
            goto L83
        L82:
            r0 = r2
        L83:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.f18973y = r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc1
            tencent.r7.oa r0 = r5.m4178A()
            tencent.r7.r3 r3 = r5.m4161q()
            java.lang.String r3 = r3.m3948n()
            tencent.r7.r3 r4 = r5.m4161q()
            r4.m4334i()
            java.lang.String r4 = r4.f19352m
            boolean r0 = r0.m4028K(r3, r4)
            if (r0 != 0) goto Lbb
            tencent.r7.r3 r0 = r5.m4161q()
            r0.m4334i()
            java.lang.String r0 = r0.f19352m
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lba
            goto Lbb
        Lba:
            r1 = r2
        Lbb:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r5.f18973y = r0
        Lc1:
            java.lang.Boolean r0 = r5.f18973y
            boolean r0 = r0.booleanValue()
            return r0
        Lc8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4866i5.m4169i():boolean");
    }

    /* renamed from: m */
    public final int m4165m() {
        mo4177a().mo4266h();
        if (this.f18955g.m4238y()) {
            return 1;
        }
        Boolean bool = this.f18944C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        mo4177a().mo4266h();
        if (!this.f18945D) {
            return 8;
        }
        Boolean q = m4158t().m4049q();
        if (q != null) {
            return q.booleanValue() ? 0 : 3;
        }
        C4836g gVar = this.f18955g;
        C4776b bVar = gVar.f18755a.f18954f;
        Boolean t = gVar.m4243t("firebase_analytics_collection_enabled");
        if (t != null) {
            return t.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f18943B;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (this.f18942A == null || this.f18942A.booleanValue()) ? 0 : 7;
    }

    @Pure
    /* renamed from: n */
    public final C4791c2 m4164n() {
        C4791c2 c2Var = this.f18965q;
        if (c2Var != null) {
            return c2Var;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    /* renamed from: o */
    public final C4836g m4163o() {
        return this.f18955g;
    }

    @Pure
    /* renamed from: p */
    public final C4944p m4162p() {
        m4166l(this.f18970v);
        return this.f18970v;
    }

    @Pure
    /* renamed from: q */
    public final C4972r3 m4161q() {
        m4167k(this.f18971w);
        return this.f18971w;
    }

    @Pure
    /* renamed from: r */
    public final C4996t3 m4160r() {
        m4167k(this.f18968t);
        return this.f18968t;
    }

    @Pure
    /* renamed from: s */
    public final C5008u3 m4159s() {
        return this.f18961m;
    }

    @Pure
    /* renamed from: t */
    public final C4925n4 m4158t() {
        C4925n4 n4Var = this.f18956h;
        if (n4Var != null) {
            return n4Var;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    /* renamed from: v */
    public final C4904l7 m4156v() {
        m4167k(this.f18964p);
        return this.f18964p;
    }

    @Pure
    /* renamed from: w */
    public final C4952p7 m4155w() {
        m4166l(this.f18966r);
        return this.f18966r;
    }

    @Pure
    /* renamed from: x */
    public final C4772a8 m4154x() {
        m4167k(this.f18963o);
        return this.f18963o;
    }

    @Pure
    /* renamed from: y */
    public final C4773a9 m4153y() {
        m4167k(this.f18969u);
        return this.f18969u;
    }

    @Pure
    /* renamed from: z */
    public final C4966q9 m4152z() {
        m4167k(this.f18959k);
        return this.f18959k;
    }
}
