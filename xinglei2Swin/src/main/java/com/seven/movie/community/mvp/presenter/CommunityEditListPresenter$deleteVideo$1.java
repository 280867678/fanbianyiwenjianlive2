package com.seven.movie.community.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityEditListPresenter$deleteVideo$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onSuccessHandler", "", "e", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityEditListPresenter$deleteVideo$1 extends ResultHandleSubscriber<Integer> {
    final /* synthetic */ List $ids;
    final /* synthetic */ CommunityEditListPresenter this$0;

    CommunityEditListPresenter$deleteVideo$1(CommunityEditListPresenter communityEditListPresenter, List list) {
        this.this$0 = communityEditListPresenter;
        this.$ids = list;
    }

    public void onSuccessHandler(int i) {
        ToastUtils.showShort("删除成功");
        this.this$0.isDelete = true;
        this.this$0.loadFirstData();
        ((CommunityEditListContract$View) this.this$0.mRootView).showDeleteSuccess();
        if (((CommunityEditListContract$View) this.this$0.mRootView).getRefreshTotalNumListener() != 0) {
            i = ((CommunityEditListContract$View) this.this$0.mRootView).getRefreshTotalNumListener();
            Intrinsics.checkNotNull(i);
            i.getTotalNum(this.this$0.type - 1, this.this$0.totalNum - this.$ids.size());
        }
    }
}
