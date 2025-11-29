package com.chad.library.adapter.base.binder;

import androidx.viewbinding.ViewBinding;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* renamed from: com.chad.library.adapter.base.binder.QuickViewBindingItemBinder$BinderVBHolder */
/* loaded from: classes.dex */
public final class QuickViewBindingItemBinder<VB extends ViewBinding> extends BaseViewHolder {
    private final VB viewBinding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public QuickViewBindingItemBinder(VB r3) {
        /*
            r2 = this;
            java.lang.String r0 = "viewBinding"
            tencent.p703vs.C5964j.m2152f(r3, r0)
            android.view.View r0 = r3.getRoot()
            java.lang.String r1 = "viewBinding.root"
            tencent.p703vs.C5964j.m2156b(r0, r1)
            r2.<init>(r0)
            r2.viewBinding = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chad.library.adapter.base.binder.QuickViewBindingItemBinder.<init>(androidx.viewbinding.ViewBinding):void");
    }

    public final VB getViewBinding() {
        return this.viewBinding;
    }
}
