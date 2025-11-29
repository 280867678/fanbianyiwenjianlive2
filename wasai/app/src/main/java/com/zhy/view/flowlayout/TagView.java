package com.zhy.view.flowlayout;

import android.content.Context;
import android.view.View;
import android.widget.Checkable;
import android.widget.FrameLayout;

/* renamed from: com.zhy.view.flowlayout.d */
/* loaded from: classes2.dex */
public class TagView extends FrameLayout implements Checkable {

    /* renamed from: b */
    private static final int[] f26211b = {16842912};

    /* renamed from: a */
    private boolean f26212a;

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
            mergeDrawableStates(onCreateDrawableState, f26211b);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f26212a != z) {
            this.f26212a = z;
            refreshDrawableState();
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f26212a;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f26212a);
    }
}
