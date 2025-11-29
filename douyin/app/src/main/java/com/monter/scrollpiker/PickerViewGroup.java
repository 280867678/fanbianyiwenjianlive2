package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class PickerViewGroup extends LinearLayout {
    protected int o0;
    protected int p0;
    protected int q0;
    protected int r0;
    protected int s0;
    protected int t0;
    protected boolean u0;
    protected boolean v0;

    public PickerViewGroup(Context context) {
        this(context, null);
    }

    protected void a(PickerView pickerView) {
        pickerView.setPreferredMaxOffsetItemCount(this.o0);
        pickerView.setItemHeight(this.p0);
        pickerView.setTextSize(this.q0);
        pickerView.setUnSelectedTextSize(this.r0);
        pickerView.setTextColor(this.s0);
        pickerView.setUnSelectedTextColor(this.t0);
        pickerView.setAutoFitSize(this.u0);
        pickerView.setCurved(this.v0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(PickerView pickerView, boolean z) {
        if (pickerView != null) {
            a(pickerView);
            a(pickerView, z);
        }
    }

    public void setCurved(boolean z) {
        this.v0 = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((PickerView) getChildAt(i)).setCurved(z);
        }
    }

    @Override // android.widget.LinearLayout
    public final void setOrientation(int i) {
        if (i == 0) {
            super.setOrientation(i);
            return;
        }
        throw new RuntimeException("DatePickerView's orientation must be HORIZONTAL");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void settlePickerView(PickerView pickerView) {
        b(pickerView, false);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 3;
        this.s0 = ViewCompat.t;
        this.t0 = -16776961;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PickerViewGroup);
        this.o0 = obtainStyledAttributes.getInt(R.styleable.PickerViewGroup_preferredMaxOffsetItemCount, 3);
        this.p0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerViewGroup_itemHeight, g.b(getContext(), 24));
        int c2 = g.c(getContext(), 14);
        int c3 = g.c(getContext(), 12);
        this.q0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerViewGroup_textSize, c2);
        this.r0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerViewGroup_textSizeUnselected, c3);
        this.s0 = obtainStyledAttributes.getColor(R.styleable.PickerViewGroup_textColor, ViewCompat.t);
        this.t0 = obtainStyledAttributes.getColor(R.styleable.PickerViewGroup_textColorUnselected, -16776961);
        this.u0 = obtainStyledAttributes.getBoolean(R.styleable.PickerViewGroup_autoFitSize, true);
        this.v0 = obtainStyledAttributes.getBoolean(R.styleable.PickerViewGroup_curved, false);
        obtainStyledAttributes.recycle();
    }

    protected void a(PickerView pickerView, boolean z) {
        addView(pickerView, new LinearLayout.LayoutParams(0, -2, z ? 1.0f : 2.0f));
    }
}
