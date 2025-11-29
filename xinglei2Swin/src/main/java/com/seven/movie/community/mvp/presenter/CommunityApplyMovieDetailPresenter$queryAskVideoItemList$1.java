package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter$queryAskVideoItemList$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "onFail", "", "code", "", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieDetailPresenter$queryAskVideoItemList$1 implements NetModelCallback<List<? extends AskVideoItemp>> {
    final /* synthetic */ CommunityApplyMovieDetailPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    CommunityApplyMovieDetailPresenter$queryAskVideoItemList$1(CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter) {
        this.this$0 = communityApplyMovieDetailPresenter;
    }

    public void onSuccess(@Nullable List<AskVideoItemp> list) {
        if (this.this$0.getCurrentPage() == 1) {
            ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).setAskVideoItem(list);
        } else {
            ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).addAskVideoItem(list);
        }
        if (list != null) {
            if (list.size() < 10) {
                ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).loadSuccess();
            } else {
                ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).loadMore();
            }
        }
        list = this.this$0;
        list.setCurrentPage(list.getCurrentPage() + 1);
    }

    public void onFail(@Nullable String str) {
        ((CommunityApplyMovieDetailContract$View) this.this$0.mRootView).loadFailure();
    }
}
