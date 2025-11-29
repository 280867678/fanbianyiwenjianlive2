package com.google.firebase.iid;

import android.os.Bundle;

/* renamed from: com.google.firebase.iid.o */
/* loaded from: classes2.dex */
final class C4494o extends AbstractC4493n<Void> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4494o(int i, int i2, Bundle bundle) {
        super(i, 2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4493n
    /* renamed from: a */
    public final boolean mo16520a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4493n
    /* renamed from: a */
    public final void mo16519a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            m16521a((C4494o) null);
        } else {
            m16522a(new zzam(4, "Invalid response to one way request"));
        }
    }
}
