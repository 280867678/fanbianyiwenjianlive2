package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
abstract class AbstractC4869m<S> extends Fragment {

    /* renamed from: a */
    protected final LinkedHashSet<AbstractC4868l<S>> f18782a = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public boolean mo10596L(AbstractC4868l<S> abstractC4868l) {
        return this.f18782a.add(abstractC4868l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public void m10595M() {
        this.f18782a.clear();
    }
}
