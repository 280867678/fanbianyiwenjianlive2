package com.seven.movie.dialog.view;

import android.view.View;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/ResetIdentifyCardView$logoutPhone$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Double;)V", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResetIdentifyCardView$logoutPhone$1 implements NetModelCallback<Double> {
    final /* synthetic */ ResetIdentifyCardView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ResetIdentifyCardView$logoutPhone$1(ResetIdentifyCardView resetIdentifyCardView) {
        this.this$0 = resetIdentifyCardView;
    }

    public void onSuccess(@Nullable Double d) {
        SessionManager.getDefault().clearToken();
        ToastUtils.showShort("注销手机号成功");
        d = this.this$0.getOnVerificationOnClickListener();
        if (d != null) {
            d.onClick(new View(this.this$0.getContext()));
        }
    }

    public void onFail(@Nullable String str) {
        str = this.this$0.mLoadingDialog;
        if (str != null) {
            str.hiddenDialog();
        }
    }
}
