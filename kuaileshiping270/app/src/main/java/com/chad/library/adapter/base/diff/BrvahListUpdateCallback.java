package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOOoo00;

/* loaded from: classes3.dex */
public final class BrvahListUpdateCallback implements ListUpdateCallback {
    public final BaseQuickAdapter<?, ?> OooO0Oo;

    public BrvahListUpdateCallback(BaseQuickAdapter<?, ?> baseQuickAdapter) {
        C1907tw.OooO0o(baseQuickAdapter, "mAdapter");
        this.OooO0Oo = baseQuickAdapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int i, int i2, Object obj) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.OooO0Oo;
        baseQuickAdapter.notifyItemRangeChanged(i + baseQuickAdapter.OooOo(), i2, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.OooO0Oo;
        baseQuickAdapter.notifyItemRangeInserted(i + baseQuickAdapter.OooOo(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int i, int i2) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.OooO0Oo;
        baseQuickAdapter.notifyItemMoved(i + baseQuickAdapter.OooOo(), i2 + this.OooO0Oo.OooOo());
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int i, int i2) {
        oOOOoo00 OooOoo = this.OooO0Oo.OooOoo();
        if (OooOoo != null && OooOoo.OooOOO0() && this.OooO0Oo.getItemCount() == 0) {
            BaseQuickAdapter<?, ?> baseQuickAdapter = this.OooO0Oo;
            baseQuickAdapter.notifyItemRangeRemoved(i + baseQuickAdapter.OooOo(), i2 + 1);
            return;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter2 = this.OooO0Oo;
        baseQuickAdapter2.notifyItemRangeRemoved(i + baseQuickAdapter2.OooOo(), i2);
    }
}
