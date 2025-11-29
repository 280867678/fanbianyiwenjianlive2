package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.internal.measurement.zzbr;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jx */
/* loaded from: classes.dex */
public final class C4116jx extends AbstractC4099jh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4116jx(C4103jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4099jh
    /* renamed from: a */
    protected final boolean mo18446a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final List<zzbr.C3811a> m18445a(String str, List<zzbr.C3815c> list, List<zzbr.C3829j> list2, Long l) {
        C3156aa.m21633a(str);
        C3156aa.m21635a(list);
        C3156aa.m21635a(list2);
        return new C4122kc(this, str).m18432a(list, list2, l);
    }
}
