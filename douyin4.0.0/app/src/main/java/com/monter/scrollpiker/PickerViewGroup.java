package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class PickerViewGroup extends LinearLayout {

    /* renamed from: l */
    protected int f28577l;

    /* renamed from: m */
    protected int f28578m;

    /* renamed from: n */
    protected int f28579n;

    /* renamed from: o */
    protected int f28580o;

    /* renamed from: p */
    protected int f28581p;

    /* renamed from: q */
    protected int f28582q;

    /* renamed from: r */
    protected boolean f28583r;

    /* renamed from: s */
    protected boolean f28584s;

    public PickerViewGroup(Context context) {
        this(context, null);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickerViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28577l = 3;
        this.f28581p = ViewCompat.f5179s;
        this.f28582q = -16776961;
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5087R.styleable.PickerViewGroup);
        this.f28577l = obtainStyledAttributes.getInt(C5087R.styleable.PickerViewGroup_preferredMaxOffsetItemCount, 3);
        this.f28578m = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerViewGroup_itemHeight, C5094g.m12335b(getContext(), 24));
        int a = C5094g.m12337a(getContext(), 14);
        int a2 = C5094g.m12337a(getContext(), 12);
        this.f28579n = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerViewGroup_textSize, a);
        this.f28580o = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerViewGroup_textSizeUnselected, a2);
        this.f28581p = obtainStyledAttributes.getColor(C5087R.styleable.PickerViewGroup_textColor, ViewCompat.f5179s);
        this.f28582q = obtainStyledAttributes.getColor(C5087R.styleable.PickerViewGroup_textColorUnselected, -16776961);
        this.f28583r = obtainStyledAttributes.getBoolean(C5087R.styleable.PickerViewGroup_autoFitSize, true);
        this.f28584s = obtainStyledAttributes.getBoolean(C5087R.styleable.PickerViewGroup_curved, false);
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
        this.f28584s = z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((PickerView) getChildAt(i)).setCurved(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void settlePickerView(PickerView pickerView) {
        m12360a(pickerView, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m12360a(PickerView pickerView, boolean z) {
        if (pickerView != null) {
            m12361a(pickerView);
            m12359b(pickerView, z);
        }
    }

    /* renamed from: a */
    protected void m12361a(PickerView pickerView) {
        pickerView.setPreferredMaxOffsetItemCount(this.f28577l);
        pickerView.setItemHeight(this.f28578m);
        pickerView.setTextSize(this.f28579n);
        pickerView.setUnSelectedTextSize(this.f28580o);
        pickerView.setTextColor(this.f28581p);
        pickerView.setUnSelectedTextColor(this.f28582q);
        pickerView.setAutoFitSize(this.f28583r);
        pickerView.setCurved(this.f28584s);
    }

    /* renamed from: b */
    protected void m12359b(PickerView pickerView, boolean z) {
        addView(pickerView, new LinearLayout.LayoutParams(0, -2, z ? 1.0f : 2.0f));
    }
}
