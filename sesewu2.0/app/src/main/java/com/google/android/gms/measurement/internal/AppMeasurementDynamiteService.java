package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p341k7.AbstractC2846a;
import tencent.p341k7.BinderC2848b;
import tencent.p465o7.AbstractBinderC4026y0;
import tencent.p465o7.AbstractC3698c1;
import tencent.p465o7.AbstractC3743f1;
import tencent.p465o7.AbstractC3773h1;
import tencent.p465o7.C3788i1;
import tencent.p465o7.C3888ob;
import tencent.p558r7.AbstractC4867i6;
import tencent.p558r7.C4836g;
import tencent.p558r7.C4866i5;
import tencent.p558r7.C4892k7;
import tencent.p558r7.C4904l7;
import tencent.p558r7.C4924n3;
import tencent.p558r7.C4943oa;
import tencent.p558r7.C4967qa;
import tencent.p558r7.C4976r7;
import tencent.p558r7.C4979ra;
import tencent.p558r7.C4988s7;
import tencent.p558r7.C4992t;
import tencent.p558r7.C5016v;
import tencent.p558r7.RunnableC4770a6;
import tencent.p558r7.RunnableC4784b7;
import tencent.p558r7.RunnableC4796c7;
import tencent.p558r7.RunnableC4808d7;
import tencent.p558r7.RunnableC4820e7;
import tencent.p558r7.RunnableC4832f7;
import tencent.p558r7.RunnableC4868i7;
import tencent.p558r7.RunnableC4955pa;
import tencent.p558r7.RunnableC4963q6;
import tencent.p558r7.RunnableC4999t6;
import tencent.p558r7.RunnableC5047x6;
import tencent.p558r7.RunnableC5059y6;
import tencent.p558r7.RunnableC5060y7;
import tencent.p558r7.RunnableC5061y8;
import tencent.p558r7.RunnableC5074z9;
import tencent.p643u.ArrayMap;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@20.1.2 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC4026y0 {

    /* renamed from: a */
    public C4866i5 f1935a = null;

    /* renamed from: b */
    public final Map f1936b = new ArrayMap();

    @EnsuresNonNull({"scion"})
    /* renamed from: B */
    public final void m11900B() {
        if (this.f1935a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void beginAdUnitExposure(String str, long j) {
        m11900B();
        this.f1935a.m4164n().m4285i(str, j);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        m11900B();
        this.f1935a.m4156v().m4105l(str, str2, bundle);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void clearMeasurementEnabled(long j) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        v.m4334i();
        v.f18755a.mo4177a().m4262r(new RunnableC4832f7(v, null));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void endAdUnitExposure(String str, long j) {
        m11900B();
        this.f1935a.m4164n().m4284j(str, j);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void generateEventId(AbstractC3698c1 c1Var) {
        m11900B();
        long o0 = this.f1935a.m4178A().m3996o0();
        m11900B();
        this.f1935a.m4178A().m4031H(c1Var, o0);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getAppInstanceId(AbstractC3698c1 c1Var) {
        m11900B();
        this.f1935a.mo4177a().m4262r(new RunnableC4770a6(this, c1Var));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getCachedAppInstanceId(AbstractC3698c1 c1Var) {
        m11900B();
        String G = this.f1935a.m4156v().m4109G();
        m11900B();
        this.f1935a.m4178A().m4030I(c1Var, G);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getConditionalUserProperties(String str, String str2, AbstractC3698c1 c1Var) {
        m11900B();
        this.f1935a.mo4177a().m4262r(new RunnableC5074z9(this, c1Var, str, str2));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getCurrentScreenClass(AbstractC3698c1 c1Var) {
        m11900B();
        C4988s7 s7Var = this.f1935a.m4156v().f18755a.m4154x().f18658c;
        String str = s7Var != null ? s7Var.f19391b : null;
        m11900B();
        this.f1935a.m4178A().m4030I(c1Var, str);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getCurrentScreenName(AbstractC3698c1 c1Var) {
        m11900B();
        C4988s7 s7Var = this.f1935a.m4156v().f18755a.m4154x().f18658c;
        String str = s7Var != null ? s7Var.f19390a : null;
        m11900B();
        this.f1935a.m4178A().m4030I(c1Var, str);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getGmpAppId(AbstractC3698c1 c1Var) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        C4866i5 i5Var = v.f18755a;
        String str = i5Var.f18950b;
        if (str == null) {
            try {
                str = C4976r7.m3945b(i5Var.f18949a, "google_app_id", i5Var.f18967s);
            } catch (IllegalStateException e) {
                v.f18755a.mo4174d().f19578f.m3908b("getGoogleAppId failed with exception", e);
                str = null;
            }
        }
        m11900B();
        this.f1935a.m4178A().m4030I(c1Var, str);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getMaxUserProperties(String str, AbstractC3698c1 c1Var) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        Objects.requireNonNull(v);
        C5817h0.m2436n(str);
        C4836g gVar = v.f18755a.f18955g;
        m11900B();
        this.f1935a.m4178A().m4032G(c1Var, 25);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getTestFlag(AbstractC3698c1 c1Var, int i) {
        m11900B();
        if (i == 0) {
            C4943oa A = this.f1935a.m4178A();
            C4904l7 v = this.f1935a.m4156v();
            Objects.requireNonNull(v);
            AtomicReference atomicReference = new AtomicReference();
            A.m4030I(c1Var, (String) v.f18755a.mo4177a().m4265o(atomicReference, 15000L, "String test flag value", new RunnableC4784b7(v, atomicReference)));
        } else if (i == 1) {
            C4943oa A2 = this.f1935a.m4178A();
            C4904l7 v2 = this.f1935a.m4156v();
            Objects.requireNonNull(v2);
            AtomicReference atomicReference2 = new AtomicReference();
            A2.m4031H(c1Var, ((Long) v2.f18755a.mo4177a().m4265o(atomicReference2, 15000L, "long test flag value", new RunnableC4796c7(v2, atomicReference2))).longValue());
        } else if (i == 2) {
            C4943oa A3 = this.f1935a.m4178A();
            C4904l7 v3 = this.f1935a.m4156v();
            Objects.requireNonNull(v3);
            AtomicReference atomicReference3 = new AtomicReference();
            double doubleValue = ((Double) v3.f18755a.mo4177a().m4265o(atomicReference3, 15000L, "double test flag value", new RunnableC4820e7(v3, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                c1Var.mo5653a(bundle);
            } catch (RemoteException e) {
                A3.f18755a.mo4174d().f19581i.m3908b("Error returning double value to wrapper", e);
            }
        } else if (i == 3) {
            C4943oa A4 = this.f1935a.m4178A();
            C4904l7 v4 = this.f1935a.m4156v();
            Objects.requireNonNull(v4);
            AtomicReference atomicReference4 = new AtomicReference();
            A4.m4032G(c1Var, ((Integer) v4.f18755a.mo4177a().m4265o(atomicReference4, 15000L, "int test flag value", new RunnableC4808d7(v4, atomicReference4))).intValue());
        } else if (i == 4) {
            C4943oa A5 = this.f1935a.m4178A();
            C4904l7 v5 = this.f1935a.m4156v();
            Objects.requireNonNull(v5);
            AtomicReference atomicReference5 = new AtomicReference();
            A5.m4036C(c1Var, ((Boolean) v5.f18755a.mo4177a().m4265o(atomicReference5, 15000L, "boolean test flag value", new RunnableC5047x6(v5, atomicReference5))).booleanValue());
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void getUserProperties(String str, String str2, boolean z, AbstractC3698c1 c1Var) {
        m11900B();
        this.f1935a.mo4177a().m4262r(new RunnableC5060y7(this, c1Var, str, str2, z));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void initForTests(Map map) {
        m11900B();
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void initialize(AbstractC2846a aVar, C3788i1 i1Var, long j) {
        C4866i5 i5Var = this.f1935a;
        if (i5Var == null) {
            Context context = (Context) BinderC2848b.m7446C(aVar);
            Objects.requireNonNull(context, "null reference");
            this.f1935a = C4866i5.m4157u(context, i1Var, Long.valueOf(j));
            return;
        }
        i5Var.mo4174d().f19581i.m3909a("Attempting to initialize multiple times");
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void isDataCollectionEnabled(AbstractC3698c1 c1Var) {
        m11900B();
        this.f1935a.mo4177a().m4262r(new RunnableC4955pa(this, c1Var));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        m11900B();
        this.f1935a.m4156v().m4102o(str, str2, bundle, z, z2, j);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void logEventAndBundle(String str, String str2, Bundle bundle, AbstractC3698c1 c1Var, long j) {
        Bundle bundle2;
        m11900B();
        C5817h0.m2436n(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        this.f1935a.mo4177a().m4262r(new RunnableC5059y6(this, c1Var, new C5016v(str2, new C4992t(bundle), "app", j), str));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void logHealthData(int i, String str, AbstractC2846a aVar, AbstractC2846a aVar2, AbstractC2846a aVar3) {
        m11900B();
        Object obj = null;
        Object C = aVar == null ? null : BinderC2848b.m7446C(aVar);
        Object C2 = aVar2 == null ? null : BinderC2848b.m7446C(aVar2);
        if (aVar3 != null) {
            obj = BinderC2848b.m7446C(aVar3);
        }
        this.f1935a.mo4174d().m3886x(i, true, false, str, C, C2, obj);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityCreated(AbstractC2846a aVar, Bundle bundle, long j) {
        m11900B();
        C4892k7 k7Var = this.f1935a.m4156v().f19058c;
        if (k7Var != null) {
            this.f1935a.m4156v().m4104m();
            k7Var.onActivityCreated((Activity) BinderC2848b.m7446C(aVar), bundle);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityDestroyed(AbstractC2846a aVar, long j) {
        m11900B();
        C4892k7 k7Var = this.f1935a.m4156v().f19058c;
        if (k7Var != null) {
            this.f1935a.m4156v().m4104m();
            k7Var.onActivityDestroyed((Activity) BinderC2848b.m7446C(aVar));
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityPaused(AbstractC2846a aVar, long j) {
        m11900B();
        C4892k7 k7Var = this.f1935a.m4156v().f19058c;
        if (k7Var != null) {
            this.f1935a.m4156v().m4104m();
            k7Var.onActivityPaused((Activity) BinderC2848b.m7446C(aVar));
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityResumed(AbstractC2846a aVar, long j) {
        m11900B();
        C4892k7 k7Var = this.f1935a.m4156v().f19058c;
        if (k7Var != null) {
            this.f1935a.m4156v().m4104m();
            k7Var.onActivityResumed((Activity) BinderC2848b.m7446C(aVar));
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivitySaveInstanceState(AbstractC2846a aVar, AbstractC3698c1 c1Var, long j) {
        m11900B();
        C4892k7 k7Var = this.f1935a.m4156v().f19058c;
        Bundle bundle = new Bundle();
        if (k7Var != null) {
            this.f1935a.m4156v().m4104m();
            k7Var.onActivitySaveInstanceState((Activity) BinderC2848b.m7446C(aVar), bundle);
        }
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f1935a.mo4174d().f19581i.m3908b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityStarted(AbstractC2846a aVar, long j) {
        m11900B();
        if (this.f1935a.m4156v().f19058c != null) {
            this.f1935a.m4156v().m4104m();
            Activity activity = (Activity) BinderC2848b.m7446C(aVar);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void onActivityStopped(AbstractC2846a aVar, long j) {
        m11900B();
        if (this.f1935a.m4156v().f19058c != null) {
            this.f1935a.m4156v().m4104m();
            Activity activity = (Activity) BinderC2848b.m7446C(aVar);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void performAction(Bundle bundle, AbstractC3698c1 c1Var, long j) {
        m11900B();
        c1Var.mo5653a(null);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void registerOnMeasurementEventListener(AbstractC3743f1 f1Var) {
        Object obj;
        m11900B();
        synchronized (this.f1936b) {
            obj = (AbstractC4867i6) this.f1936b.get(Integer.valueOf(f1Var.mo6239f()));
            if (obj == null) {
                obj = new C4979ra(this, f1Var);
                this.f1936b.put(Integer.valueOf(f1Var.mo6239f()), obj);
            }
        }
        C4904l7 v = this.f1935a.m4156v();
        v.m4334i();
        if (!v.f19060e.add(obj)) {
            v.f18755a.mo4174d().f19581i.m3909a("OnEventListener already registered");
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void resetAnalyticsData(long j) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        v.f19062g.set(null);
        v.f18755a.mo4177a().m4262r(new RunnableC4999t6(v, j));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setConditionalUserProperty(Bundle bundle, long j) {
        m11900B();
        if (bundle == null) {
            this.f1935a.mo4174d().f19578f.m3909a("Conditional user property must not be null");
        } else {
            this.f1935a.m4156v().m4095v(bundle, j);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setConsent(final Bundle bundle, final long j) {
        m11900B();
        final C4904l7 v = this.f1935a.m4156v();
        Objects.requireNonNull(v);
        C3888ob.f15990b.mo5443c().mo5782c();
        if (v.f18755a.f18955g.m4241v(null, C4924n3.f19177j0)) {
            v.f18755a.mo4177a().m4261s(new Runnable() { // from class: tencent.r7.n6
                @Override // java.lang.Runnable
                public final void run() {
                    C4904l7.this.m4112D(bundle, j);
                }
            });
        } else {
            v.m4112D(bundle, j);
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setConsentThirdParty(Bundle bundle, long j) {
        m11900B();
        this.f1935a.m4156v().m4094w(bundle, -20, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
        if (r4.length() <= 100) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
        if (r5.length() <= 100) goto L30;
     */
    @Override // tencent.p465o7.AbstractC4040z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setCurrentScreen(tencent.p341k7.AbstractC2846a r3, java.lang.String r4, java.lang.String r5, long r6) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreen(tencent.k7.a, java.lang.String, java.lang.String, long):void");
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setDataCollectionEnabled(boolean z) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        v.m4334i();
        v.f18755a.mo4177a().m4262r(new RunnableC4868i7(v, z));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setDefaultEventParameters(Bundle bundle) {
        m11900B();
        final C4904l7 v = this.f1935a.m4156v();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        v.f18755a.mo4177a().m4262r(new Runnable() { // from class: tencent.r7.m6
            @Override // java.lang.Runnable
            public final void run() {
                C4904l7 l7Var = C4904l7.this;
                Bundle bundle3 = bundle2;
                if (bundle3 == null) {
                    l7Var.f18755a.m4158t().f19231w.m4150b(new Bundle());
                    return;
                }
                Bundle a = l7Var.f18755a.m4158t().f19231w.m4151a();
                for (String str : bundle3.keySet()) {
                    Object obj = bundle3.get(str);
                    if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                        if (l7Var.f18755a.m4178A().m4019T(obj)) {
                            l7Var.f18755a.m4178A().m4038A(l7Var.f19071p, null, 27, null, null, 0);
                        }
                        l7Var.f18755a.mo4174d().f19583k.m3907c("Invalid default event parameter type. Name, value", str, obj);
                    } else if (C4943oa.m4017V(str)) {
                        l7Var.f18755a.mo4174d().f19583k.m3908b("Invalid default event parameter name. Name", str);
                    } else if (obj == null) {
                        a.remove(str);
                    } else {
                        C4943oa A = l7Var.f18755a.m4178A();
                        C4836g gVar = l7Var.f18755a.f18955g;
                        if (A.m4024O("param", str, 100, obj)) {
                            l7Var.f18755a.m4178A().m4037B(a, str, obj);
                        }
                    }
                }
                l7Var.f18755a.m4178A();
                int m = l7Var.f18755a.f18955g.m4250m();
                if (a.size() > m) {
                    Iterator it = new TreeSet(a.keySet()).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        i++;
                        if (i > m) {
                            a.remove(str2);
                        }
                    }
                    l7Var.f18755a.m4178A().m4038A(l7Var.f19071p, null, 26, null, null, 0);
                    l7Var.f18755a.mo4174d().f19583k.m3909a("Too many default event parameters set. Discarding beyond event parameter limit");
                }
                l7Var.f18755a.m4158t().f19231w.m4150b(a);
                C4773a9 y = l7Var.f18755a.m4153y();
                y.mo4266h();
                y.m4334i();
                y.m4345t(new RunnableC4869i8(y, y.m4348q(false), a));
            }
        });
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setEventInterceptor(AbstractC3743f1 f1Var) {
        m11900B();
        C4967qa qaVar = new C4967qa(this, f1Var);
        if (this.f1935a.mo4177a().m4260t()) {
            this.f1935a.m4156v().m4092y(qaVar);
        } else {
            this.f1935a.mo4177a().m4262r(new RunnableC5061y8(this, qaVar));
        }
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setInstanceIdProvider(AbstractC3773h1 h1Var) {
        m11900B();
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setMeasurementEnabled(boolean z, long j) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        Boolean valueOf = Boolean.valueOf(z);
        v.m4334i();
        v.f18755a.mo4177a().m4262r(new RunnableC4832f7(v, valueOf));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setMinimumSessionDuration(long j) {
        m11900B();
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setSessionTimeoutDuration(long j) {
        m11900B();
        C4904l7 v = this.f1935a.m4156v();
        v.f18755a.mo4177a().m4262r(new RunnableC4963q6(v, j));
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setUserId(final String str, long j) {
        m11900B();
        final C4904l7 v = this.f1935a.m4156v();
        if (str == null || !TextUtils.isEmpty(str)) {
            v.f18755a.mo4177a().m4262r(new Runnable() { // from class: tencent.r7.o6
                @Override // java.lang.Runnable
                public final void run() {
                    C4904l7 l7Var = C4904l7.this;
                    String str2 = str;
                    C4972r3 q = l7Var.f18755a.m4161q();
                    String str3 = q.f19355p;
                    boolean z = false;
                    if (str3 != null && !str3.equals(str2)) {
                        z = true;
                    }
                    q.f19355p = str2;
                    if (z) {
                        l7Var.f18755a.m4161q().m3947o();
                    }
                }
            });
            v.m4114B(null, "_id", str, true, j);
            return;
        }
        v.f18755a.mo4174d().f19581i.m3909a("User ID must be non-empty or null");
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void setUserProperty(String str, String str2, AbstractC2846a aVar, boolean z, long j) {
        m11900B();
        this.f1935a.m4156v().m4114B(str, str2, BinderC2848b.m7446C(aVar), z, j);
    }

    @Override // tencent.p465o7.AbstractC4040z0
    public void unregisterOnMeasurementEventListener(AbstractC3743f1 f1Var) {
        Object obj;
        m11900B();
        synchronized (this.f1936b) {
            obj = (AbstractC4867i6) this.f1936b.remove(Integer.valueOf(f1Var.mo6239f()));
        }
        if (obj == null) {
            obj = new C4979ra(this, f1Var);
        }
        C4904l7 v = this.f1935a.m4156v();
        v.m4334i();
        if (!v.f19060e.remove(obj)) {
            v.f18755a.mo4174d().f19581i.m3909a("OnEventListener had not been registered");
        }
    }
}
