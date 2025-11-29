package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.AbstractC3820e;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.ad */
/* loaded from: classes.dex */
public final class C2591ad implements AbstractC3820e<TResult> {

    /* renamed from: a */
    private final /* synthetic */ C3827l f18923a;

    /* renamed from: b */
    private final /* synthetic */ C2589ab f18924b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2591ad(C2589ab abVar, C3827l lVar) {
        this.f18924b = abVar;
        this.f18923a = lVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3820e
    /* renamed from: a */
    public final void mo15593a(@NonNull AbstractC3826k<TResult> kVar) {
        Map map;
        map = this.f18924b.f18920b;
        map.remove(this.f18923a);
    }
}
