package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dw */
/* loaded from: classes.dex */
public final class C3952dw extends AbstractC4006fw {
    @GuardedBy("this")

    /* renamed from: c */
    private String f22811c;

    /* renamed from: a */
    private char f22809a = 0;

    /* renamed from: b */
    private long f22810b = -1;

    /* renamed from: d */
    private final C3954dy f22812d = new C3954dy(this, 6, false, false);

    /* renamed from: e */
    private final C3954dy f22813e = new C3954dy(this, 6, true, false);

    /* renamed from: f */
    private final C3954dy f22814f = new C3954dy(this, 6, false, true);

    /* renamed from: g */
    private final C3954dy f22815g = new C3954dy(this, 5, false, false);

    /* renamed from: h */
    private final C3954dy f22816h = new C3954dy(this, 5, true, false);

    /* renamed from: i */
    private final C3954dy f22817i = new C3954dy(this, 5, false, true);

    /* renamed from: j */
    private final C3954dy f22818j = new C3954dy(this, 4, false, false);

    /* renamed from: k */
    private final C3954dy f22819k = new C3954dy(this, 3, false, false);

    /* renamed from: l */
    private final C3954dy f22820l = new C3954dy(this, 2, false, false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3952dw(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        return false;
    }

    /* renamed from: I_ */
    public final C3954dy m19035I_() {
        return this.f22812d;
    }

    /* renamed from: c */
    public final C3954dy m19023c() {
        return this.f22813e;
    }

    /* renamed from: d */
    public final C3954dy m19022d() {
        return this.f22814f;
    }

    /* renamed from: e */
    public final C3954dy m19021e() {
        return this.f22815g;
    }

    /* renamed from: f */
    public final C3954dy m19020f() {
        return this.f22816h;
    }

    /* renamed from: u */
    public final C3954dy m19019u() {
        return this.f22817i;
    }

    /* renamed from: v */
    public final C3954dy m19018v() {
        return this.f22818j;
    }

    /* renamed from: w */
    public final C3954dy m19017w() {
        return this.f22819k;
    }

    /* renamed from: x */
    public final C3954dy m19016x() {
        return this.f22820l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m19028a(String str) {
        if (str == null) {
            return null;
        }
        return new C3958eb(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m19032a(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && m19034a(i)) {
            m19033a(i, m19026a(false, str, obj, obj2, obj3));
        }
        if (!z2 && i >= 5) {
            C3156aa.m21635a(str);
            C3981ey g = this.f23060x.m18907g();
            if (g == null) {
                m19033a(6, "Scheduler not set. Not logging error/warn");
            } else if (!g.m18801z()) {
                m19033a(6, "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i < 0) {
                    i = 0;
                }
                g.m18946a(new RunnableC3955dz(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    /* renamed from: a */
    public final boolean m19034a(int i) {
        return Log.isLoggable(m19036D(), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    /* renamed from: a */
    public final void m19033a(int i, String str) {
        Log.println(i, m19036D(), str);
    }

    @VisibleForTesting
    /* renamed from: D */
    private final String m19036D() {
        String str;
        synchronized (this) {
            if (this.f22811c == null) {
                if (this.f23060x.m18899s() != null) {
                    this.f22811c = this.f23060x.m18899s();
                } else {
                    this.f22811c = C4126kg.m18420a();
                }
            }
            str = this.f22811c;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m19026a(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (str == null) {
            str = "";
        }
        String a = m19027a(z, obj);
        String a2 = m19027a(z, obj2);
        String a3 = m19027a(z, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(a)) {
            sb.append(str2);
            sb.append(a);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(a2)) {
            sb.append(str2);
            sb.append(a2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(a3)) {
            sb.append(str2);
            sb.append(a3);
        }
        return sb.toString();
    }

    @VisibleForTesting
    /* renamed from: a */
    private static String m19027a(boolean z, Object obj) {
        String str;
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str2 = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String valueOf = String.valueOf(Math.abs(l.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 43 + String.valueOf(str2).length());
            sb.append(str2);
            sb.append(round);
            sb.append("...");
            sb.append(str2);
            sb.append(round2);
            return sb.toString();
        } else if (obj instanceof Boolean) {
            return String.valueOf(obj);
        } else {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
                String b = m19024b(C3985fb.class.getCanonicalName());
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m19024b(className).equals(b)) {
                        sb2.append(": ");
                        sb2.append(stackTraceElement);
                        break;
                    }
                    i++;
                }
                return sb2.toString();
            } else if (!(obj instanceof C3958eb)) {
                return z ? "-" : String.valueOf(obj);
            } else {
                str = ((C3958eb) obj).f22833a;
                return str;
            }
        }
    }

    /* renamed from: b */
    private static String m19024b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    /* renamed from: y */
    public final String m19015y() {
        Pair<String, Long> a = mo18277B_().f22855b.m18977a();
        if (a == null || a == C3967ek.f22852a) {
            return null;
        }
        String valueOf = String.valueOf(a.second);
        String str = (String) a.first;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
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
