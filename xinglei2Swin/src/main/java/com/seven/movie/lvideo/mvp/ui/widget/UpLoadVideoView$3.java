package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity;

class UpLoadVideoView$3 extends HOnClickListener {
    final /* synthetic */ UpLoadVideoView this$0;

    UpLoadVideoView$3(UpLoadVideoView upLoadVideoView, int i) {
        this.this$0 = upLoadVideoView;
        super(i);
    }

    public void onMultiClick(View view) {
        view = new Bundle();
        view.putString(ApiConstant.DATA, UpLoadVideoView.access$200(this.this$0));
        view.putInt("position", UpLoadVideoView.access$300(this.this$0));
        Intent intent = new Intent(AppManager.getAppManager().getTopActivity(), SelectPicActivity.class);
        intent.putExtras(view);
        AppManager.getAppManager().getTopActivity().startActivityForResult(intent, 1001);
    }
}
