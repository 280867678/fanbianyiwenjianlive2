package com.google.firebase.iid;

import android.os.Bundle;

/* renamed from: com.google.firebase.iid.o */
/* loaded from: classes.dex */
final class C4131o extends AbstractC4130n<Void> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4131o(int i, int i2, Bundle bundle) {
        super(i, 2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4130n
    /* renamed from: a */
    public final boolean mo13935a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4130n
    /* renamed from: a */
    public final void mo13934a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            m13936a((C4131o) null);
        } else {
            m13937a(new zzam(4, "Invalid response to one way request"));
        }
    }
}
