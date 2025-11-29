package com.slzhibo.library.utils.adapter;

import android.view.View;
import com.slzhibo.library.utils.RxViewUtils.RxViewAction;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BaseQuickAdapter$RQu5OVu5kVTJsA2Avp77siy3Asc implements RxViewAction {
    private final /* synthetic */ BaseQuickAdapter f$0;
    private final /* synthetic */ BaseViewHolder f$1;
    private final /* synthetic */ View f$2;

    public /* synthetic */ -$$Lambda$BaseQuickAdapter$RQu5OVu5kVTJsA2Avp77siy3Asc(BaseQuickAdapter baseQuickAdapter, BaseViewHolder baseViewHolder, View view) {
        this.f$0 = baseQuickAdapter;
        this.f$1 = baseViewHolder;
        this.f$2 = view;
    }

    public final void action(Object obj) {
        this.f$0.lambda$bindViewClickListener$0$BaseQuickAdapter(this.f$1, this.f$2, obj);
    }
}
