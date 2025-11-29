package com.niming.weipa.p298ui.hot_video.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.niming.weipa.ui.hot_video.widget.ScrollLinearLayoutManager */
/* loaded from: classes2.dex */
public class ScrollLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private boolean f30965a = true;

    public ScrollLinearLayoutManager(Context context) {
        super(context);
    }

    public ScrollLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public ScrollLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollVertically() {
        if (!this.f30965a) {
            return false;
        }
        return super.canScrollVertically();
    }

    /* renamed from: a */
    public void m8844a(boolean z) {
        this.f30965a = z;
    }
}
