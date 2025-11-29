package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.internal.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n1 implements e.AbstractC0218e {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ g.a f5855a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n1(g.a aVar) {
        this.f5855a = aVar;
    }

    @Override // com.google.android.gms.common.internal.e.AbstractC0218e
    public final void a() {
        g.this.A0.post(new o1(this));
    }
}
