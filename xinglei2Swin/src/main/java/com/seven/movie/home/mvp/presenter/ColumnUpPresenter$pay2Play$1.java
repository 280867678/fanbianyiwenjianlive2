package com.seven.movie.home.mvp.presenter;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$pay2Play$1", "Lcom/seven/movie/commonservice/dialog/service/PaymentListener;", "agree", "", "", "payment", "uploadVideo", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$pay2Play$1 implements PaymentListener {
    final /* synthetic */ UpFilePoster $model;
    final /* synthetic */ ColumnUpPresenter this$0;

    ColumnUpPresenter$pay2Play$1(ColumnUpPresenter columnUpPresenter, UpFilePoster upFilePoster) {
        this.this$0 = columnUpPresenter;
        this.$model = upFilePoster;
    }

    public void uploadVideo() {
        PopupWindowService access$getPopupWindowService$p = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
        if (access$getPopupWindowService$p != null) {
            access$getPopupWindowService$p.hiddenLoading();
        }
        StartActivityUtils.upload();
    }

    public void payment() {
        ColumnUpPresenter.access$buyVideo(this.this$0, this.$model, 6);
    }

    public void agree(boolean z) {
        VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z);
    }
}
