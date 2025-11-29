package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.p013b.ArrayMap;
import com.alipay.sdk.app.p114a.C1654b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.internal.C3062h;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3308aa;
import com.google.android.gms.common.util.C3321h;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3690iz;
import com.google.android.gms.internal.measurement.C3749ld;
import com.google.android.gms.measurement.p219a.C3839a;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gi */
/* loaded from: classes.dex */
public final class C4019gi extends AbstractC3932dc {
    @VisibleForTesting

    /* renamed from: a */
    protected C4039hb f23084a;

    /* renamed from: c */
    private AbstractC4013gc f23086c;

    /* renamed from: e */
    private boolean f23088e;

    /* renamed from: d */
    private final Set<AbstractC4017gg> f23087d = new CopyOnWriteArraySet();
    @VisibleForTesting

    /* renamed from: b */
    protected boolean f23085b = true;

    /* renamed from: f */
    private final AtomicReference<String> f23089f = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: protected */
    public C4019gi(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return false;
    }

    /* renamed from: B */
    public final void m18788B() {
        if (mo18272G_().getApplicationContext() instanceof Application) {
            ((Application) mo18272G_().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f23084a);
        }
    }

    /* renamed from: C */
    public final Boolean m18787C() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) mo18275D_().m18944a(atomicReference, 15000L, "boolean test flag value", new RunnableC4021gk(this, atomicReference));
    }

    /* renamed from: D */
    public final String m18786D() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) mo18275D_().m18944a(atomicReference, 15000L, "String test flag value", new RunnableC4031gu(this, atomicReference));
    }

    /* renamed from: E */
    public final Long m18785E() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) mo18275D_().m18944a(atomicReference, 15000L, "long test flag value", new RunnableC4033gw(this, atomicReference));
    }

    /* renamed from: F */
    public final Integer m18784F() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) mo18275D_().m18944a(atomicReference, 15000L, "int test flag value", new RunnableC4032gv(this, atomicReference));
    }

    /* renamed from: G */
    public final Double m18783G() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) mo18275D_().m18944a(atomicReference, 15000L, "double test flag value", new RunnableC4035gy(this, atomicReference));
    }

    /* renamed from: a */
    public final void m18753a(boolean z) {
        m19071w();
        mo18253h();
        mo18275D_().m18946a(new RunnableC4034gx(this, z));
    }

    /* renamed from: b */
    public final void m18742b(boolean z) {
        m19071w();
        mo18253h();
        mo18275D_().m18946a(new RunnableC4038ha(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m18735d(boolean z) {
        mo18251j();
        mo18253h();
        m19071w();
        mo18276C_().m19017w().m19013a("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        mo18277B_().m18997b(z);
        m18777M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: M */
    public final void m18777M() {
        if (mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23477ah)) {
            mo18251j();
            String a = mo18277B_().f22867n.m18979a();
            if (a != null) {
                if ("unset".equals(a)) {
                    m18760a("app", "_npa", (Object) null, mo18249l().mo21031a());
                } else {
                    m18760a("app", "_npa", Long.valueOf("true".equals(a) ? 1L : 0L), mo18249l().mo21031a());
                }
            }
        }
        if (!this.f23060x.m18933B() || !this.f23085b) {
            mo18276C_().m19017w().m19014a("Updating Scion state (FE)");
            mo18258d().m18700C();
            return;
        }
        mo18276C_().m19017w().m19014a("Recording app launch after enabling measurement for the first time (FE)");
        m18781I();
    }

    /* renamed from: a */
    public final void m18776a(long j) {
        mo18253h();
        mo18275D_().m18946a(new RunnableC4036gz(this, j));
    }

    /* renamed from: b */
    public final void m18752b(long j) {
        mo18253h();
        mo18275D_().m18946a(new RunnableC4040hc(this, j));
    }

    /* renamed from: a */
    public final void m18762a(String str, String str2, Bundle bundle, boolean z) {
        m18761a(str, str2, bundle, false, true, mo18249l().mo21031a());
    }

    /* renamed from: a */
    public final void m18763a(String str, String str2, Bundle bundle) {
        m18761a(str, str2, bundle, true, true, mo18249l().mo21031a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m18746b(String str, String str2, Bundle bundle) {
        mo18253h();
        mo18251j();
        m18766a(str, str2, mo18249l().mo21031a(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18766a(String str, String str2, long j, Bundle bundle) {
        mo18253h();
        mo18251j();
        m18765a(str, str2, j, bundle, true, this.f23086c == null || C4111js.m18454e(str2), false, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18765a(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        String str4;
        int i;
        boolean z4;
        Class<?> cls;
        List<String> G;
        C3156aa.m21633a(str);
        C3156aa.m21635a(bundle);
        mo18251j();
        m19071w();
        if (!this.f23060x.m18933B()) {
            mo18276C_().m19017w().m19014a("Event not sent since app measurement is disabled");
        } else if (!mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23487ar) || (G = mo18260c().m19048G()) == null || G.contains(str2)) {
            int i2 = 0;
            if (!this.f23088e) {
                this.f23088e = true;
                try {
                    if (!this.f23060x.m18898u()) {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, mo18272G_().getClassLoader());
                    } else {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                    }
                    try {
                        cls.getDeclaredMethod("initialize", Context.class).invoke(null, mo18272G_());
                    } catch (Exception e) {
                        mo18276C_().m19021e().m19013a("Failed to invoke Tag Manager's initialize() method", e);
                    }
                } catch (ClassNotFoundException unused) {
                    mo18276C_().m19018v().m19014a("Tag Manager is not found and thus will not be used");
                }
            }
            if (mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23448aC) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
                m18760a(C7025as.f35422c, "_lgclid", bundle.getString("gclid"), mo18249l().mo21031a());
            }
            if (z3) {
                mo18247z_();
                if (!"_iap".equals(str2)) {
                    C4111js i3 = this.f23060x.m18905i();
                    int i4 = 2;
                    if (i3.m18479a(NotificationCompat.f4165ai, str2)) {
                        if (!i3.m18474a(NotificationCompat.f4165ai, C4012gb.f23067c, str2)) {
                            i4 = 13;
                        } else if (i3.m18483a(NotificationCompat.f4165ai, 40, str2)) {
                            i4 = 0;
                        }
                    }
                    if (i4 != 0) {
                        mo18276C_().m19022d().m19013a("Invalid public event name. Event will not be logged (FE)", mo18273F_().m19041a(str2));
                        this.f23060x.m18905i();
                        this.f23060x.m18905i().m18507a(i4, "_ev", C4111js.m18481a(str2, 40, true), str2 != null ? str2.length() : 0);
                        return;
                    }
                }
            }
            mo18247z_();
            C4051hn B = mo18256e().m18716B();
            if (B != null && !bundle.containsKey("_sc")) {
                B.f23175d = true;
            }
            C4050hm.m18709a(B, bundle, z && z3);
            boolean equals = "am".equals(str);
            boolean e2 = C4111js.m18454e(str2);
            if (z && this.f23086c != null && !e2 && !equals) {
                mo18276C_().m19017w().m19012a("Passing event to registered event handler (FE)", mo18273F_().m19041a(str2), mo18273F_().m19045a(bundle));
                this.f23086c.mo18790a(str, str2, bundle, j);
            } else if (this.f23060x.m18928G()) {
                int b = mo18274E_().m18467b(str2);
                if (b != 0) {
                    mo18276C_().m19022d().m19013a("Invalid event name. Event will not be logged (FE)", mo18273F_().m19041a(str2));
                    mo18274E_();
                    String a = C4111js.m18481a(str2, 40, true);
                    if (str2 != null) {
                        i2 = str2.length();
                    }
                    this.f23060x.m18905i().m18482a(str3, b, "_ev", a, i2);
                    return;
                }
                List<String> a2 = C3321h.m21039a((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
                String str5 = null;
                Bundle a3 = mo18274E_().m18476a(str3, str2, bundle, a2, z3, true);
                C4051hn hnVar = (a3 == null || !a3.containsKey("_sc") || !a3.containsKey("_si")) ? null : new C4051hn(a3.getString("_sn"), a3.getString("_sc"), Long.valueOf(a3.getLong("_si")).longValue());
                C4051hn hnVar2 = hnVar == null ? B : hnVar;
                if (mo18278A_().m18391p(str3)) {
                    mo18247z_();
                    if (mo18256e().m18716B() != null && "_ae".equals(str2)) {
                        long b2 = mo18248u().f23286b.m18623b();
                        if (b2 > 0) {
                            mo18274E_().m18498a(a3, b2);
                        }
                    }
                }
                if (C3690iz.m20010b() && mo18278A_().m18419a(C4132o.f23463aR)) {
                    if (!C7025as.f35422c.equals(str) && "_ssr".equals(str2)) {
                        C4111js E_ = mo18274E_();
                        String string = a3.getString("_ffr");
                        if (!C3308aa.m21100b(string)) {
                            str5 = string.trim();
                        }
                        if (C4111js.m18456d(str5, E_.mo18277B_().f22876w.m18979a())) {
                            E_.mo18276C_().m19017w().m19014a("Not logging duplicate session_start_with_rollout event");
                            z4 = false;
                        } else {
                            E_.mo18277B_().f22876w.m18978a(str5);
                            z4 = true;
                        }
                        if (!z4) {
                            return;
                        }
                    } else if ("_ae".equals(str2)) {
                        String a4 = mo18274E_().mo18277B_().f22876w.m18979a();
                        if (!TextUtils.isEmpty(a4)) {
                            a3.putString("_ffr", a4);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(a3);
                long nextLong = mo18274E_().m18458d().nextLong();
                if (mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23443Y) && mo18277B_().f22870q.m18983a() > 0 && mo18277B_().m19002a(j) && mo18277B_().f22873t.m18981a()) {
                    mo18276C_().m19016x().m19014a("Current session is expired, remove the session number, ID, and engagement time");
                    if (mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23439U)) {
                        m18760a(C7025as.f35422c, "_sid", (Object) null, mo18249l().mo21031a());
                    }
                    if (mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23440V)) {
                        m18760a(C7025as.f35422c, "_sno", (Object) null, mo18249l().mo21031a());
                    }
                    if (C3749ld.m19938b() && mo18278A_().m18403e(mo18260c().m19053B(), C4132o.f23492aw)) {
                        m18760a(C7025as.f35422c, "_se", (Object) null, mo18249l().mo21031a());
                    }
                }
                if (!mo18278A_().m18392o(mo18260c().m19053B())) {
                    str4 = str2;
                } else if (a3.getLong(FirebaseAnalytics.C4375b.f24946i, 0L) == 1) {
                    mo18276C_().m19016x().m19014a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    str4 = str2;
                    this.f23060x.m18909e().f23285a.m18619a(j, true);
                } else {
                    str4 = str2;
                }
                String[] strArr = (String[]) a3.keySet().toArray(new String[bundle.size()]);
                Arrays.sort(strArr);
                int length = strArr.length;
                int i5 = 0;
                int i6 = 0;
                while (i6 < length) {
                    String str6 = strArr[i6];
                    Object obj = a3.get(str6);
                    mo18274E_();
                    Bundle[] a5 = C4111js.m18486a(obj);
                    if (a5 != null) {
                        length = length;
                        a3.putInt(str6, a5.length);
                        int i7 = 0;
                        while (i7 < a5.length) {
                            Bundle bundle2 = a5[i7];
                            C4050hm.m18709a(hnVar2, bundle2, true);
                            Bundle a6 = mo18274E_().m18476a(str3, "_ep", bundle2, a2, z3, false);
                            a6.putString("_en", str4);
                            a6.putLong("_eid", nextLong);
                            a6.putString("_gn", str6);
                            a6.putInt("_ll", a5.length);
                            a6.putInt("_i", i7);
                            arrayList.add(a6);
                            i7++;
                            a3 = a3;
                            arrayList = arrayList;
                            i5 = i5;
                            nextLong = nextLong;
                            i6 = i6;
                            hnVar2 = hnVar2;
                            a2 = a2;
                        }
                        a2 = a2;
                        i = i6;
                        nextLong = nextLong;
                        arrayList = arrayList;
                        hnVar2 = hnVar2;
                        a3 = a3;
                        i5 += a5.length;
                    } else {
                        a2 = a2;
                        length = length;
                        i = i6;
                        nextLong = nextLong;
                        arrayList = arrayList;
                        hnVar2 = hnVar2;
                        a3 = a3;
                    }
                    i6 = i + 1;
                    strArr = strArr;
                }
                ArrayList arrayList2 = arrayList;
                if (i5 != 0) {
                    a3.putLong("_eid", nextLong);
                    a3.putInt("_epc", i5);
                }
                int i8 = 0;
                while (i8 < arrayList2.size()) {
                    Bundle bundle3 = (Bundle) arrayList2.get(i8);
                    String str7 = i8 != 0 ? "_ep" : str4;
                    bundle3.putString("_o", str);
                    Bundle a7 = z2 ? mo18274E_().m18500a(bundle3) : bundle3;
                    mo18276C_().m19017w().m19012a("Logging event (FE)", mo18273F_().m19041a(str4), mo18273F_().m19045a(a7));
                    mo18258d().m18679a(new zzan(str7, new zzam(a7), str, j), str3);
                    if (!equals) {
                        for (AbstractC4017gg ggVar : this.f23087d) {
                            ggVar.mo16818a(str, str2, new Bundle(a7), j);
                        }
                    }
                    i8++;
                    arrayList2 = arrayList2;
                    str4 = str4;
                }
                mo18247z_();
                if (mo18256e().m18716B() != null && "_ae".equals(str4)) {
                    mo18248u().m18637a(true, true);
                }
            }
        } else {
            mo18276C_().m19017w().m19012a("Dropping non-safelisted event. event name, origin", str2, str);
        }
    }

    /* renamed from: a */
    public final void m18761a(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        boolean z3;
        mo18253h();
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (z2 && this.f23086c != null && !C4111js.m18454e(str2)) {
            z3 = false;
            m18747b(str3, str2, j, bundle2, z2, z3, !z, null);
        }
        z3 = true;
        m18747b(str3, str2, j, bundle2, z2, z3, !z, null);
    }

    /* renamed from: b */
    private final void m18747b(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        mo18275D_().m18946a(new RunnableC4020gj(this, str, str2, j, C4111js.m18468b(bundle), z, z2, z3, str3));
    }

    /* renamed from: a */
    public final void m18759a(String str, String str2, Object obj, boolean z) {
        m18758a(str, str2, obj, z, mo18249l().mo21031a());
    }

    /* renamed from: a */
    public final void m18758a(String str, String str2, Object obj, boolean z, long j) {
        String str3 = str == null ? "app" : str;
        int i = 6;
        int i2 = 0;
        if (z) {
            i = mo18274E_().m18461c(str2);
        } else {
            C4111js E_ = mo18274E_();
            if (E_.m18479a("user property", str2)) {
                if (!E_.m18474a("user property", C4014gd.f23069b, str2)) {
                    i = 15;
                } else if (E_.m18483a("user property", 24, str2)) {
                    i = 0;
                }
            }
        }
        if (i != 0) {
            mo18274E_();
            String a = C4111js.m18481a(str2, 24, true);
            if (str2 != null) {
                i2 = str2.length();
            }
            this.f23060x.m18905i().m18507a(i, "_ev", a, i2);
        } else if (obj != null) {
            int b = mo18274E_().m18466b(str2, obj);
            if (b != 0) {
                mo18274E_();
                String a2 = C4111js.m18481a(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i2 = String.valueOf(obj).length();
                }
                this.f23060x.m18905i().m18507a(b, "_ev", a2, i2);
                return;
            }
            Object c = mo18274E_().m18460c(str2, obj);
            if (c != null) {
                m18764a(str3, str2, j, c);
            }
        } else {
            m18764a(str3, str2, j, (Object) null);
        }
    }

    /* renamed from: a */
    private final void m18764a(String str, String str2, long j, Object obj) {
        mo18275D_().m18946a(new RunnableC4023gm(this, str, str2, obj, j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18760a(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.C3156aa.m21633a(r9)
            com.google.android.gms.common.internal.C3156aa.m21633a(r10)
            r8.mo18251j()
            r8.mo18253h()
            r8.m19071w()
            com.google.android.gms.measurement.internal.kg r0 = r8.mo18278A_()
            com.google.android.gms.measurement.internal.dt r1 = r8.mo18260c()
            java.lang.String r1 = r1.m19053B()
            com.google.android.gms.measurement.internal.dp<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.C4132o.f23477ah
            boolean r0 = r0.m18403e(r1, r2)
            if (r0 == 0) goto L_0x0080
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0080
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L_0x006e
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x006e
            java.lang.String r10 = "false"
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            boolean r10 = r10.equals(r11)
            r0 = 1
            if (r10 == 0) goto L_0x004a
            r10 = r0
            goto L_0x004c
        L_0x004a:
            r10 = 0
        L_0x004c:
            java.lang.Long r11 = java.lang.Long.valueOf(r10)
            java.lang.String r10 = "_npa"
            com.google.android.gms.measurement.internal.ek r2 = r8.mo18277B_()
            com.google.android.gms.measurement.internal.en r2 = r2.f22867n
            r3 = r11
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x0066
            java.lang.String r0 = "true"
            goto L_0x0068
        L_0x0066:
            java.lang.String r0 = "false"
        L_0x0068:
            r2.m18978a(r0)
            r3 = r10
            r6 = r11
            goto L_0x0082
        L_0x006e:
            if (r11 != 0) goto L_0x0080
            java.lang.String r10 = "_npa"
            com.google.android.gms.measurement.internal.ek r0 = r8.mo18277B_()
            com.google.android.gms.measurement.internal.en r0 = r0.f22867n
            java.lang.String r1 = "unset"
            r0.m18978a(r1)
            r3 = r10
            r6 = r11
            goto L_0x0082
        L_0x0080:
            r3 = r10
            r6 = r11
        L_0x0082:
            com.google.android.gms.measurement.internal.fb r10 = r8.f23060x
            boolean r10 = r10.m18933B()
            if (r10 != 0) goto L_0x0098
            com.google.android.gms.measurement.internal.dw r9 = r8.mo18276C_()
            com.google.android.gms.measurement.internal.dy r9 = r9.m19017w()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.m19014a(r10)
            return
        L_0x0098:
            com.google.android.gms.measurement.internal.fb r10 = r8.f23060x
            boolean r10 = r10.m18928G()
            if (r10 != 0) goto L_0x00a1
            return
        L_0x00a1:
            com.google.android.gms.measurement.internal.dw r10 = r8.mo18276C_()
            com.google.android.gms.measurement.internal.dy r10 = r10.m19017w()
            java.lang.String r11 = "Setting user property (FE)"
            com.google.android.gms.measurement.internal.du r0 = r8.mo18273F_()
            java.lang.String r0 = r0.m19041a(r3)
            r10.m19012a(r11, r0, r6)
            com.google.android.gms.measurement.internal.zzkj r10 = new com.google.android.gms.measurement.internal.zzkj
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.hr r9 = r8.mo18258d()
            r9.m18678a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4019gi.m18760a(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* renamed from: c */
    public final List<zzkj> m18738c(boolean z) {
        mo18253h();
        m19071w();
        mo18276C_().m19017w().m19014a("Fetching user attributes (FE)");
        if (mo18275D_().m18939c()) {
            mo18276C_().m19035I_().m19014a("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        } else if (C4125kf.m18422a()) {
            mo18276C_().m19035I_().m19014a("Cannot get all user properties from main thread");
            return Collections.emptyList();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f23060x.mo18275D_().m18946a(new RunnableC4022gl(this, atomicReference, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f15193a);
                } catch (InterruptedException e) {
                    mo18276C_().m19021e().m19013a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list != null) {
                return list;
            }
            mo18276C_().m19021e().m19014a("Timed out waiting for get user properties");
            return Collections.emptyList();
        }
    }

    @Nullable
    /* renamed from: H */
    public final String m18782H() {
        mo18253h();
        return this.f23089f.get();
    }

    @Nullable
    /* renamed from: c */
    public final String m18741c(long j) {
        if (mo18275D_().m18939c()) {
            mo18276C_().m19035I_().m19014a("Cannot retrieve app instance id from analytics worker thread");
            return null;
        } else if (C4125kf.m18422a()) {
            mo18276C_().m19035I_().m19014a("Cannot retrieve app instance id from main thread");
            return null;
        } else {
            long b = mo18249l().mo21030b();
            String e = m18734e(120000L);
            long b2 = mo18249l().mo21030b() - b;
            return (e != null || b2 >= 120000) ? e : m18734e(120000 - b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18768a(@Nullable String str) {
        this.f23089f.set(str);
    }

    @Nullable
    /* renamed from: e */
    private final String m18734e(long j) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            mo18275D_().m18946a(new RunnableC4025go(this, atomicReference));
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                mo18276C_().m19021e().m19014a("Interrupted waiting for app instance id");
                return null;
            }
        }
        return (String) atomicReference.get();
    }

    /* renamed from: d */
    public final void m18737d(long j) {
        m18768a((String) null);
        mo18275D_().m18946a(new RunnableC4024gn(this, j));
    }

    @WorkerThread
    /* renamed from: I */
    public final void m18781I() {
        mo18251j();
        mo18253h();
        m19071w();
        if (this.f23060x.m18928G()) {
            if (mo18278A_().m18403e(this.f23060x.m18894y().m19053B(), C4132o.f23446aA)) {
                C4126kg A_ = mo18278A_();
                A_.mo18247z_();
                Boolean b = A_.m18413b("google_analytics_deferred_deep_link_enabled");
                if (b != null && b.booleanValue()) {
                    mo18276C_().m19017w().m19014a("Deferred Deep Link feature enabled.");
                    mo18275D_().m18946a(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.gh

                        /* renamed from: a */
                        private final C4019gi f23083a;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23083a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C4019gi giVar = this.f23083a;
                            giVar.mo18251j();
                            if (giVar.mo18277B_().f22874u.m18981a()) {
                                giVar.mo18276C_().m19017w().m19014a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a = giVar.mo18277B_().f22875v.m18983a();
                            giVar.mo18277B_().f22875v.m18982a(1 + a);
                            if (a >= 5) {
                                giVar.mo18276C_().m19021e().m19014a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                giVar.mo18277B_().f22874u.m18980a(true);
                                return;
                            }
                            giVar.f23060x.m18927H();
                        }
                    });
                }
            }
            mo18258d().m18698E();
            this.f23085b = false;
            String v = mo18277B_().m18987v();
            if (!TextUtils.isEmpty(v)) {
                mo18250k().m18804A();
                if (!v.equals(Build.VERSION.RELEASE)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", v);
                    m18763a(C7025as.f35422c, "_ou", bundle);
                }
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18773a(AbstractC4013gc gcVar) {
        AbstractC4013gc gcVar2;
        mo18251j();
        mo18253h();
        m19071w();
        if (!(gcVar == null || gcVar == (gcVar2 = this.f23086c))) {
            C3156aa.m21630a(gcVar2 == null, "EventInterceptor already set.");
        }
        this.f23086c = gcVar;
    }

    /* renamed from: a */
    public final void m18772a(AbstractC4017gg ggVar) {
        mo18253h();
        m19071w();
        C3156aa.m21635a(ggVar);
        if (!this.f23087d.add(ggVar)) {
            mo18276C_().m19021e().m19014a("OnEventListener already registered");
        }
    }

    /* renamed from: b */
    public final void m18749b(AbstractC4017gg ggVar) {
        mo18253h();
        m19071w();
        C3156aa.m21635a(ggVar);
        if (!this.f23087d.remove(ggVar)) {
            mo18276C_().m19021e().m19014a("OnEventListener had not been registered");
        }
    }

    /* renamed from: a */
    public final void m18775a(Bundle bundle) {
        m18774a(bundle, mo18249l().mo21031a());
    }

    /* renamed from: a */
    public final void m18774a(Bundle bundle, long j) {
        C3156aa.m21635a(bundle);
        mo18253h();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(C1654b.f11264at))) {
            mo18276C_().m19021e().m19014a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(C1654b.f11264at);
        m18750b(bundle2, j);
    }

    /* renamed from: b */
    public final void m18751b(Bundle bundle) {
        C3156aa.m21635a(bundle);
        C3156aa.m21633a(bundle.getString(C1654b.f11264at));
        mo18254g();
        m18750b(new Bundle(bundle), mo18249l().mo21031a());
    }

    /* renamed from: b */
    private final void m18750b(Bundle bundle, long j) {
        C3156aa.m21635a(bundle);
        C4008fy.m18799a(bundle, C1654b.f11264at, String.class, null);
        C4008fy.m18799a(bundle, "origin", String.class, null);
        C4008fy.m18799a(bundle, "name", String.class, null);
        C4008fy.m18799a(bundle, "value", Object.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22652d, String.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22653e, Long.class, 0L);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22654f, String.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22655g, Bundle.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22656h, String.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22657i, Bundle.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22658j, Long.class, 0L);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22659k, String.class, null);
        C4008fy.m18799a(bundle, C3839a.C3840a.f22660l, Bundle.class, null);
        C3156aa.m21633a(bundle.getString("name"));
        C3156aa.m21633a(bundle.getString("origin"));
        C3156aa.m21635a(bundle.get("value"));
        bundle.putLong(C3839a.C3840a.f22661m, j);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
        if (mo18274E_().m18461c(string) != 0) {
            mo18276C_().m19035I_().m19013a("Invalid conditional user property name", mo18273F_().m19037c(string));
        } else if (mo18274E_().m18466b(string, obj) != 0) {
            mo18276C_().m19035I_().m19012a("Invalid conditional user property value", mo18273F_().m19037c(string), obj);
        } else {
            Object c = mo18274E_().m18460c(string, obj);
            if (c == null) {
                mo18276C_().m19035I_().m19012a("Unable to normalize conditional user property value", mo18273F_().m19037c(string), obj);
                return;
            }
            C4008fy.m18800a(bundle, c);
            long j2 = bundle.getLong(C3839a.C3840a.f22653e);
            if (TextUtils.isEmpty(bundle.getString(C3839a.C3840a.f22652d)) || (j2 <= 15552000000L && j2 >= 1)) {
                long j3 = bundle.getLong(C3839a.C3840a.f22658j);
                if (j3 > 15552000000L || j3 < 1) {
                    mo18276C_().m19035I_().m19012a("Invalid conditional user property time to live", mo18273F_().m19037c(string), Long.valueOf(j3));
                } else {
                    mo18275D_().m18946a(new RunnableC4026gp(this, bundle));
                }
            } else {
                mo18276C_().m19035I_().m19012a("Invalid conditional user property timeout", mo18273F_().m19037c(string), Long.valueOf(j2));
            }
        }
    }

    /* renamed from: c */
    public final void m18739c(String str, String str2, Bundle bundle) {
        mo18253h();
        m18744b((String) null, str, str2, bundle);
    }

    /* renamed from: a */
    public final void m18756a(String str, String str2, String str3, Bundle bundle) {
        C3156aa.m21633a(str);
        mo18254g();
        m18744b(str, str2, str3, bundle);
    }

    /* renamed from: b */
    private final void m18744b(String str, String str2, String str3, Bundle bundle) {
        long a = mo18249l().mo21031a();
        C3156aa.m21633a(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString(C1654b.f11264at, str);
        }
        bundle2.putString("name", str2);
        bundle2.putLong(C3839a.C3840a.f22661m, a);
        if (str3 != null) {
            bundle2.putString(C3839a.C3840a.f22659k, str3);
            bundle2.putBundle(C3839a.C3840a.f22660l, bundle);
        }
        mo18275D_().m18946a(new RunnableC4029gs(this, bundle2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m18740c(Bundle bundle) {
        mo18251j();
        m19071w();
        C3156aa.m21635a(bundle);
        C3156aa.m21633a(bundle.getString("name"));
        C3156aa.m21633a(bundle.getString("origin"));
        C3156aa.m21635a(bundle.get("value"));
        if (!this.f23060x.m18933B()) {
            mo18276C_().m19017w().m19014a("Conditional property not sent since collection is disabled");
            return;
        }
        zzkj zzkjVar = new zzkj(bundle.getString("name"), bundle.getLong(C3839a.C3840a.f22663o), bundle.get("value"), bundle.getString("origin"));
        try {
            zzan a = mo18274E_().m18477a(bundle.getString(C1654b.f11264at), bundle.getString(C3839a.C3840a.f22656h), bundle.getBundle(C3839a.C3840a.f22657i), bundle.getString("origin"), 0L, true, false);
            mo18258d().m18677a(new zzv(bundle.getString(C1654b.f11264at), bundle.getString("origin"), zzkjVar, bundle.getLong(C3839a.C3840a.f22661m), false, bundle.getString(C3839a.C3840a.f22652d), mo18274E_().m18477a(bundle.getString(C1654b.f11264at), bundle.getString(C3839a.C3840a.f22654f), bundle.getBundle(C3839a.C3840a.f22655g), bundle.getString("origin"), 0L, true, false), bundle.getLong(C3839a.C3840a.f22653e), a, bundle.getLong(C3839a.C3840a.f22658j), mo18274E_().m18477a(bundle.getString(C1654b.f11264at), bundle.getString(C3839a.C3840a.f22659k), bundle.getBundle(C3839a.C3840a.f22660l), bundle.getString("origin"), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m18736d(Bundle bundle) {
        mo18251j();
        m19071w();
        C3156aa.m21635a(bundle);
        C3156aa.m21633a(bundle.getString("name"));
        if (!this.f23060x.m18933B()) {
            mo18276C_().m19017w().m19014a("Conditional property not cleared since collection is disabled");
            return;
        }
        try {
            mo18258d().m18677a(new zzv(bundle.getString(C1654b.f11264at), bundle.getString("origin"), new zzkj(bundle.getString("name"), 0L, null, null), bundle.getLong(C3839a.C3840a.f22661m), bundle.getBoolean(C3839a.C3840a.f22662n), bundle.getString(C3839a.C3840a.f22652d), null, bundle.getLong(C3839a.C3840a.f22653e), null, bundle.getLong(C3839a.C3840a.f22658j), mo18274E_().m18477a(bundle.getString(C1654b.f11264at), bundle.getString(C3839a.C3840a.f22659k), bundle.getBundle(C3839a.C3840a.f22660l), bundle.getString("origin"), bundle.getLong(C3839a.C3840a.f22661m), true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m18767a(String str, String str2) {
        mo18253h();
        return m18745b((String) null, str, str2);
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m18757a(String str, String str2, String str3) {
        C3156aa.m21633a(str);
        mo18254g();
        return m18745b(str, str2, str3);
    }

    @VisibleForTesting
    /* renamed from: b */
    private final ArrayList<Bundle> m18745b(String str, String str2, String str3) {
        if (mo18275D_().m18939c()) {
            mo18276C_().m19035I_().m19014a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        } else if (C4125kf.m18422a()) {
            mo18276C_().m19035I_().m19014a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f23060x.mo18275D_().m18946a(new RunnableC4028gr(this, atomicReference, str, str2, str3));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f15193a);
                } catch (InterruptedException e) {
                    mo18276C_().m19021e().m19012a("Interrupted waiting for get conditional user properties", str, e);
                }
            }
            List list = (List) atomicReference.get();
            if (list != null) {
                return C4111js.m18464b(list);
            }
            mo18276C_().m19021e().m19013a("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
    }

    /* renamed from: a */
    public final Map<String, Object> m18754a(String str, String str2, boolean z) {
        mo18253h();
        return m18743b((String) null, str, str2, z);
    }

    /* renamed from: a */
    public final Map<String, Object> m18755a(String str, String str2, String str3, boolean z) {
        C3156aa.m21633a(str);
        mo18254g();
        return m18743b(str, str2, str3, z);
    }

    @VisibleForTesting
    /* renamed from: b */
    private final Map<String, Object> m18743b(String str, String str2, String str3, boolean z) {
        if (mo18275D_().m18939c()) {
            mo18276C_().m19035I_().m19014a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        } else if (C4125kf.m18422a()) {
            mo18276C_().m19035I_().m19014a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f23060x.mo18275D_().m18946a(new RunnableC4030gt(this, atomicReference, str, str2, str3, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f15193a);
                } catch (InterruptedException e) {
                    mo18276C_().m19021e().m19013a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list == null) {
                mo18276C_().m19021e().m19014a("Timed out waiting for handle get user properties");
                return Collections.emptyMap();
            }
            ArrayMap aVar = new ArrayMap(list.size());
            for (zzkj zzkjVar : list) {
                aVar.put(zzkjVar.f23538a, zzkjVar.m18239a());
            }
            return aVar;
        }
    }

    @Nullable
    /* renamed from: J */
    public final String m18780J() {
        C4051hn C = this.f23060x.m18897v().m18715C();
        if (C != null) {
            return C.f23172a;
        }
        return null;
    }

    @Nullable
    /* renamed from: K */
    public final String m18779K() {
        C4051hn C = this.f23060x.m18897v().m18715C();
        if (C != null) {
            return C.f23173b;
        }
        return null;
    }

    @Nullable
    /* renamed from: L */
    public final String m18778L() {
        if (this.f23060x.m18901o() != null) {
            return this.f23060x.m18901o();
        }
        try {
            return C3062h.m22004a();
        } catch (IllegalStateException e) {
            this.f23060x.mo18276C_().m19035I_().m19013a("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C4143z mo18271a() {
        return super.mo18271a();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C4019gi mo18264b() {
        return super.mo18264b();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3949dt mo18260c() {
        return super.mo18260c();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4055hr mo18258d() {
        return super.mo18258d();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C4050hm mo18256e() {
        return super.mo18256e();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3948ds mo18255f() {
        return super.mo18255f();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C4084it mo18248u() {
        return super.mo18248u();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
