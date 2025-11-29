package com.seven.movie.community.mvp.presenter;

import com.jess.arms.integration.AppManager;
import com.seven.movie.common.helper.HEditNewHelper$IEditListener;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.listener.EditListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter$initEditHelper$1", "Lcom/seven/movie/common/helper/HEditNewHelper$IEditListener;", "deleteAll", "", "list", "", "Lcom/seven/movie/common/mvp/model/entity/HEditNewBean;", "refresh", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditItemPresenter$initEditHelper$1 implements HEditNewHelper$IEditListener {
    final /* synthetic */ CommunityApplyMovieEditItemPresenter this$0;

    CommunityApplyMovieEditItemPresenter$initEditHelper$1(CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter) {
        this.this$0 = communityApplyMovieEditItemPresenter;
    }

    public void deleteAll(@Nullable List<HEditNewBean> list) {
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            List arrayList = new ArrayList();
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                EditListener data = ((HEditNewBean) list.get(size)).getData();
                if (data != null) {
                    ApplyMoviePage applyMoviePage = (ApplyMoviePage) data;
                    if (CommunityApplyMovieEditItemPresenter.access$getType$p(this.this$0) == 0) {
                        arrayList.add(Integer.valueOf(applyMoviePage.getId()));
                    } else {
                        arrayList.add(new OperationRep(applyMoviePage.getId(), 1, 0));
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage");
                }
            }
            list = CommunityApplyMovieEditItemPresenter.access$getMPopupWindowService$p(this.this$0);
            if (list != null) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                list.centerPopupConfirm(appManager.getTopActivity(), "删除后无法复原\n确认删除？", new CommunityApplyMovieEditItemPresenter$initEditHelper$1$deleteAll$1(this, arrayList));
            }
        }
    }

    public void refresh() {
        CommunityApplyMovieEditItemPresenter.access$getMAdapter$p(this.this$0).notifyDataSetChanged();
    }
}
