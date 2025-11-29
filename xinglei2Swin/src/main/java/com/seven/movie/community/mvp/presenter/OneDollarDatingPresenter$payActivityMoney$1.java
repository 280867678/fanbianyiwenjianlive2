package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import com.seven.movie.community.mvp.ui.widget.CountDownView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/presenter/OneDollarDatingPresenter$payActivityMoney$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Integer;)V", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingPresenter$payActivityMoney$1 implements NetModelCallback<Integer> {
    final /* synthetic */ int $money;
    final /* synthetic */ int $position;
    final /* synthetic */ OneDollarDatingPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    OneDollarDatingPresenter$payActivityMoney$1(OneDollarDatingPresenter oneDollarDatingPresenter, int i, int i2) {
        this.this$0 = oneDollarDatingPresenter;
        this.$position = i;
        this.$money = i2;
    }

    public void onSuccess(@Nullable Integer num) {
        ((OneDollarDatingContract$View) this.this$0.mRootView).showMessage("投入金额成功");
        ((OneDollarDatingContract$View) this.this$0.mRootView).hiddenNewLoading();
        ((OneDollarResponse) this.this$0.getOneDollarDatingAdapter().getData().get(this.$position)).setBettingAmount(((OneDollarResponse) this.this$0.getOneDollarDatingAdapter().getData().get(this.$position)).getBettingAmount() + (this.$money * 100));
        ((OneDollarResponse) this.this$0.getOneDollarDatingAdapter().getData().get(this.$position)).setActAmount(((OneDollarResponse) this.this$0.getOneDollarDatingAdapter().getData().get(this.$position)).getActAmount() + (this.$money * 100));
        ((CountDownView) this.this$0.getOneDollarDatingAdapter().getCountDownViews().get(this.$position)).destroyCountDownTime();
        this.this$0.getOneDollarDatingAdapter().notifyItemChanged(this.$position + this.this$0.getOneDollarDatingAdapter().getHeaderLayoutCount());
    }

    public void onFail(@Nullable String str) {
        ((OneDollarDatingContract$View) this.this$0.mRootView).hiddenNewLoading();
    }
}
