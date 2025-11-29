package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
abstract class AbstractC4773m<S> extends Fragment {

    /* renamed from: a */
    protected final LinkedHashSet<AbstractC4772l<S>> f18596a = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public boolean mo17044I(AbstractC4772l<S> abstractC4772l) {
        return this.f18596a.add(abstractC4772l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public void mo17155J() {
        this.f18596a.clear();
    }
}
