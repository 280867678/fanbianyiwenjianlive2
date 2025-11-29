package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.RefreshPageResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityDetailPresenter$queryDetail$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "pageResponse", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityDetailPresenter$queryDetail$1 extends ResultHandleSubscriber<PageResponse> {
    final /* synthetic */ CommunityDetailPresenter this$0;

    CommunityDetailPresenter$queryDetail$1(CommunityDetailPresenter communityDetailPresenter) {
        this.this$0 = communityDetailPresenter;
    }

    public void onSuccessHandler(@NotNull PageResponse pageResponse) {
        PageResponse mPageResponse;
        Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
        if (this.this$0.getMPageResponse() == null) {
            CommunityDetailPresenter communityDetailPresenter = this.this$0;
            PageResponse mPageResponse2 = communityDetailPresenter.getMPageResponse();
            if (mPageResponse2 == null) {
                mPageResponse2 = pageResponse;
            }
            communityDetailPresenter.setMPageResponse(mPageResponse2);
            mPageResponse = this.this$0.getMPageResponse();
            if (mPageResponse != null) {
                mPageResponse.setLessFlag(1);
            }
        }
        mPageResponse = this.this$0.getMPageResponse();
        if (mPageResponse != null) {
            mPageResponse.setM3u8Format(pageResponse.getM3u8Format());
            mPageResponse.setCommunityData(pageResponse.getCommunityData());
        }
        RefreshPageResponse refreshPageResponse = new RefreshPageResponse();
        refreshPageResponse.setPageId(this.this$0.getPageId());
        refreshPageResponse.setPosition(this.this$0.getPosition());
        refreshPageResponse.setPageResponse(pageResponse);
        EventBus.getDefault().post(refreshPageResponse, EventBusHub.REFRESH_COMMUNITY_DATA);
        this.this$0.queryAllText();
    }

    public void onErrorHandlerCode(@Nullable String str) {
        super.onErrorHandlerCode(str);
        this.this$0.queryAllText();
    }
}
