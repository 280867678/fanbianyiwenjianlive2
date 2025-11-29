package com.slzhibo.library.ui.view.widget;

import android.app.Dialog;
import android.view.View;
import com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ActionSheetView$YxccMkZkRfpcQw7mZ70oIqzz2dc implements OnItemClickListener {
    private final /* synthetic */ Dialog f$0;
    private final /* synthetic */ ActionSheetOperateListener f$1;

    public /* synthetic */ -$$Lambda$ActionSheetView$YxccMkZkRfpcQw7mZ70oIqzz2dc(Dialog dialog, ActionSheetOperateListener actionSheetOperateListener) {
        this.f$0 = dialog;
        this.f$1 = actionSheetOperateListener;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ActionSheetView.lambda$showOperateCancelDialog$0(this.f$0, this.f$1, baseQuickAdapter, view, i);
    }
}
