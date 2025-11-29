package com.fanchen.imovie.view.preference;

import android.content.Context;
import android.preference.PreferenceCategory;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.aiyouni.sdd67.R;

/* loaded from: classes.dex */
public class NestedPreferenceCategory extends PreferenceCategory {
    public NestedPreferenceCategory(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        if (view instanceof TextView) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
            ((TextView) view).setTextColor(typedValue.data);
        }
    }

    public NestedPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
