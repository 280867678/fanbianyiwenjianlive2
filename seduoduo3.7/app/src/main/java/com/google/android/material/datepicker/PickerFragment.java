package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class PickerFragment<S> extends Fragment {

    /* renamed from: ba */
    public final LinkedHashSet<OnSelectionChangedListener<S>> f22766ba = new LinkedHashSet<>();

    /* renamed from: Ia */
    public void m20929Ia() {
        this.f22766ba.clear();
    }

    /* renamed from: a */
    public boolean mo20928a(OnSelectionChangedListener<S> onSelectionChangedListener) {
        return this.f22766ba.add(onSelectionChangedListener);
    }
}
