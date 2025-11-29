package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.view.View;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils.LiveBottomMoreMenuListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BottomDialogUtils$lXg2cN-fJZAXKxKnQTyDkr0E79w implements OnItemClickListener {
    private final /* synthetic */ Dialog f$0;
    private final /* synthetic */ LiveBottomMoreMenuListener f$1;

    public /* synthetic */ -$$Lambda$BottomDialogUtils$lXg2cN-fJZAXKxKnQTyDkr0E79w(Dialog dialog, LiveBottomMoreMenuListener liveBottomMoreMenuListener) {
        this.f$0 = dialog;
        this.f$1 = liveBottomMoreMenuListener;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BottomDialogUtils.lambda$getLiveBottomDialog$1(this.f$0, this.f$1, baseQuickAdapter, view, i);
    }
}
