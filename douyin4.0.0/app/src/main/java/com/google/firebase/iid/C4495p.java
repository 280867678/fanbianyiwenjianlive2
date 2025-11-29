package com.google.firebase.iid;

import android.os.Bundle;

/* renamed from: com.google.firebase.iid.p */
/* loaded from: classes2.dex */
final class C4495p extends AbstractC4493n<Bundle> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4495p(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4493n
    /* renamed from: a */
    public final boolean mo16520a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.iid.AbstractC4493n
    /* renamed from: a */
    public final void mo16519a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        m16521a((C4495p) bundle2);
    }
}
