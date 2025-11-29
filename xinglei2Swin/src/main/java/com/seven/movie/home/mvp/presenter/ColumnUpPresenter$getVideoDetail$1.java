package com.seven.movie.home.mvp.presenter;

import android.content.Context;
import android.widget.Toast;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$getVideoDetail$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "onErrorHandlerCode", "", "msg", "", "onErrorHandlerMsg", "onSuccessHandler", "videoDetail", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$getVideoDetail$1 extends ResultHandleSubscriber<PVideoDetail> {
    final /* synthetic */ IntRef $id;
    final /* synthetic */ boolean $isShare;
    final /* synthetic */ UpFilePoster $model;
    final /* synthetic */ boolean $showLoading;
    final /* synthetic */ ColumnUpPresenter this$0;

    ColumnUpPresenter$getVideoDetail$1(ColumnUpPresenter columnUpPresenter, boolean z, boolean z2, IntRef intRef, UpFilePoster upFilePoster, Context context) {
        this.this$0 = columnUpPresenter;
        this.$showLoading = z;
        this.$isShare = z2;
        this.$id = intRef;
        this.$model = upFilePoster;
        super(context);
    }

    public void onSuccessHandler(@NotNull PVideoDetail pVideoDetail) {
        Intrinsics.checkNotNullParameter(pVideoDetail, "videoDetail");
        if (this.$showLoading) {
            PopupWindowService access$getPopupWindowService$p = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
            if (access$getPopupWindowService$p != null) {
                access$getPopupWindowService$p.hiddenLoading();
            }
        }
        if (this.$isShare) {
            ColumnUpPresenter.access$doShare(this.this$0, pVideoDetail);
        } else {
            ColumnUpPresenter.access$doPlay(this.this$0, this.$id.element, pVideoDetail, this.$model);
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        IView access$getMRootView$p = ColumnUpPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        Toast.makeText(access$getMRootView$p.getHActivity(), str, 0).show();
    }

    public void onErrorHandlerCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        str = ColumnUpPresenter.access$getPopupWindowService$p(this.this$0);
        if (str != null) {
            str.hiddenLoading();
        }
    }
}
