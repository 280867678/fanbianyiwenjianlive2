package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.du */
/* loaded from: classes.dex */
public final class C3587du extends AbstractC3643fw {

    /* renamed from: a */
    private static final AtomicReference<String[]> f20779a = new AtomicReference<>();

    /* renamed from: b */
    private static final AtomicReference<String[]> f20780b = new AtomicReference<>();

    /* renamed from: c */
    private static final AtomicReference<String[]> f20781c = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3587du(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        return false;
    }

    /* renamed from: c */
    private final boolean m16453c() {
        mo15693A_();
        return this.f21034x.m16317n() && this.f21034x.mo15690D_().m16449a(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m16456a(String str) {
        if (str == null) {
            return null;
        }
        return !m16453c() ? str : m16455a(str, C3649gb.f21042d, C3649gb.f21041c, f20779a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: b */
    public final String m16454b(String str) {
        if (str == null) {
            return null;
        }
        return !m16453c() ? str : m16455a(str, C3648ga.f21040e, C3648ga.f21039d, f20780b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: c */
    public final String m16452c(String str) {
        if (str == null) {
            return null;
        }
        if (!m16453c()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m16455a(str, C3651gd.f21044c, C3651gd.f21043b, f20781c);
        }
        return "experiment_id(" + str + ")";
    }

    @Nullable
    /* renamed from: a */
    private static String m16455a(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        String str2;
        C2793aa.m19050a(strArr);
        C2793aa.m19050a(strArr2);
        C2793aa.m19050a(atomicReference);
        C2793aa.m19042b(strArr.length == strArr2.length);
        for (int i = 0; i < strArr.length; i++) {
            if (C3748js.m15871d(str, strArr[i])) {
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
    public final String m16457a(zzan zzanVar) {
        if (zzanVar == null) {
            return null;
        }
        if (!m16453c()) {
            return zzanVar.toString();
        }
        return "origin=" + zzanVar.f21510c + ",name=" + m16456a(zzanVar.f21508a) + ",params=" + m16458a(zzanVar.f21509b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m16459a(C3766l lVar) {
        if (lVar == null) {
            return null;
        }
        if (!m16453c()) {
            return lVar.toString();
        }
        return "Event{appId='" + lVar.f21385a + "', name='" + m16456a(lVar.f21386b) + "', params=" + m16458a(lVar.f21389e) + C1493g.f10008d;
    }

    @Nullable
    /* renamed from: a */
    private final String m16458a(zzam zzamVar) {
        if (zzamVar == null) {
            return null;
        }
        if (!m16453c()) {
            return zzamVar.toString();
        }
        return m16460a(zzamVar.m15658b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public final String m16460a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!m16453c()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        for (String str : bundle.keySet()) {
            if (sb.length() != 0) {
                sb.append(", ");
            } else {
                sb.append("Bundle[{");
            }
            sb.append(m16454b(str));
            sb.append("=");
            sb.append(bundle.get(str));
        }
        sb.append("}]");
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
