package com.zhy.view.flowlayout;

import android.content.Context;
import android.view.View;
import android.widget.Checkable;
import android.widget.FrameLayout;

/* loaded from: classes5.dex */
public class TagView extends FrameLayout implements Checkable {

    /* renamed from: b */
    private static final int[] f55575b = {16842912};

    /* renamed from: a */
    private boolean f55576a;

    public TagView(Context context) {
        super(context);
    }

    public View getTagView() {
        return getChildAt(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            mergeDrawableStates(onCreateDrawableState, f55575b);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f55576a != z) {
            this.f55576a = z;
            refreshDrawableState();
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f55576a;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f55576a);
    }
}
