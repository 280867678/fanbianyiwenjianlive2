package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.e;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d0 implements e<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ l f5796a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ b0 f5797b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(b0 b0Var, l lVar) {
        this.f5797b = b0Var;
        this.f5796a = lVar;
    }

    @Override // com.google.android.gms.tasks.e
    public final void a(@NonNull k<TResult> kVar) {
        Map map;
        map = this.f5797b.f5782b;
        map.remove(this.f5796a);
    }
}
