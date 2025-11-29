package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.ActivityUserInfop;
import com.seven.movie.community.mvp.ui.widget.InvestRecordHeadView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/presenter/InvestRecordPresenter$queryActUserBetting$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/community/bean/ActivityUserInfop;", "onFail", "", "code", "", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class InvestRecordPresenter$queryActUserBetting$1 implements NetModelCallback<ActivityUserInfop> {
    final /* synthetic */ InvestRecordPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    InvestRecordPresenter$queryActUserBetting$1(InvestRecordPresenter investRecordPresenter) {
        this.this$0 = investRecordPresenter;
    }

    public void onSuccess(@Nullable ActivityUserInfop activityUserInfop) {
        InvestRecordHeadView access$getInvestRecordHeadView$p = this.this$0.investRecordHeadView;
        if (access$getInvestRecordHeadView$p != null) {
            access$getInvestRecordHeadView$p.setActivityInfo(activityUserInfop);
        }
    }
}
