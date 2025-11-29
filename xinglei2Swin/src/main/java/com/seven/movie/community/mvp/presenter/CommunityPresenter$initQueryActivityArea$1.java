package com.seven.movie.community.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.community.mvp.contract.CommunityContract$View;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityPresenter$initQueryActivityArea$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "list", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPresenter$initQueryActivityArea$1 extends ResultHandleSubscriber<List<? extends CmtActivityArea>> {
    final /* synthetic */ CommunityPresenter this$0;

    CommunityPresenter$initQueryActivityArea$1(CommunityPresenter communityPresenter) {
        this.this$0 = communityPresenter;
    }

    public void onSuccessHandler(@Nullable List<CmtActivityArea> list) {
        CommunityContract$View access$getMRootView$p = ((CommunityContract$View) this.this$0.mRootView);
        if (access$getMRootView$p != null) {
            access$getMRootView$p.setActivityAreaData(list, this.this$0.getPages());
        }
    }

    public void onErrorHandlerCode(@Nullable String str) {
        super.onErrorHandlerCode(str);
        str = ((CommunityContract$View) this.this$0.mRootView);
        if (str != null) {
            str.showErrorView();
        }
    }
}
