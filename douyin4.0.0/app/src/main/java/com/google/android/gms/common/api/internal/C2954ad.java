package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.AbstractC4183e;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.ad */
/* loaded from: classes.dex */
public final class C2954ad implements AbstractC4183e<TResult> {

    /* renamed from: a */
    private final /* synthetic */ C4190l f20949a;

    /* renamed from: b */
    private final /* synthetic */ C2952ab f20950b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2954ad(C2952ab abVar, C4190l lVar) {
        this.f20950b = abVar;
        this.f20949a = lVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4183e
    /* renamed from: a */
    public final void mo18178a(@NonNull AbstractC4189k<TResult> kVar) {
        Map map;
        map = this.f20950b.f20946b;
        map.remove(this.f20949a);
    }
}
