package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class x0 implements l.a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ w0 f5904a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(w0 w0Var) {
        this.f5904a = w0Var;
    }

    @Override // com.google.android.gms.common.internal.l.a
    public final boolean isConnected() {
        return this.f5904a.g();
    }

    @Override // com.google.android.gms.common.internal.l.a
    public final Bundle m() {
        return null;
    }
}
