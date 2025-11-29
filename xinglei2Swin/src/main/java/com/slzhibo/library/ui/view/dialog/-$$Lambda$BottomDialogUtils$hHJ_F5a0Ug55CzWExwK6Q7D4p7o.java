package com.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.view.View;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils.LiveBottomMoreMenuListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BottomDialogUtils$hHJ_F5a0Ug55CzWExwK6Q7D4p7o implements OnItemClickListener {
    private final /* synthetic */ Dialog f$0;
    private final /* synthetic */ LiveBottomMoreMenuListener f$1;

    public /* synthetic */ -$$Lambda$BottomDialogUtils$hHJ_F5a0Ug55CzWExwK6Q7D4p7o(Dialog dialog, LiveBottomMoreMenuListener liveBottomMoreMenuListener) {
        this.f$0 = dialog;
        this.f$1 = liveBottomMoreMenuListener;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BottomDialogUtils.lambda$getLiveBottomDialog$0(this.f$0, this.f$1, baseQuickAdapter, view, i);
    }
}
