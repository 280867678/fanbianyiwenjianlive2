package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import java.util.List;

class HPlayerPresenter$13 extends ResultHandleSubscriber<List<VideoListBean>> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ TabClickCallBack val$clickCallBack;
    final /* synthetic */ int val$tabId;

    HPlayerPresenter$13(HPlayerPresenter hPlayerPresenter, Context context, int i, TabClickCallBack tabClickCallBack) {
        this.this$0 = hPlayerPresenter;
        this.val$tabId = i;
        this.val$clickCallBack = tabClickCallBack;
        super(context);
    }

    public void onSuccessHandler(List<VideoListBean> list) {
        for (int i = 0; i < list.size(); i++) {
            ((VideoListBean) list.get(i)).setIsHighlight(false);
        }
        this.this$0.mPageData.put(Integer.valueOf(this.val$tabId), list);
        this.val$clickCallBack.success(list);
        ((HPlayerContract$View) HPlayerPresenter.access$1600(this.this$0)).showSmallLoadingView(false);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((HPlayerContract$View) HPlayerPresenter.access$1700(this.this$0)).showSmallLoadingView(false);
    }

    public void onError(Throwable th) {
        super.onError(th);
        ((HPlayerContract$View) HPlayerPresenter.access$1800(this.this$0)).showSmallLoadingView(false);
    }
}
