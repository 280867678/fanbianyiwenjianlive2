package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;

class UpgradeDialog$5 implements OnClickListener {
    final /* synthetic */ UpgradeDialog this$0;

    UpgradeDialog$5(UpgradeDialog upgradeDialog) {
        this.this$0 = upgradeDialog;
    }

    public void onClick(View view) {
        if (UpgradeDialog.access$000(this.this$0) != null) {
            UpgradeDialog.access$000(this.this$0).onUpdateCompleteClick();
            UpgradeDialog.access$300(this.this$0).setVisibility(8);
        }
    }
}
