package com.seven.movie.dialog.view;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class UpdateDialog$4 extends HOnClickListener {
    final /* synthetic */ UpdateDialog this$0;

    UpdateDialog$4(UpdateDialog updateDialog) {
        this.this$0 = updateDialog;
    }

    public void onMultiClick(View view) {
        if (UpdateDialog.access$000(this.this$0) != null) {
            UpdateDialog.access$000(this.this$0).onUpdateDownloadClick();
        }
    }
}
