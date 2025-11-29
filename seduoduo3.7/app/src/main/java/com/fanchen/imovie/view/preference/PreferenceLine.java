package com.fanchen.imovie.view.preference;

import android.content.Context;
import android.preference.Preference;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.util.DisplayUtil;

/* loaded from: classes.dex */
public class PreferenceLine extends Preference {
    public PreferenceLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.preference.Preference
    public View onCreateView(ViewGroup viewGroup) {
        super.onCreateView(viewGroup);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        View view = new View(viewGroup.getContext());
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        view.setBackgroundColor(typedValue.data);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, DisplayUtil.m31516a(getContext(), 0.5f));
        int a = DisplayUtil.m31516a(getContext(), 5.0f);
        int a2 = DisplayUtil.m31516a(getContext(), 10.0f);
        layoutParams.topMargin = a;
        layoutParams.leftMargin = a2;
        layoutParams.rightMargin = a2;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        return linearLayout;
    }

    public PreferenceLine(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
