package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.pay.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/pay/mvp/ui/activity/UploadRechargeRecordActivity$initListener$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadRechargeRecordActivity$initListener$1 extends HOnClickListener {
    final /* synthetic */ UploadRechargeRecordActivity this$0;

    UploadRechargeRecordActivity$initListener$1(UploadRechargeRecordActivity uploadRechargeRecordActivity) {
        this.this$0 = uploadRechargeRecordActivity;
    }

    public void onMultiClick(@Nullable View view) {
        view = UploadRechargeRecordActivity.access$getMPresenter$p(this.this$0);
        if (view == null || view.isUploadTask() != 1) {
            if (UploadRechargeRecordActivity.access$isShowPic$p(this.this$0) != null) {
                StartActivityUtils.startShowBigPic((ImageView) this.this$0._$_findCachedViewById(R.id.iv_icon), UploadRechargeRecordActivity.access$getPath$p(this.this$0));
            } else {
                view = UploadRechargeRecordActivity.access$getMPresenter$p(this.this$0);
                if (view != null) {
                    view.selectRechargeRecord();
                }
            }
            return;
        }
        this.this$0.showMessage("当前已有视频上传中，请稍后尝试");
    }
}
