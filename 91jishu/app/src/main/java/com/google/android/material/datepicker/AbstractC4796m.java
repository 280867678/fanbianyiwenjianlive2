package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
abstract class AbstractC4796m<S> extends Fragment {

    /* renamed from: a */
    protected final LinkedHashSet<AbstractC4795l<S>> f18609a = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public boolean mo9686I(AbstractC4795l<S> abstractC4795l) {
        return this.f18609a.add(abstractC4795l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public void m9685J() {
        this.f18609a.clear();
    }
}
