package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.k;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c0 implements k.a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ BasePendingResult f5792a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ b0 f5793b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c0(b0 b0Var, BasePendingResult basePendingResult) {
        this.f5793b = b0Var;
        this.f5792a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.k.a
    public final void a(Status status) {
        Map map;
        map = this.f5793b.f5781a;
        map.remove(this.f5792a);
    }
}
