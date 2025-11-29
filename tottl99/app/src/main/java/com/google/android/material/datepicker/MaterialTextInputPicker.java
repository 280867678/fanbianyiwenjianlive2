package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends AbstractC4773m<S> {

    /* renamed from: b */
    private int f18539b;

    /* renamed from: c */
    private AbstractC4760d<S> f18540c;

    /* renamed from: d */
    private C4754a f18541d;

    /* renamed from: com.google.android.material.datepicker.MaterialTextInputPicker$a */
    /* loaded from: classes.dex */
    class C4753a extends AbstractC4772l<S> {
        C4753a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC4772l
        /* renamed from: a */
        public void mo17072a(S s) {
            Iterator<AbstractC4772l<S>> it = MaterialTextInputPicker.this.f18596a.iterator();
            while (it.hasNext()) {
                it.next().mo17072a(s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public static <T> MaterialTextInputPicker<T> m21198K(AbstractC4760d<T> abstractC4760d, int i, C4754a c4754a) {
        MaterialTextInputPicker<T> materialTextInputPicker = new MaterialTextInputPicker<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", abstractC4760d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4754a);
        materialTextInputPicker.setArguments(bundle);
        return materialTextInputPicker;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f18539b = bundle.getInt("THEME_RES_ID_KEY");
        this.f18540c = (AbstractC4760d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f18541d = (C4754a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f18540c.mo17098k(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f18539b)), viewGroup, bundle, this.f18541d, new C4753a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f18539b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f18540c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f18541d);
    }
}
