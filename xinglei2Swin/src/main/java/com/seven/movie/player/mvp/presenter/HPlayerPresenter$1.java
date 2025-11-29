package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import org.jetbrains.annotations.NotNull;

class HPlayerPresenter$1 extends ResultHandleSubscriber<PVideoDetail> {
    final /* synthetic */ HPlayerPresenter this$0;

    HPlayerPresenter$1(HPlayerPresenter hPlayerPresenter, Context context) {
        this.this$0 = hPlayerPresenter;
        super(context);
    }

    public void onSuccessHandler(PVideoDetail pVideoDetail) {
        this.this$0.setVideoDetail(pVideoDetail);
        HPlayerPresenter.access$000(this.this$0);
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        ToastUtils.showShort(str);
    }

    public void onErrorHandlerCode(@NotNull String str) {
        ((HPlayerContract$View) HPlayerPresenter.access$100(this.this$0)).showErrorView();
        String str2 = "该视频已下架";
        if (StringUtils.equalsIgnoreCase(str, ResultCode.PLAYER_VIDEO_DOWN)) {
            ((HPlayerContract$View) HPlayerPresenter.access$200(this.this$0)).onFinishPage();
            ToastUtils.showShort(str2);
        } else if (StringUtils.equalsIgnoreCase(str, ResultCode.MOVIE_NOT_EXIST) != null) {
            ((HPlayerContract$View) HPlayerPresenter.access$300(this.this$0)).onFinishPage();
            ToastUtils.showShort(str2);
        }
    }
}
