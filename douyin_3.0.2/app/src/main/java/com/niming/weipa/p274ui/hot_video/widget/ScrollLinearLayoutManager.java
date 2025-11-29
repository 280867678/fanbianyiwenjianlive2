package com.niming.weipa.p274ui.hot_video.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: com.niming.weipa.ui.hot_video.widget.ScrollLinearLayoutManager */
/* loaded from: classes2.dex */
public class ScrollLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private boolean f27954a = true;

    public ScrollLinearLayoutManager(Context context) {
        super(context);
    }

    public ScrollLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public ScrollLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: i */
    public boolean mo7841i() {
        if (!this.f27954a) {
            return false;
        }
        return super.mo7841i();
    }

    /* renamed from: h */
    public void m7842h(boolean z) {
        this.f27954a = z;
    }
}
