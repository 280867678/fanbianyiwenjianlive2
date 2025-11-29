package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends AbstractC4869m<S> {

    /* renamed from: b */
    private int f18725b;

    /* renamed from: c */
    private AbstractC4856d<S> f18726c;

    /* renamed from: d */
    private C4850a f18727d;

    /* renamed from: com.google.android.material.datepicker.MaterialTextInputPicker$a */
    /* loaded from: classes.dex */
    class C4849a extends AbstractC4868l<S> {
        C4849a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC4868l
        /* renamed from: a */
        public void mo10597a(S s) {
            Iterator<AbstractC4868l<S>> it = MaterialTextInputPicker.this.f18782a.iterator();
            while (it.hasNext()) {
                it.next().mo10597a(s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public static <T> MaterialTextInputPicker<T> m10670O(AbstractC4856d<T> abstractC4856d, int i, C4850a c4850a) {
        MaterialTextInputPicker<T> materialTextInputPicker = new MaterialTextInputPicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", abstractC4856d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4850a);
        materialTextInputPicker.setArguments(bundle);
        return materialTextInputPicker;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18725b = bundle.getInt("THEME_RES_ID_KEY");
        this.f18726c = (AbstractC4856d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18727d = (C4850a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f18726c.m10647k(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f18725b)), viewGroup, bundle, this.f18727d, new C4849a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18725b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18726c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18727d);
    }
}
