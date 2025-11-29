package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.EditText;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/UploadLVideoActivity$initView$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoActivity$initView$1 extends HOnClickListener {
    final /* synthetic */ UploadLVideoActivity this$0;

    UploadLVideoActivity$initView$1(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public void onMultiClick(@Nullable View view) {
        view = this.this$0.getPrice();
        if (view != null) {
            UploadLVideoPresenter access$getMPresenter$p = ((UploadLVideoPresenter) this.this$0.mPresenter);
            Intrinsics.checkNotNull(access$getMPresenter$p);
            if (view > access$getMPresenter$p.getPrice()) {
                view = this.this$0;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("输入金额不能大于");
                UploadLVideoPresenter access$getMPresenter$p2 = ((UploadLVideoPresenter) this.this$0.mPresenter);
                Intrinsics.checkNotNull(access$getMPresenter$p2);
                stringBuilder.append(access$getMPresenter$p2.getPrice() / 100);
                stringBuilder.append("元");
                view.showMessage(stringBuilder.toString());
                return;
            }
        }
        if (this.this$0.getPrice() == null || (this.this$0.getEndreeTime() - this.this$0.getStartFreeTime() <= this.this$0.maxDuration && this.this$0.getEndreeTime() - this.this$0.getStartFreeTime() >= this.this$0.minDuration)) {
            this.this$0.showLoadingView();
            this.this$0.setSubmitEnable(false);
            view = ((UploadLVideoPresenter) this.this$0.mPresenter);
            if (view != null) {
                EditText editText = (EditText) this.this$0._$_findCachedViewById(R.id.edtTitle);
                Intrinsics.checkNotNullExpressionValue(editText, "edtTitle");
                String obj = editText.getText().toString();
                UpLoadVideoView upLoadVideoView = (UpLoadVideoView) this.this$0._$_findCachedViewById(R.id.uploadView);
                Intrinsics.checkNotNullExpressionValue(upLoadVideoView, "uploadView");
                view.validateUpLevelUpload(obj, upLoadVideoView.getUrl());
            }
            return;
        }
        view = this.this$0;
        stringBuilder = new StringBuilder();
        stringBuilder.append("试看片段在");
        stringBuilder.append(this.this$0.minDuration);
        stringBuilder.append('-');
        stringBuilder.append(this.this$0.maxDuration);
        stringBuilder.append("秒之间！");
        view.showMessage(stringBuilder.toString());
    }
}
