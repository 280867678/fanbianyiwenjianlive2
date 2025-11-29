package com.seven.movie.community.mvp.presenter;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/community/mvp/presenter/MyApplyMovieMainPresenter$initUploadData$1", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "onFail", "", "code", "", "onProgress", "progress", "", "success", "data", "workOrdersuccess", "uploadTask", "Lcom/seven/movie/commonservice/lvideo/service/UploadTask;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MyApplyMovieMainPresenter$initUploadData$1 implements DownloadCallBack {
    final /* synthetic */ MyApplyMovieMainPresenter this$0;

    public void workOrdersuccess(@NotNull UploadTask uploadTask) {
        Intrinsics.checkNotNullParameter(uploadTask, "uploadTask");
    }

    MyApplyMovieMainPresenter$initUploadData$1(MyApplyMovieMainPresenter myApplyMovieMainPresenter) {
        this.this$0 = myApplyMovieMainPresenter;
    }

    public void success(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        str = this.this$0;
        IView access$getMRootView$p = MyApplyMovieMainPresenter.access$getMRootView$p(str);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        str.setMJumpDialog(new JumpDialog(access$getMRootView$p.getHActivity(), true, false));
        str = this.this$0.getMJumpDialog();
        if (str != null) {
            str.setContent("上传成功！请稍后刷新列表");
        }
        str = this.this$0.getMJumpDialog();
        if (str != null) {
            str.setStatus(1);
        }
        str = this.this$0.getMJumpDialog();
        if (str != null) {
            str.setOneBtnText("确定");
        }
        str = this.this$0.getMJumpDialog();
        if (str != null) {
            str.setGravLeft(true);
        }
        str = this.this$0.getMJumpDialog();
        if (str != null) {
            str.show();
        }
        MyApplyMovieMainPresenter.access$getMRootView$p(this.this$0).setSuccess();
    }

    public void onProgress(int i) {
        MyApplyMovieMainPresenter.access$getMRootView$p(this.this$0).setBarProgress(i);
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        MyApplyMovieMainPresenter.access$getMRootView$p(this.this$0).setData((UploadTask) this.this$0.getMUploadService().getUploadTask().get(0));
        if (StringsKt.contains$default(str, ResultCode.REWARD_NO_BALANCE, false, 2, null)) {
            this.this$0.showVipDialog();
        } else {
            MyApplyMovieMainPresenter.access$getMRootView$p(this.this$0).showMessage(str);
        }
    }
}
