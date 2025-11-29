package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.SavaPostq;
import com.seven.movie.search.mvp.contract.SearchCommitQContract.Model;
import com.seven.movie.search.mvp.contract.SearchCommitQContract.View;
import io.reactivex.ObservableTransformer;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0010R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchCommitQPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$Model;Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "objId", "", "init", "", "dataIntent", "Landroid/content/Intent;", "saveOrUpdate", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchCommitQPresenter extends HLWBasePresenter<Model, View> {
    private final Lazy communityModelService$delegate = LazyKt.lazy(SearchCommitQPresenter$communityModelService$2.INSTANCE);
    private int objId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    @Inject
    public SearchCommitQPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.OBJ_ID, 0);
        }
        this.objId = i;
    }

    public final void saveOrUpdate() {
        Object longVideoIds = ((View) this.mRootView).getLongVideoIds();
        Object sVideoIds = ((View) this.mRootView).getSVideoIds();
        if ((longVideoIds.isEmpty() ^ 1) == 0 || (sVideoIds.isEmpty() ^ 1) == 0) {
            if (longVideoIds.size() <= 4) {
                if (sVideoIds.size() <= 4) {
                    if (longVideoIds.isEmpty() && sVideoIds.isEmpty()) {
                        ((View) this.mRootView).showMessage("最少要选择一部影片");
                        return;
                    }
                    SavaPostq savaPostq = new SavaPostq();
                    if ((longVideoIds.isEmpty() ^ 1) != 0) {
                        savaPostq.setAppendixType(2);
                        savaPostq.setIds(longVideoIds);
                    }
                    if ((sVideoIds.isEmpty() ^ 1) != 0) {
                        savaPostq.setAppendixType(3);
                        savaPostq.setIds(sVideoIds);
                    }
                    savaPostq.setCommentType(10);
                    savaPostq.setObjId(Integer.valueOf(this.objId));
                    CommunityModelService communityModelService = getCommunityModelService();
                    ObservableTransformer composeHasLoading = composeHasLoading(this.mRootView);
                    Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
                    communityModelService.saveOrUpdate(composeHasLoading, new SearchCommitQPresenter$saveOrUpdate$2(this), savaPostq);
                    return;
                }
            }
            ((View) this.mRootView).showMessage("最多选择4部影片");
            return;
        }
        ((View) this.mRootView).showMessage("长、短视频需分开回答");
    }
}
