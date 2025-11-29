package com.chad.library.adapter.base.binder;

import androidx.databinding.ViewDataBinding;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* renamed from: com.chad.library.adapter.base.binder.QuickDataBindingItemBinder$BinderDataBindingHolder */
/* loaded from: classes.dex */
public final class QuickDataBindingItemBinder<DB extends ViewDataBinding> extends BaseViewHolder {
    private final DB dataBinding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public QuickDataBindingItemBinder(DB r3) {
        /*
            r2 = this;
            java.lang.String r0 = "dataBinding"
            tencent.p703vs.C5964j.m2152f(r3, r0)
            android.view.View r0 = r3.getRoot()
            java.lang.String r1 = "dataBinding.root"
            tencent.p703vs.C5964j.m2156b(r0, r1)
            r2.<init>(r0)
            r2.dataBinding = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chad.library.adapter.base.binder.QuickDataBindingItemBinder.<init>(androidx.databinding.ViewDataBinding):void");
    }

    public final DB getDataBinding() {
        return this.dataBinding;
    }
}
