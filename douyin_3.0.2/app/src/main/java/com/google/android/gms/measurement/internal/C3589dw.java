package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dw */
/* loaded from: classes.dex */
public final class C3589dw extends AbstractC3643fw {
    @GuardedBy("this")

    /* renamed from: c */
    private String f20785c;

    /* renamed from: a */
    private char f20783a = 0;

    /* renamed from: b */
    private long f20784b = -1;

    /* renamed from: d */
    private final C3591dy f20786d = new C3591dy(this, 6, false, false);

    /* renamed from: e */
    private final C3591dy f20787e = new C3591dy(this, 6, true, false);

    /* renamed from: f */
    private final C3591dy f20788f = new C3591dy(this, 6, false, true);

    /* renamed from: g */
    private final C3591dy f20789g = new C3591dy(this, 5, false, false);

    /* renamed from: h */
    private final C3591dy f20790h = new C3591dy(this, 5, true, false);

    /* renamed from: i */
    private final C3591dy f20791i = new C3591dy(this, 5, false, true);

    /* renamed from: j */
    private final C3591dy f20792j = new C3591dy(this, 4, false, false);

    /* renamed from: k */
    private final C3591dy f20793k = new C3591dy(this, 3, false, false);

    /* renamed from: l */
    private final C3591dy f20794l = new C3591dy(this, 2, false, false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3589dw(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        return false;
    }

    /* renamed from: J_ */
    public final C3591dy m16450J_() {
        return this.f20786d;
    }

    /* renamed from: c */
    public final C3591dy m16438c() {
        return this.f20787e;
    }

    /* renamed from: d */
    public final C3591dy m16437d() {
        return this.f20788f;
    }

    /* renamed from: e */
    public final C3591dy m16436e() {
        return this.f20789g;
    }

    /* renamed from: f */
    public final C3591dy m16435f() {
        return this.f20790h;
    }

    /* renamed from: u */
    public final C3591dy m16434u() {
        return this.f20791i;
    }

    /* renamed from: v */
    public final C3591dy m16433v() {
        return this.f20792j;
    }

    /* renamed from: w */
    public final C3591dy m16432w() {
        return this.f20793k;
    }

    /* renamed from: x */
    public final C3591dy m16431x() {
        return this.f20794l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m16443a(String str) {
        if (str == null) {
            return null;
        }
        return new C3595eb(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16447a(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && m16449a(i)) {
            m16448a(i, m16441a(false, str, obj, obj2, obj3));
        }
        if (!z2 && i >= 5) {
            C2793aa.m19050a(str);
            C3618ey g = this.f21034x.m16322g();
            if (g == null) {
                m16448a(6, "Scheduler not set. Not logging error/warn");
            } else if (!g.m16216z()) {
                m16448a(6, "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i < 0) {
                    i = 0;
                }
                g.m16361a(new RunnableC3592dz(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    /* renamed from: a */
    public final boolean m16449a(int i) {
        return Log.isLoggable(m16451D(), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    /* renamed from: a */
    public final void m16448a(int i, String str) {
        Log.println(i, m16451D(), str);
    }

    @VisibleForTesting
    /* renamed from: D */
    private final String m16451D() {
        String str;
        synchronized (this) {
            if (this.f20785c == null) {
                if (this.f21034x.m16314s() != null) {
                    this.f20785c = this.f21034x.m16314s();
                } else {
                    this.f20785c = C3763kg.m15835a();
                }
            }
            str = this.f20785c;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m16441a(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (str == null) {
            str = "";
        }
        String a = m16442a(z, obj);
        String a2 = m16442a(z, obj2);
        String a3 = m16442a(z, obj3);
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
    private static String m16442a(boolean z, Object obj) {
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
                String b = m16439b(C3622fb.class.getCanonicalName());
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m16439b(className).equals(b)) {
                        sb2.append(": ");
                        sb2.append(stackTraceElement);
                        break;
                    }
                    i++;
                }
                return sb2.toString();
            } else if (!(obj instanceof C3595eb)) {
                return z ? "-" : String.valueOf(obj);
            } else {
                str = ((C3595eb) obj).f20807a;
                return str;
            }
        }
    }

    /* renamed from: b */
    private static String m16439b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    /* renamed from: y */
    public final String m16430y() {
        Pair<String, Long> a = mo15691C_().f20829b.m16392a();
        if (a == null || a == C3604ek.f20826a) {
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

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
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
