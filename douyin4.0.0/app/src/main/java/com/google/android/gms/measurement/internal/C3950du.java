package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.du */
/* loaded from: classes.dex */
public final class C3950du extends AbstractC4006fw {

    /* renamed from: a */
    private static final AtomicReference<String[]> f22805a = new AtomicReference<>();

    /* renamed from: b */
    private static final AtomicReference<String[]> f22806b = new AtomicReference<>();

    /* renamed from: c */
    private static final AtomicReference<String[]> f22807c = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3950du(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        return false;
    }

    /* renamed from: c */
    private final boolean m19038c() {
        mo18247z_();
        return this.f23060x.m18902n() && this.f23060x.mo18276C_().m19034a(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m19041a(String str) {
        if (str == null) {
            return null;
        }
        return !m19038c() ? str : m19040a(str, C4012gb.f23068d, C4012gb.f23067c, f22805a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: b */
    public final String m19039b(String str) {
        if (str == null) {
            return null;
        }
        return !m19038c() ? str : m19040a(str, C4011ga.f23066e, C4011ga.f23065d, f22806b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: c */
    public final String m19037c(String str) {
        if (str == null) {
            return null;
        }
        if (!m19038c()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m19040a(str, C4014gd.f23070c, C4014gd.f23069b, f22807c);
        }
        return "experiment_id(" + str + ")";
    }

    @Nullable
    /* renamed from: a */
    private static String m19040a(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        C3156aa.m21635a(strArr);
        C3156aa.m21635a(strArr2);
        C3156aa.m21635a(atomicReference);
        C3156aa.m21627b(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (C4111js.m18456d(str, strArr[i])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i] == null) {
                        strArr3[i] = strArr2[i] + "(" + strArr[i] + ")";
                    }
                    str2 = strArr3[i];
                }
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m19042a(zzan zzanVar) {
        if (zzanVar == null) {
            return null;
        }
        if (!m19038c()) {
            return zzanVar.toString();
        }
        return "origin=" + zzanVar.f23536c + ",name=" + m19041a(zzanVar.f23534a) + ",params=" + m19043a(zzanVar.f23535b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m19044a(C4129l lVar) {
        if (lVar == null) {
            return null;
        }
        if (!m19038c()) {
            return lVar.toString();
        }
        return "Event{appId='" + lVar.f23411a + "', name='" + m19041a(lVar.f23412b) + "', params=" + m19043a(lVar.f23415e) + C1705g.f11538d;
    }

    @Nullable
    /* renamed from: a */
    private final String m19043a(zzam zzamVar) {
        if (zzamVar == null) {
            return null;
        }
        if (!m19038c()) {
            return zzamVar.toString();
        }
        return m19045a(zzamVar.m18243b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m19045a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!m19038c()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        for (String str : bundle.keySet()) {
            if (sb.length() != 0) {
                sb.append(", ");
            } else {
                sb.append("Bundle[{");
            }
            sb.append(m19039b(str));
            sb.append("=");
            sb.append(bundle.get(str));
        }
        sb.append("}]");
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
