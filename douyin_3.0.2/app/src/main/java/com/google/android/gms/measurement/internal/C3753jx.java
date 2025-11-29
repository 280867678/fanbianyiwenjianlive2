package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.internal.measurement.zzbr;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jx */
/* loaded from: classes.dex */
public final class C3753jx extends AbstractC3736jh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3753jx(C3740jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final List<zzbr.C3448a> m15860a(String str, List<zzbr.C3452c> list, List<zzbr.C3466j> list2, Long l) {
        C2793aa.m19048a(str);
        C2793aa.m19050a(list);
        C2793aa.m19050a(list2);
        return new C3759kc(this, str).m15847a(list, list2, l);
    }
}
