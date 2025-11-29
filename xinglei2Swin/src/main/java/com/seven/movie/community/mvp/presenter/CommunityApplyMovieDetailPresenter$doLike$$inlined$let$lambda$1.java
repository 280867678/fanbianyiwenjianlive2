package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter$doLike$1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Integer;)V", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailPresenter$doLike$$inlined$let$lambda$1 implements NetModelCallback<Integer> {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ ApplyMoviePage $it;
    final /* synthetic */ CommunityApplyMovieDetailPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    CommunityApplyMovieDetailPresenter$doLike$$inlined$let$lambda$1(ApplyMoviePage applyMoviePage, boolean z, CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter) {
        this.$it = applyMoviePage;
        this.$isLike = z;
        this.this$0 = communityApplyMovieDetailPresenter;
    }

    public void onSuccess(@Nullable Integer num) {
        boolean z = true;
        this.$it.setLike(this.$isLike ? Integer.valueOf(0) : Integer.valueOf(1));
        num = ((Number) this.$it.getCommunityData().get(0)).intValue();
        num = this.$isLike ? num - 1 : num + 1;
        if (num <= null) {
            num = null;
        }
        this.$it.getCommunityData().set(0, Integer.valueOf(num));
        num = ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView);
        int intValue = ((Number) this.$it.getCommunityData().get(0)).intValue();
        Integer isLike = this.$it.isLike();
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                num.setLikeNum(intValue, z);
                this.this$0.refreshPageData(this.$it);
            }
        }
        z = false;
        num.setLikeNum(intValue, z);
        this.this$0.refreshPageData(this.$it);
    }
}
