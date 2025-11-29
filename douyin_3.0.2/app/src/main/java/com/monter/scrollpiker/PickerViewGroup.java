package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class PickerViewGroup extends LinearLayout {

    /* renamed from: l */
    protected int f26381l;

    /* renamed from: m */
    protected int f26382m;

    /* renamed from: n */
    protected int f26383n;

    /* renamed from: o */
    protected int f26384o;

    /* renamed from: p */
    protected int f26385p;

    /* renamed from: q */
    protected int f26386q;

    /* renamed from: r */
    protected boolean f26387r;

    /* renamed from: s */
    protected boolean f26388s;

    public PickerViewGroup(Context context) {
        this(context, null);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26381l = 3;
        this.f26385p = ViewCompat.f3799s;
        this.f26386q = -16776961;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4698R.styleable.PickerViewGroup);
        this.f26381l = obtainStyledAttributes.getInt(C4698R.styleable.PickerViewGroup_preferredMaxOffsetItemCount, 3);
        this.f26382m = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerViewGroup_itemHeight, C4705g.m9925b(getContext(), 24));
        int a = C4705g.m9927a(getContext(), 14);
        int a2 = C4705g.m9927a(getContext(), 12);
        this.f26383n = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerViewGroup_textSize, a);
        this.f26384o = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerViewGroup_textSizeUnselected, a2);
        this.f26385p = obtainStyledAttributes.getColor(C4698R.styleable.PickerViewGroup_textColor, ViewCompat.f3799s);
        this.f26386q = obtainStyledAttributes.getColor(C4698R.styleable.PickerViewGroup_textColorUnselected, -16776961);
        this.f26387r = obtainStyledAttributes.getBoolean(C4698R.styleable.PickerViewGroup_autoFitSize, true);
        this.f26388s = obtainStyledAttributes.getBoolean(C4698R.styleable.PickerViewGroup_curved, false);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.LinearLayout
    public final void setOrientation(int i) {
        if (i == 0) {
            super.setOrientation(i);
            return;
        }
        throw new RuntimeException("DatePickerView's orientation must be HORIZONTAL");
    }

    public void setCurved(boolean z) {
        this.f26388s = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((PickerView) getChildAt(i)).setCurved(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void settlePickerView(PickerView pickerView) {
        m9950a(pickerView, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m9950a(PickerView pickerView, boolean z) {
        if (pickerView != null) {
            m9951a(pickerView);
            m9949b(pickerView, z);
        }
    }

    /* renamed from: a */
    protected void m9951a(PickerView pickerView) {
        pickerView.setPreferredMaxOffsetItemCount(this.f26381l);
        pickerView.setItemHeight(this.f26382m);
        pickerView.setTextSize(this.f26383n);
        pickerView.setUnSelectedTextSize(this.f26384o);
        pickerView.setTextColor(this.f26385p);
        pickerView.setUnSelectedTextColor(this.f26386q);
        pickerView.setAutoFitSize(this.f26387r);
        pickerView.setCurved(this.f26388s);
    }

    /* renamed from: b */
    protected void m9949b(PickerView pickerView, boolean z) {
        addView(pickerView, new LinearLayout.LayoutParams(0, -2, z ? 1.0f : 2.0f));
    }
}
