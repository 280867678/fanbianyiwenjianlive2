package com.google.firebase.iid;

import android.os.Bundle;

/* renamed from: com.google.firebase.iid.p */
/* loaded from: classes.dex */
final class C4132p extends AbstractC4130n<Bundle> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4132p(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4130n
    /* renamed from: a */
    public final boolean mo13935a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4130n
    /* renamed from: a */
    public final void mo13934a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        m13936a((C4132p) bundle2);
    }
}
