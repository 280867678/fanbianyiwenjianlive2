package com.seven.movie.community.mvp.presenter;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityDetailPresenter$queryAllText$1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter$queryAllText$$inlined$let$lambda$1 implements NetModelCallback<String> {
    final /* synthetic */ PageResponse $it;
    final /* synthetic */ CommunityDetailPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    CommunityDetailPresenter$queryAllText$$inlined$let$lambda$1(PageResponse pageResponse, CommunityDetailPresenter communityDetailPresenter) {
        this.$it = pageResponse;
        this.this$0 = communityDetailPresenter;
    }

    public void onSuccess(@Nullable String str) {
        IView access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.hiddenLoading();
        }
        PageResponse pageResponse = this.$it;
        if (pageResponse != null) {
            pageResponse.setPostsLess(str);
        }
        str = this.$it;
        if (str != null) {
            str.setLessFlag(0);
        }
        str = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (str != null) {
            str.setDetailData(this.$it);
        }
    }

    public void onFail(@Nullable String str) {
        IView access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.hiddenLoading();
        }
        access$getMRootView$p = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            if (str == null) {
                str = "请求帖子内文失败，请重新进入";
            }
            access$getMRootView$p.showMessage(str);
        }
        str = ((CommunityDetailContract$View) this.this$0.mRootView);
        if (str != null) {
            str.setDetailData(this.$it);
        }
    }
}
