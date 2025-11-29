package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class CommunityEditListPresenter$initEditHelper$2 implements HEditHelper$IOnItemClick {
    final /* synthetic */ CommunityEditListPresenter this$0;

    CommunityEditListPresenter$initEditHelper$2(CommunityEditListPresenter communityEditListPresenter) {
        this.this$0 = communityEditListPresenter;
    }

    public final void onItemClick() {
        ((CommunityEditListContract$View) this.this$0.mRootView).showItemSelectState();
    }
}
