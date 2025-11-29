package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract$View;
import com.seven.movie.community.mvp.model.entity.rep.TagDetailRep;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityTagDetailPresenter$initParameter$1$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/community/mvp/model/entity/rep/TagDetailRep;", "onSuccessHandler", "", "tagData", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityTagDetailPresenter$initParameter$$inlined$apply$lambda$1 extends ResultHandleSubscriber<TagDetailRep> {
    final /* synthetic */ ArrayList $dataList$inlined;
    final /* synthetic */ CommunityTagDetailPresenter this$0;

    CommunityTagDetailPresenter$initParameter$$inlined$apply$lambda$1(CommunityTagDetailPresenter communityTagDetailPresenter, ArrayList arrayList) {
        this.this$0 = communityTagDetailPresenter;
        this.$dataList$inlined = arrayList;
    }

    public void onSuccessHandler(@Nullable TagDetailRep tagDetailRep) {
        if (tagDetailRep != null) {
            CommunityTagDetailContract$View access$getMRootView$p = ((CommunityTagDetailContract$View) this.this$0.mRootView);
            if (access$getMRootView$p != null) {
                access$getMRootView$p.setTagData(tagDetailRep);
            }
        }
    }
}
