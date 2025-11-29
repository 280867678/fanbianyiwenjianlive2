package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.k;

/* loaded from: classes.dex */
final class n0 extends i {
    private final /* synthetic */ Intent o0;
    private final /* synthetic */ k p0;
    private final /* synthetic */ int q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n0(Intent intent, k kVar, int i) {
        this.o0 = intent;
        this.p0 = kVar;
        this.q0 = i;
    }

    @Override // com.google.android.gms.common.internal.i
    public final void a() {
        Intent intent = this.o0;
        if (intent != null) {
            this.p0.startActivityForResult(intent, this.q0);
        }
    }
}
