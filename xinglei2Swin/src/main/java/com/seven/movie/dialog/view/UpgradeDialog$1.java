package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;

class UpgradeDialog$1 implements OnClickListener {
    final /* synthetic */ UpgradeDialog this$0;

    UpgradeDialog$1(UpgradeDialog upgradeDialog) {
        this.this$0 = upgradeDialog;
    }

    public void onClick(View view) {
        if (UpgradeDialog.access$000(this.this$0) != null) {
            UpgradeDialog.access$000(this.this$0).onCloseDialogClick();
        }
        this.this$0.dismiss();
    }
}
