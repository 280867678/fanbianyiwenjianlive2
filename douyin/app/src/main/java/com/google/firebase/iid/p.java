package com.google.firebase.iid;

import android.os.Bundle;

/* loaded from: classes.dex */
final class p extends o<Void> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public p(int i, int i2, Bundle bundle) {
        super(i, 2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.o
    public final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            a((p) null);
        } else {
            a(new zzam(4, "Invalid response to one way request"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.o
    public final boolean a() {
        return true;
    }
}
