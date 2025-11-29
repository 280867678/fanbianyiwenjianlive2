package com.seven.movie.lvideo.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;

class ShortVideoAdapter$1 implements OnClickListener {
    final /* synthetic */ ShortVideoAdapter this$0;
    final /* synthetic */ LVideoPage val$lVideoPage;

    ShortVideoAdapter$1(ShortVideoAdapter shortVideoAdapter, LVideoPage lVideoPage) {
        this.this$0 = shortVideoAdapter;
        this.val$lVideoPage = lVideoPage;
    }

    public void onClick(View view) {
        view = new Bundle();
        view.putInt(ApiConstant.VIDEO_ID, this.val$lVideoPage.getId());
        view.putString("type", "shortVideoBuy");
        view.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
        SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.this$0.getData()));
        Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, view);
    }
}
