package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends AbstractC4796m<S> {

    /* renamed from: b */
    private int f18552b;

    /* renamed from: c */
    private AbstractC4783d<S> f18553c;

    /* renamed from: d */
    private C4777a f18554d;

    /* renamed from: com.google.android.material.datepicker.MaterialTextInputPicker$a */
    /* loaded from: classes.dex */
    class C4776a extends AbstractC4795l<S> {
        C4776a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC4795l
        /* renamed from: a */
        public void mo9687a(S s) {
            Iterator<AbstractC4795l<S>> it = MaterialTextInputPicker.this.f18609a.iterator();
            while (it.hasNext()) {
                it.next().mo9687a(s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public static <T> MaterialTextInputPicker<T> m9760K(AbstractC4783d<T> abstractC4783d, int i, C4777a c4777a) {
        MaterialTextInputPicker<T> materialTextInputPicker = new MaterialTextInputPicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", abstractC4783d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4777a);
        materialTextInputPicker.setArguments(bundle);
        return materialTextInputPicker;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18552b = bundle.getInt("THEME_RES_ID_KEY");
        this.f18553c = (AbstractC4783d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18554d = (C4777a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f18553c.m9737k(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f18552b)), viewGroup, bundle, this.f18554d, new C4776a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18552b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18553c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18554d);
    }
}
