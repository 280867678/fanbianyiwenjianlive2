package com.slzhibo.library.ui.view.widget;

import android.app.Dialog;
import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.ui.view.widget.ActionSheetView.ActionSheetOperateListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ActionSheetView$JM9udNi9Ey0l2iJ-7ejBuugIX5E implements OnClickListener {
    private final /* synthetic */ Dialog f$0;
    private final /* synthetic */ ActionSheetOperateListener f$1;

    public /* synthetic */ -$$Lambda$ActionSheetView$JM9udNi9Ey0l2iJ-7ejBuugIX5E(Dialog dialog, ActionSheetOperateListener actionSheetOperateListener) {
        this.f$0 = dialog;
        this.f$1 = actionSheetOperateListener;
    }

    public final void onClick(View view) {
        ActionSheetView.lambda$showOperateCancelDialog$1(this.f$0, this.f$1, view);
    }
}
