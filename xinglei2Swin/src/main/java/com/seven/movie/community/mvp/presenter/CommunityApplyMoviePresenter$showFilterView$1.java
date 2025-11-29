package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonservice.dialog.service.FilterOnClickListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/community/mvp/presenter/CommunityApplyMoviePresenter$showFilterView$1", "Lcom/seven/movie/commonservice/dialog/service/FilterOnClickListener;", "onCloseClick", "", "onFilterData", "datas", "", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMoviePresenter$showFilterView$1 implements FilterOnClickListener {
    final /* synthetic */ CommunityApplyMoviePresenter this$0;

    CommunityApplyMoviePresenter$showFilterView$1(CommunityApplyMoviePresenter communityApplyMoviePresenter) {
        this.this$0 = communityApplyMoviePresenter;
    }

    public void onCloseClick() {
        CommunityApplyMoviePresenter.access$getMRootView$p(this.this$0).dismissFilterView();
    }

    public void onFilterData(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        this.this$0.filterData(list);
    }
}
