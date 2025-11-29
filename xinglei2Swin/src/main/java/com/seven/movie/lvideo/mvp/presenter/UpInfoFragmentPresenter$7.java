package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import java.util.ArrayList;

class UpInfoFragmentPresenter$7 implements NetModelCallback<LVideoAddr> {
    final /* synthetic */ UpInfoFragmentPresenter this$0;
    final /* synthetic */ int val$id;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    UpInfoFragmentPresenter$7(UpInfoFragmentPresenter upInfoFragmentPresenter, int i) {
        this.this$0 = upInfoFragmentPresenter;
        this.val$id = i;
    }

    public void onSuccess(LVideoAddr lVideoAddr) {
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$1000(this.this$0)).hiddenDialog();
        UpInfoFragmentPresenter upInfoFragmentPresenter = this.this$0;
        if (upInfoFragmentPresenter.author != null) {
            if (upInfoFragmentPresenter.userStat != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.this$0.getLVideoPage(lVideoAddr));
                lVideoAddr = new Bundle();
                lVideoAddr.putInt(ApiConstant.VIDEO_ID, this.val$id);
                lVideoAddr.putString("type", "upInfoVerify");
                lVideoAddr.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
                lVideoAddr.putBoolean(ApiConstant.SEARCH_RESULT_DATA, true);
                SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(arrayList));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, lVideoAddr);
                return;
            }
        }
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$1100(this.this$0)).showMessage("数据加载中...");
    }

    public void onFail(String str) {
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$1200(this.this$0)).hiddenDialog();
    }
}
