package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0018\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityDetailPresenter$queryNext$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "onSuccessHandler", "", "list", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter$queryNext$1 extends ResultHandleSubscriber<List<? extends PageResponse>> {
    final /* synthetic */ CommunityDetailPresenter this$0;

    CommunityDetailPresenter$queryNext$1(CommunityDetailPresenter communityDetailPresenter) {
        this.this$0 = communityDetailPresenter;
    }

    public void onSuccessHandler(@Nullable List<PageResponse> list) {
        if (list != null && (list.isEmpty() ^ 1) != 0) {
            this.this$0.setMPageResponse((PageResponse) list.get(0));
            this.this$0.queryAllText();
        }
    }
}
