package com.wasai.apk.fragment;

import android.view.View;
import android.widget.RadioButton;
import butterknife.Unbinder;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.fragment.HomeLabelFragment;
import com.wasai.apk.view.NestedRadioGroup;

/* loaded from: classes2.dex */
public class HomeLabelFragment_ViewBinding<T extends HomeLabelFragment> implements Unbinder {

    /* renamed from: b */
    protected T f22498b;

    public HomeLabelFragment_ViewBinding(T t, View view) {
        this.f22498b = t;
        t.defaultRb = (RadioButton) Utils.m21577a(view, R.id.home_type1, "field 'defaultRb'", RadioButton.class);
        t.homePageRg = (NestedRadioGroup) Utils.m21577a(view, R.id.home_page_rg, "field 'homePageRg'", NestedRadioGroup.class);
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f22498b;
        if (t != null) {
            t.defaultRb = null;
            t.homePageRg = null;
            this.f22498b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
