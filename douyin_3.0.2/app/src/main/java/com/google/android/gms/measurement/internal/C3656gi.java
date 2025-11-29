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
import com.alipay.sdk.app.p107a.C1442b;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.api.internal.C2699h;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2945aa;
import com.google.android.gms.common.util.C2958h;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C3327iz;
import com.google.android.gms.internal.measurement.C3386ld;
import com.google.android.gms.measurement.p199a.C3476a;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gi */
/* loaded from: classes.dex */
public final class C3656gi extends AbstractC3569dc {
    @VisibleForTesting

    /* renamed from: a */
    protected C3676hb f21058a;

    /* renamed from: c */
    private AbstractC3650gc f21060c;

    /* renamed from: e */
    private boolean f21062e;

    /* renamed from: d */
    private final Set<AbstractC3654gg> f21061d = new CopyOnWriteArraySet();
    @VisibleForTesting

    /* renamed from: b */
    protected boolean f21059b = true;

    /* renamed from: f */
    private final AtomicReference<String> f21063f = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: protected */
    public C3656gi(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return false;
    }

    /* renamed from: B */
    public final void m16203B() {
        if (mo15686H_().getApplicationContext() instanceof Application) {
            ((Application) mo15686H_().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f21058a);
        }
    }

    /* renamed from: C */
    public final Boolean m16202C() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) mo15689E_().m16359a(atomicReference, 15000L, "boolean test flag value", new RunnableC3658gk(this, atomicReference));
    }

    /* renamed from: D */
    public final String m16201D() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) mo15689E_().m16359a(atomicReference, 15000L, "String test flag value", new RunnableC3668gu(this, atomicReference));
    }

    /* renamed from: E */
    public final Long m16200E() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) mo15689E_().m16359a(atomicReference, 15000L, "long test flag value", new RunnableC3670gw(this, atomicReference));
    }

    /* renamed from: F */
    public final Integer m16199F() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) mo15689E_().m16359a(atomicReference, 15000L, "int test flag value", new RunnableC3669gv(this, atomicReference));
    }

    /* renamed from: G */
    public final Double m16198G() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) mo15689E_().m16359a(atomicReference, 15000L, "double test flag value", new RunnableC3672gy(this, atomicReference));
    }

    /* renamed from: a */
    public final void m16168a(boolean z) {
        m16486w();
        mo15667h();
        mo15689E_().m16361a(new RunnableC3671gx(this, z));
    }

    /* renamed from: b */
    public final void m16157b(boolean z) {
        m16486w();
        mo15667h();
        mo15689E_().m16361a(new RunnableC3675ha(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m16150d(boolean z) {
        mo15665j();
        mo15667h();
        m16486w();
        mo15690D_().m16432w().m16428a("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        mo15691C_().m16412b(z);
        m16192M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: M */
    public final void m16192M() {
        if (mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21451ah)) {
            mo15665j();
            String a = mo15691C_().f20841n.m16394a();
            if (a != null) {
                if ("unset".equals(a)) {
                    m16175a("app", "_npa", (Object) null, mo15663l().mo18446a());
                } else {
                    m16175a("app", "_npa", Long.valueOf("true".equals(a) ? 1L : 0L), mo15663l().mo18446a());
                }
            }
        }
        if (!this.f21034x.m16348B() || !this.f21059b) {
            mo15690D_().m16432w().m16429a("Updating Scion state (FE)");
            mo15672d().m16115C();
            return;
        }
        mo15690D_().m16432w().m16429a("Recording app launch after enabling measurement for the first time (FE)");
        m16196I();
    }

    /* renamed from: a */
    public final void m16191a(long j) {
        mo15667h();
        mo15689E_().m16361a(new RunnableC3673gz(this, j));
    }

    /* renamed from: b */
    public final void m16167b(long j) {
        mo15667h();
        mo15689E_().m16361a(new RunnableC3677hc(this, j));
    }

    /* renamed from: a */
    public final void m16177a(String str, String str2, Bundle bundle, boolean z) {
        m16176a(str, str2, bundle, false, true, mo15663l().mo18446a());
    }

    /* renamed from: a */
    public final void m16178a(String str, String str2, Bundle bundle) {
        m16176a(str, str2, bundle, true, true, mo15663l().mo18446a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final void m16161b(String str, String str2, Bundle bundle) {
        mo15667h();
        mo15665j();
        m16181a(str, str2, mo15663l().mo18446a(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16181a(String str, String str2, long j, Bundle bundle) {
        mo15667h();
        mo15665j();
        m16180a(str, str2, j, bundle, true, this.f21060c == null || C3748js.m15869e(str2), false, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16180a(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        String str4;
        int i;
        boolean z4;
        Class<?> cls;
        List<String> G;
        C2793aa.m19048a(str);
        C2793aa.m19050a(bundle);
        mo15665j();
        m16486w();
        if (!this.f21034x.m16348B()) {
            mo15690D_().m16432w().m16429a("Event not sent since app measurement is disabled");
        } else if (!mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21461ar) || (G = mo15674c().m16463G()) == null || G.contains(str2)) {
            int i2 = 0;
            if (!this.f21062e) {
                this.f21062e = true;
                try {
                    if (!this.f21034x.m16313u()) {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, mo15686H_().getClassLoader());
                    } else {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                    }
                    try {
                        cls.getDeclaredMethod("initialize", Context.class).invoke(null, mo15686H_());
                    } catch (Exception e) {
                        mo15690D_().m16436e().m16428a("Failed to invoke Tag Manager's initialize() method", e);
                    }
                } catch (ClassNotFoundException unused) {
                    mo15690D_().m16433v().m16429a("Tag Manager is not found and thus will not be used");
                }
            }
            if (mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21422aC) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
                m16175a(Debug.f31904c, "_lgclid", bundle.getString("gclid"), mo15663l().mo18446a());
            }
            if (z3) {
                mo15693A_();
                if (!"_iap".equals(str2)) {
                    C3748js i3 = this.f21034x.m16320i();
                    int i4 = 2;
                    if (i3.m15894a(NotificationCompat.f2834ag, str2)) {
                        if (!i3.m15889a(NotificationCompat.f2834ag, C3649gb.f21041c, str2)) {
                            i4 = 13;
                        } else if (i3.m15898a(NotificationCompat.f2834ag, 40, str2)) {
                            i4 = 0;
                        }
                    }
                    if (i4 != 0) {
                        mo15690D_().m16437d().m16428a("Invalid public event name. Event will not be logged (FE)", mo15687G_().m16456a(str2));
                        this.f21034x.m16320i();
                        this.f21034x.m16320i().m15922a(i4, "_ev", C3748js.m15896a(str2, 40, true), str2 != null ? str2.length() : 0);
                        return;
                    }
                }
            }
            mo15693A_();
            C3688hn B = mo15670e().m16131B();
            if (B != null && !bundle.containsKey("_sc")) {
                B.f21149d = true;
            }
            C3687hm.m16124a(B, bundle, z && z3);
            boolean equals = "am".equals(str);
            boolean e2 = C3748js.m15869e(str2);
            if (z && this.f21060c != null && !e2 && !equals) {
                mo15690D_().m16432w().m16427a("Passing event to registered event handler (FE)", mo15687G_().m16456a(str2), mo15687G_().m16460a(bundle));
                this.f21060c.mo16205a(str, str2, bundle, j);
            } else if (this.f21034x.m16343G()) {
                int b = mo15688F_().m15882b(str2);
                if (b != 0) {
                    mo15690D_().m16437d().m16428a("Invalid event name. Event will not be logged (FE)", mo15687G_().m16456a(str2));
                    mo15688F_();
                    String a = C3748js.m15896a(str2, 40, true);
                    if (str2 != null) {
                        i2 = str2.length();
                    }
                    this.f21034x.m16320i().m15897a(str3, b, "_ev", a, i2);
                    return;
                }
                List<String> a2 = C2958h.m18454a((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
                String str5 = null;
                Bundle a3 = mo15688F_().m15891a(str3, str2, bundle, a2, z3, true);
                C3688hn hnVar = (a3 == null || !a3.containsKey("_sc") || !a3.containsKey("_si")) ? null : new C3688hn(a3.getString("_sn"), a3.getString("_sc"), Long.valueOf(a3.getLong("_si")).longValue());
                C3688hn hnVar2 = hnVar == null ? B : hnVar;
                if (mo15692B_().m15806p(str3)) {
                    mo15693A_();
                    if (mo15670e().m16131B() != null && "_ae".equals(str2)) {
                        long b2 = mo15662u().f21260b.m16038b();
                        if (b2 > 0) {
                            mo15688F_().m15913a(a3, b2);
                        }
                    }
                }
                if (C3327iz.m17425b() && mo15692B_().m15834a(C3769o.f21437aR)) {
                    if (!Debug.f31904c.equals(str) && "_ssr".equals(str2)) {
                        C3748js F_ = mo15688F_();
                        String string = a3.getString("_ffr");
                        if (!C2945aa.m18515b(string)) {
                            str5 = string.trim();
                        }
                        if (C3748js.m15871d(str5, F_.mo15691C_().f20850w.m16394a())) {
                            F_.mo15690D_().m16432w().m16429a("Not logging duplicate session_start_with_rollout event");
                            z4 = false;
                        } else {
                            F_.mo15691C_().f20850w.m16393a(str5);
                            z4 = true;
                        }
                        if (!z4) {
                            return;
                        }
                    } else if ("_ae".equals(str2)) {
                        String a4 = mo15688F_().mo15691C_().f20850w.m16394a();
                        if (!TextUtils.isEmpty(a4)) {
                            a3.putString("_ffr", a4);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(a3);
                long nextLong = mo15688F_().m15873d().nextLong();
                if (mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21417Y) && mo15691C_().f20844q.m16398a() > 0 && mo15691C_().m16417a(j) && mo15691C_().f20847t.m16396a()) {
                    mo15690D_().m16431x().m16429a("Current session is expired, remove the session number, ID, and engagement time");
                    if (mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21413U)) {
                        m16175a(Debug.f31904c, "_sid", (Object) null, mo15663l().mo18446a());
                    }
                    if (mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21414V)) {
                        m16175a(Debug.f31904c, "_sno", (Object) null, mo15663l().mo18446a());
                    }
                    if (C3386ld.m17353b() && mo15692B_().m15818e(mo15674c().m16468B(), C3769o.f21466aw)) {
                        m16175a(Debug.f31904c, "_se", (Object) null, mo15663l().mo18446a());
                    }
                }
                if (!mo15692B_().m15807o(mo15674c().m16468B())) {
                    str4 = str2;
                } else if (a3.getLong(FirebaseAnalytics.C4012b.f22920i, 0L) == 1) {
                    mo15690D_().m16431x().m16429a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    str4 = str2;
                    this.f21034x.m16324e().f21259a.m16034a(j, true);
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
                    mo15688F_();
                    Bundle[] a5 = C3748js.m15901a(obj);
                    if (a5 != null) {
                        length = length;
                        a3.putInt(str6, a5.length);
                        int i7 = 0;
                        while (i7 < a5.length) {
                            Bundle bundle2 = a5[i7];
                            C3687hm.m16124a(hnVar2, bundle2, true);
                            Bundle a6 = mo15688F_().m15891a(str3, "_ep", bundle2, a2, z3, false);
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
                    Bundle a7 = z2 ? mo15688F_().m15915a(bundle3) : bundle3;
                    mo15690D_().m16432w().m16427a("Logging event (FE)", mo15687G_().m16456a(str4), mo15687G_().m16460a(a7));
                    mo15672d().m16094a(new zzan(str7, new zzam(a7), str, j), str3);
                    if (!equals) {
                        for (AbstractC3654gg ggVar : this.f21061d) {
                            ggVar.mo14233a(str, str2, new Bundle(a7), j);
                        }
                    }
                    i8++;
                    arrayList2 = arrayList2;
                    str4 = str4;
                }
                mo15693A_();
                if (mo15670e().m16131B() != null && "_ae".equals(str4)) {
                    mo15662u().m16052a(true, true);
                }
            }
        } else {
            mo15690D_().m16432w().m16427a("Dropping non-safelisted event. event name, origin", str2, str);
        }
    }

    /* renamed from: a */
    public final void m16176a(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        boolean z3;
        mo15667h();
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (z2 && this.f21060c != null && !C3748js.m15869e(str2)) {
            z3 = false;
            m16162b(str3, str2, j, bundle2, z2, z3, !z, null);
        }
        z3 = true;
        m16162b(str3, str2, j, bundle2, z2, z3, !z, null);
    }

    /* renamed from: b */
    private final void m16162b(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        mo15689E_().m16361a(new RunnableC3657gj(this, str, str2, j, C3748js.m15883b(bundle), z, z2, z3, str3));
    }

    /* renamed from: a */
    public final void m16174a(String str, String str2, Object obj, boolean z) {
        m16173a(str, str2, obj, z, mo15663l().mo18446a());
    }

    /* renamed from: a */
    public final void m16173a(String str, String str2, Object obj, boolean z, long j) {
        String str3 = str == null ? "app" : str;
        int i = 6;
        int i2 = 0;
        if (z) {
            i = mo15688F_().m15876c(str2);
        } else {
            C3748js F_ = mo15688F_();
            if (F_.m15894a("user property", str2)) {
                if (!F_.m15889a("user property", C3651gd.f21043b, str2)) {
                    i = 15;
                } else if (F_.m15898a("user property", 24, str2)) {
                    i = 0;
                }
            }
        }
        if (i != 0) {
            mo15688F_();
            String a = C3748js.m15896a(str2, 24, true);
            if (str2 != null) {
                i2 = str2.length();
            }
            this.f21034x.m16320i().m15922a(i, "_ev", a, i2);
        } else if (obj != null) {
            int b = mo15688F_().m15881b(str2, obj);
            if (b != 0) {
                mo15688F_();
                String a2 = C3748js.m15896a(str2, 24, true);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    i2 = String.valueOf(obj).length();
                }
                this.f21034x.m16320i().m15922a(b, "_ev", a2, i2);
                return;
            }
            Object c = mo15688F_().m15875c(str2, obj);
            if (c != null) {
                m16179a(str3, str2, j, c);
            }
        } else {
            m16179a(str3, str2, j, (Object) null);
        }
    }

    /* renamed from: a */
    private final void m16179a(String str, String str2, long j, Object obj) {
        mo15689E_().m16361a(new RunnableC3660gm(this, str, str2, obj, j));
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
    public final void m16175a(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.C2793aa.m19048a(r9)
            com.google.android.gms.common.internal.C2793aa.m19048a(r10)
            r8.mo15665j()
            r8.mo15667h()
            r8.m16486w()
            com.google.android.gms.measurement.internal.kg r0 = r8.mo15692B_()
            com.google.android.gms.measurement.internal.dt r1 = r8.mo15674c()
            java.lang.String r1 = r1.m16468B()
            com.google.android.gms.measurement.internal.dp<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.C3769o.f21451ah
            boolean r0 = r0.m15818e(r1, r2)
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
            com.google.android.gms.measurement.internal.ek r2 = r8.mo15691C_()
            com.google.android.gms.measurement.internal.en r2 = r2.f20841n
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
            r2.m16393a(r0)
            r3 = r10
            r6 = r11
            goto L_0x0082
        L_0x006e:
            if (r11 != 0) goto L_0x0080
            java.lang.String r10 = "_npa"
            com.google.android.gms.measurement.internal.ek r0 = r8.mo15691C_()
            com.google.android.gms.measurement.internal.en r0 = r0.f20841n
            java.lang.String r1 = "unset"
            r0.m16393a(r1)
            r3 = r10
            r6 = r11
            goto L_0x0082
        L_0x0080:
            r3 = r10
            r6 = r11
        L_0x0082:
            com.google.android.gms.measurement.internal.fb r10 = r8.f21034x
            boolean r10 = r10.m16348B()
            if (r10 != 0) goto L_0x0098
            com.google.android.gms.measurement.internal.dw r9 = r8.mo15690D_()
            com.google.android.gms.measurement.internal.dy r9 = r9.m16432w()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.m16429a(r10)
            return
        L_0x0098:
            com.google.android.gms.measurement.internal.fb r10 = r8.f21034x
            boolean r10 = r10.m16343G()
            if (r10 != 0) goto L_0x00a1
            return
        L_0x00a1:
            com.google.android.gms.measurement.internal.dw r10 = r8.mo15690D_()
            com.google.android.gms.measurement.internal.dy r10 = r10.m16432w()
            java.lang.String r11 = "Setting user property (FE)"
            com.google.android.gms.measurement.internal.du r0 = r8.mo15687G_()
            java.lang.String r0 = r0.m16456a(r3)
            r10.m16427a(r11, r0, r6)
            com.google.android.gms.measurement.internal.zzkj r10 = new com.google.android.gms.measurement.internal.zzkj
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.hr r9 = r8.mo15672d()
            r9.m16093a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3656gi.m16175a(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    /* renamed from: c */
    public final List<zzkj> m16153c(boolean z) {
        mo15667h();
        m16486w();
        mo15690D_().m16432w().m16429a("Fetching user attributes (FE)");
        if (mo15689E_().m16354c()) {
            mo15690D_().m16450J_().m16429a("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        } else if (C3762kf.m15837a()) {
            mo15690D_().m16450J_().m16429a("Cannot get all user properties from main thread");
            return Collections.emptyList();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f21034x.mo15689E_().m16361a(new RunnableC3659gl(this, atomicReference, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f13167a);
                } catch (InterruptedException e) {
                    mo15690D_().m16436e().m16428a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list != null) {
                return list;
            }
            mo15690D_().m16436e().m16429a("Timed out waiting for get user properties");
            return Collections.emptyList();
        }
    }

    @Nullable
    /* renamed from: H */
    public final String m16197H() {
        mo15667h();
        return this.f21063f.get();
    }

    @Nullable
    /* renamed from: c */
    public final String m16156c(long j) {
        if (mo15689E_().m16354c()) {
            mo15690D_().m16450J_().m16429a("Cannot retrieve app instance id from analytics worker thread");
            return null;
        } else if (C3762kf.m15837a()) {
            mo15690D_().m16450J_().m16429a("Cannot retrieve app instance id from main thread");
            return null;
        } else {
            long b = mo15663l().mo18445b();
            String e = m16149e(120000L);
            long b2 = mo15663l().mo18445b() - b;
            return (e != null || b2 >= 120000) ? e : m16149e(120000 - b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m16183a(@Nullable String str) {
        this.f21063f.set(str);
    }

    @Nullable
    /* renamed from: e */
    private final String m16149e(long j) {
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            mo15689E_().m16361a(new RunnableC3662go(this, atomicReference));
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                mo15690D_().m16436e().m16429a("Interrupted waiting for app instance id");
                return null;
            }
        }
        return (String) atomicReference.get();
    }

    /* renamed from: d */
    public final void m16152d(long j) {
        m16183a((String) null);
        mo15689E_().m16361a(new RunnableC3661gn(this, j));
    }

    @WorkerThread
    /* renamed from: I */
    public final void m16196I() {
        mo15665j();
        mo15667h();
        m16486w();
        if (this.f21034x.m16343G()) {
            if (mo15692B_().m15818e(this.f21034x.m16309y().m16468B(), C3769o.f21420aA)) {
                C3763kg B_ = mo15692B_();
                B_.mo15693A_();
                Boolean b = B_.m15828b("google_analytics_deferred_deep_link_enabled");
                if (b != null && b.booleanValue()) {
                    mo15690D_().m16432w().m16429a("Deferred Deep Link feature enabled.");
                    mo15689E_().m16361a(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.gh

                        /* renamed from: a */
                        private final C3656gi f21057a;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f21057a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C3656gi giVar = this.f21057a;
                            giVar.mo15665j();
                            if (giVar.mo15691C_().f20848u.m16396a()) {
                                giVar.mo15690D_().m16432w().m16429a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a = giVar.mo15691C_().f20849v.m16398a();
                            giVar.mo15691C_().f20849v.m16397a(1 + a);
                            if (a >= 5) {
                                giVar.mo15690D_().m16436e().m16429a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                giVar.mo15691C_().f20848u.m16395a(true);
                                return;
                            }
                            giVar.f21034x.m16342H();
                        }
                    });
                }
            }
            mo15672d().m16113E();
            this.f21059b = false;
            String v = mo15691C_().m16402v();
            if (!TextUtils.isEmpty(v)) {
                mo15664k().m16219A();
                if (!v.equals(Build.VERSION.RELEASE)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", v);
                    m16178a(Debug.f31904c, "_ou", bundle);
                }
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16188a(AbstractC3650gc gcVar) {
        AbstractC3650gc gcVar2;
        mo15665j();
        mo15667h();
        m16486w();
        if (!(gcVar == null || gcVar == (gcVar2 = this.f21060c))) {
            C2793aa.m19045a(gcVar2 == null, "EventInterceptor already set.");
        }
        this.f21060c = gcVar;
    }

    /* renamed from: a */
    public final void m16187a(AbstractC3654gg ggVar) {
        mo15667h();
        m16486w();
        C2793aa.m19050a(ggVar);
        if (!this.f21061d.add(ggVar)) {
            mo15690D_().m16436e().m16429a("OnEventListener already registered");
        }
    }

    /* renamed from: b */
    public final void m16164b(AbstractC3654gg ggVar) {
        mo15667h();
        m16486w();
        C2793aa.m19050a(ggVar);
        if (!this.f21061d.remove(ggVar)) {
            mo15690D_().m16436e().m16429a("OnEventListener had not been registered");
        }
    }

    /* renamed from: a */
    public final void m16190a(Bundle bundle) {
        m16189a(bundle, mo15663l().mo18446a());
    }

    /* renamed from: a */
    public final void m16189a(Bundle bundle, long j) {
        C2793aa.m19050a(bundle);
        mo15667h();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(C1442b.f9734at))) {
            mo15690D_().m16436e().m16429a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(C1442b.f9734at);
        m16165b(bundle2, j);
    }

    /* renamed from: b */
    public final void m16166b(Bundle bundle) {
        C2793aa.m19050a(bundle);
        C2793aa.m19048a(bundle.getString(C1442b.f9734at));
        mo15668g();
        m16165b(new Bundle(bundle), mo15663l().mo18446a());
    }

    /* renamed from: b */
    private final void m16165b(Bundle bundle, long j) {
        C2793aa.m19050a(bundle);
        C3645fy.m16214a(bundle, C1442b.f9734at, String.class, null);
        C3645fy.m16214a(bundle, "origin", String.class, null);
        C3645fy.m16214a(bundle, "name", String.class, null);
        C3645fy.m16214a(bundle, "value", Object.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20626d, String.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20627e, Long.class, 0L);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20628f, String.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20629g, Bundle.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20630h, String.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20631i, Bundle.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20632j, Long.class, 0L);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20633k, String.class, null);
        C3645fy.m16214a(bundle, C3476a.C3477a.f20634l, Bundle.class, null);
        C2793aa.m19048a(bundle.getString("name"));
        C2793aa.m19048a(bundle.getString("origin"));
        C2793aa.m19050a(bundle.get("value"));
        bundle.putLong(C3476a.C3477a.f20635m, j);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
        if (mo15688F_().m15876c(string) != 0) {
            mo15690D_().m16450J_().m16428a("Invalid conditional user property name", mo15687G_().m16452c(string));
        } else if (mo15688F_().m15881b(string, obj) != 0) {
            mo15690D_().m16450J_().m16427a("Invalid conditional user property value", mo15687G_().m16452c(string), obj);
        } else {
            Object c = mo15688F_().m15875c(string, obj);
            if (c == null) {
                mo15690D_().m16450J_().m16427a("Unable to normalize conditional user property value", mo15687G_().m16452c(string), obj);
                return;
            }
            C3645fy.m16215a(bundle, c);
            long j2 = bundle.getLong(C3476a.C3477a.f20627e);
            if (TextUtils.isEmpty(bundle.getString(C3476a.C3477a.f20626d)) || (j2 <= 15552000000L && j2 >= 1)) {
                long j3 = bundle.getLong(C3476a.C3477a.f20632j);
                if (j3 > 15552000000L || j3 < 1) {
                    mo15690D_().m16450J_().m16427a("Invalid conditional user property time to live", mo15687G_().m16452c(string), Long.valueOf(j3));
                } else {
                    mo15689E_().m16361a(new RunnableC3663gp(this, bundle));
                }
            } else {
                mo15690D_().m16450J_().m16427a("Invalid conditional user property timeout", mo15687G_().m16452c(string), Long.valueOf(j2));
            }
        }
    }

    /* renamed from: c */
    public final void m16154c(String str, String str2, Bundle bundle) {
        mo15667h();
        m16159b((String) null, str, str2, bundle);
    }

    /* renamed from: a */
    public final void m16171a(String str, String str2, String str3, Bundle bundle) {
        C2793aa.m19048a(str);
        mo15668g();
        m16159b(str, str2, str3, bundle);
    }

    /* renamed from: b */
    private final void m16159b(String str, String str2, String str3, Bundle bundle) {
        long a = mo15663l().mo18446a();
        C2793aa.m19048a(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString(C1442b.f9734at, str);
        }
        bundle2.putString("name", str2);
        bundle2.putLong(C3476a.C3477a.f20635m, a);
        if (str3 != null) {
            bundle2.putString(C3476a.C3477a.f20633k, str3);
            bundle2.putBundle(C3476a.C3477a.f20634l, bundle);
        }
        mo15689E_().m16361a(new RunnableC3666gs(this, bundle2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: c */
    public final void m16155c(Bundle bundle) {
        mo15665j();
        m16486w();
        C2793aa.m19050a(bundle);
        C2793aa.m19048a(bundle.getString("name"));
        C2793aa.m19048a(bundle.getString("origin"));
        C2793aa.m19050a(bundle.get("value"));
        if (!this.f21034x.m16348B()) {
            mo15690D_().m16432w().m16429a("Conditional property not sent since collection is disabled");
            return;
        }
        zzkj zzkjVar = new zzkj(bundle.getString("name"), bundle.getLong(C3476a.C3477a.f20637o), bundle.get("value"), bundle.getString("origin"));
        try {
            zzan a = mo15688F_().m15892a(bundle.getString(C1442b.f9734at), bundle.getString(C3476a.C3477a.f20630h), bundle.getBundle(C3476a.C3477a.f20631i), bundle.getString("origin"), 0L, true, false);
            mo15672d().m16092a(new zzv(bundle.getString(C1442b.f9734at), bundle.getString("origin"), zzkjVar, bundle.getLong(C3476a.C3477a.f20635m), false, bundle.getString(C3476a.C3477a.f20626d), mo15688F_().m15892a(bundle.getString(C1442b.f9734at), bundle.getString(C3476a.C3477a.f20628f), bundle.getBundle(C3476a.C3477a.f20629g), bundle.getString("origin"), 0L, true, false), bundle.getLong(C3476a.C3477a.f20627e), a, bundle.getLong(C3476a.C3477a.f20632j), mo15688F_().m15892a(bundle.getString(C1442b.f9734at), bundle.getString(C3476a.C3477a.f20633k), bundle.getBundle(C3476a.C3477a.f20634l), bundle.getString("origin"), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* renamed from: d */
    public final void m16151d(Bundle bundle) {
        mo15665j();
        m16486w();
        C2793aa.m19050a(bundle);
        C2793aa.m19048a(bundle.getString("name"));
        if (!this.f21034x.m16348B()) {
            mo15690D_().m16432w().m16429a("Conditional property not cleared since collection is disabled");
            return;
        }
        try {
            mo15672d().m16092a(new zzv(bundle.getString(C1442b.f9734at), bundle.getString("origin"), new zzkj(bundle.getString("name"), 0L, null, null), bundle.getLong(C3476a.C3477a.f20635m), bundle.getBoolean(C3476a.C3477a.f20636n), bundle.getString(C3476a.C3477a.f20626d), null, bundle.getLong(C3476a.C3477a.f20627e), null, bundle.getLong(C3476a.C3477a.f20632j), mo15688F_().m15892a(bundle.getString(C1442b.f9734at), bundle.getString(C3476a.C3477a.f20633k), bundle.getBundle(C3476a.C3477a.f20634l), bundle.getString("origin"), bundle.getLong(C3476a.C3477a.f20635m), true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m16182a(String str, String str2) {
        mo15667h();
        return m16160b((String) null, str, str2);
    }

    /* renamed from: a */
    public final ArrayList<Bundle> m16172a(String str, String str2, String str3) {
        C2793aa.m19048a(str);
        mo15668g();
        return m16160b(str, str2, str3);
    }

    @VisibleForTesting
    /* renamed from: b */
    private final ArrayList<Bundle> m16160b(String str, String str2, String str3) {
        if (mo15689E_().m16354c()) {
            mo15690D_().m16450J_().m16429a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        } else if (C3762kf.m15837a()) {
            mo15690D_().m16450J_().m16429a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f21034x.mo15689E_().m16361a(new RunnableC3665gr(this, atomicReference, str, str2, str3));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f13167a);
                } catch (InterruptedException e) {
                    mo15690D_().m16436e().m16427a("Interrupted waiting for get conditional user properties", str, e);
                }
            }
            List list = (List) atomicReference.get();
            if (list != null) {
                return C3748js.m15879b(list);
            }
            mo15690D_().m16436e().m16428a("Timed out waiting for get conditional user properties", str);
            return new ArrayList<>();
        }
    }

    /* renamed from: a */
    public final Map<String, Object> m16169a(String str, String str2, boolean z) {
        mo15667h();
        return m16158b((String) null, str, str2, z);
    }

    /* renamed from: a */
    public final Map<String, Object> m16170a(String str, String str2, String str3, boolean z) {
        C2793aa.m19048a(str);
        mo15668g();
        return m16158b(str, str2, str3, z);
    }

    @VisibleForTesting
    /* renamed from: b */
    private final Map<String, Object> m16158b(String str, String str2, String str3, boolean z) {
        if (mo15689E_().m16354c()) {
            mo15690D_().m16450J_().m16429a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        } else if (C3762kf.m15837a()) {
            mo15690D_().m16450J_().m16429a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            synchronized (atomicReference) {
                this.f21034x.mo15689E_().m16361a(new RunnableC3667gt(this, atomicReference, str, str2, str3, z));
                try {
                    atomicReference.wait(DefaultRenderersFactory.f13167a);
                } catch (InterruptedException e) {
                    mo15690D_().m16436e().m16428a("Interrupted waiting for get user properties", e);
                }
            }
            List<zzkj> list = (List) atomicReference.get();
            if (list == null) {
                mo15690D_().m16436e().m16429a("Timed out waiting for handle get user properties");
                return Collections.emptyMap();
            }
            ArrayMap aVar = new ArrayMap(list.size());
            for (zzkj zzkjVar : list) {
                aVar.put(zzkjVar.f21512a, zzkjVar.m15654a());
            }
            return aVar;
        }
    }

    @Nullable
    /* renamed from: J */
    public final String m16195J() {
        C3688hn C = this.f21034x.m16312v().m16130C();
        if (C != null) {
            return C.f21146a;
        }
        return null;
    }

    @Nullable
    /* renamed from: K */
    public final String m16194K() {
        C3688hn C = this.f21034x.m16312v().m16130C();
        if (C != null) {
            return C.f21147b;
        }
        return null;
    }

    @Nullable
    /* renamed from: L */
    public final String m16193L() {
        if (this.f21034x.m16316o() != null) {
            return this.f21034x.m16316o();
        }
        try {
            return C2699h.m19419a();
        } catch (IllegalStateException e) {
            this.f21034x.mo15690D_().m16450J_().m16428a("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C3780z mo15685a() {
        return super.mo15685a();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C3656gi mo15678b() {
        return super.mo15678b();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3586dt mo15674c() {
        return super.mo15674c();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3692hr mo15672d() {
        return super.mo15672d();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C3687hm mo15670e() {
        return super.mo15670e();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3585ds mo15669f() {
        return super.mo15669f();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C3721it mo15662u() {
        return super.mo15662u();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
