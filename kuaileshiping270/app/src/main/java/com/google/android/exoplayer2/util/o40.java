package com.google.android.exoplayer2.util;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class o40 extends ViewGroup implements l40 {
    public final List<p40> OooO0Oo;
    public final List<s40> OooO0o;
    public final List<r40> OooO0o0;
    public int OooO0oO;

    /* loaded from: classes5.dex */
    public class OooO00o implements View.OnClickListener {
        public final /* synthetic */ p40 OooO0Oo;

        public OooO00o(p40 p40Var) {
            this.OooO0Oo = p40Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int indexOf = o40.this.OooO0Oo.indexOf(this.OooO0Oo);
            if (indexOf >= 0) {
                o40.this.setSelect(indexOf);
            }
        }
    }

    public o40(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.util.l40
    public void OooO00o(r40 r40Var) {
        this.OooO0o0.add(r40Var);
    }

    @Override // com.google.android.exoplayer2.util.l40
    public void OooO0O0(s40 s40Var) {
        this.OooO0o.add(s40Var);
    }

    public void OooO0Oo(List<p40> list, boolean z) {
        this.OooO0Oo.clear();
        this.OooO0Oo.addAll(list);
        if (z) {
            setLayoutTransition(new LayoutTransition());
        }
        int size = this.OooO0Oo.size();
        for (int i = 0; i < size; i++) {
            p40 p40Var = this.OooO0Oo.get(i);
            p40Var.setChecked(false);
            addView(p40Var);
            p40Var.setOnClickListener(new OooO00o(p40Var));
        }
        this.OooO0oO = 0;
        this.OooO0Oo.get(0).setChecked(true);
    }

    public void OooO0o0(int i, boolean z) {
        int i2 = this.OooO0oO;
        if (i != i2) {
            this.OooO0oO = i;
            if (i2 >= 0) {
                this.OooO0Oo.get(i2).setChecked(false);
            }
            this.OooO0Oo.get(this.OooO0oO).setChecked(true);
            if (z) {
                for (r40 r40Var : this.OooO0o0) {
                    r40Var.OooO00o(this.OooO0oO, i2);
                }
                for (s40 s40Var : this.OooO0o) {
                    s40Var.OooO00o(this.OooO0oO, i2);
                }
            }
        } else if (z) {
            for (r40 r40Var2 : this.OooO0o0) {
                this.OooO0Oo.get(this.OooO0oO).OooO00o();
                r40Var2.OooO0O0(this.OooO0oO);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return o40.class.getName();
    }

    public int getItemCount() {
        return this.OooO0Oo.size();
    }

    @Override // com.google.android.exoplayer2.util.l40
    public int getSelected() {
        return this.OooO0oO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                childAt.layout(0, paddingTop, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + paddingTop);
                paddingTop += childAt.getMeasuredHeight();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(makeMeasureSpec2, ViewGroup.getChildMeasureSpec(makeMeasureSpec, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
                paddingTop += childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), paddingTop);
    }

    @Override // com.google.android.exoplayer2.util.l40
    public void setSelect(int i) {
        OooO0o0(i, true);
    }

    public o40(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public o40(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO0Oo = new ArrayList();
        this.OooO0o0 = new ArrayList();
        this.OooO0o = new ArrayList();
        this.OooO0oO = -1;
        setLayoutTransition(new LayoutTransition());
    }
}
