package com.seven.movie.dialog.view;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;

class UpdateDialog$3 extends HOnClickListener {
    final /* synthetic */ UpdateDialog this$0;

    UpdateDialog$3(UpdateDialog updateDialog) {
        this.this$0 = updateDialog;
    }

    public void onMultiClick(View view) {
        BitmapUtil.save2Album(AppManager.getAppManager().getTopActivity(), LayoutToBitmapUtils.INSTANCE.identifyCardViewToBitmap(UpdateDialog.access$100(this.this$0)));
    }
}
