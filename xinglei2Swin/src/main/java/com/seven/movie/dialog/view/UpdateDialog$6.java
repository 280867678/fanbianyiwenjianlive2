package com.seven.movie.dialog.view;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.WebViewUtils;

class UpdateDialog$6 extends HOnClickListener {
    final /* synthetic */ UpdateDialog this$0;

    UpdateDialog$6(UpdateDialog updateDialog) {
        this.this$0 = updateDialog;
    }

    public void onMultiClick(View view) {
        WebViewUtils.startNoInvitationCodeWebViewActivity(UpdateDialog.access$100(this.this$0), StringUtils.emptyString(UpdateDialog.access$300(this.this$0)), "官网地址错误");
    }
}
