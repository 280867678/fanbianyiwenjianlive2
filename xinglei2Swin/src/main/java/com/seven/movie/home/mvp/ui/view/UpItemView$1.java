package com.seven.movie.home.mvp.ui.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;

class UpItemView$1 extends HOnClickListener {
    final /* synthetic */ UpItemView this$0;
    final /* synthetic */ Activity val$activity;
    final /* synthetic */ String val$actressName;
    final /* synthetic */ String val$avatarUrl;
    final /* synthetic */ boolean val$isActivity;
    final /* synthetic */ int val$userId;

    UpItemView$1(UpItemView upItemView, String str, int i, String str2, boolean z, Activity activity) {
        this.this$0 = upItemView;
        this.val$avatarUrl = str;
        this.val$userId = i;
        this.val$actressName = str2;
        this.val$isActivity = z;
        this.val$activity = activity;
    }

    public void onMultiClick(View view) {
        view = new ShortAuthorRep(this.val$avatarUrl, this.val$userId, this.val$actressName);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ApiConstant.DATA, view);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
        if (this.val$isActivity != null) {
            this.val$activity.finish();
        }
    }
}
