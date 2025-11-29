package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.CommentErrorData;
import com.seven.movie.commonservice.content.bean.SavaPostq;
import com.seven.movie.search.mvp.contract.SearchCommitQContract;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0010R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchCommitQPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$Model;Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "objId", "", "init", "", "dataIntent", "Landroid/content/Intent;", "saveOrUpdate", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class SearchCommitQPresenter extends HLWBasePresenter<SearchCommitQContract.Model, SearchCommitQContract.View> {
    private final Lazy communityModelService$delegate;
    private int objId;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    public static final /* synthetic */ SearchCommitQContract.View access$getMRootView$p(SearchCommitQPresenter searchCommitQPresenter) {
        return (SearchCommitQContract.View) searchCommitQPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchCommitQPresenter(@NotNull SearchCommitQContract.Model model, @NotNull SearchCommitQContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(SearchCommitQPresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.OBJ_ID, 0);
        }
        this.objId = i;
    }

    public final void saveOrUpdate() {
        List<Integer> longVideoIds = ((SearchCommitQContract.View) this.mRootView).getLongVideoIds();
        List<Integer> sVideoIds = ((SearchCommitQContract.View) this.mRootView).getSVideoIds();
        if ((!longVideoIds.isEmpty()) && (!sVideoIds.isEmpty())) {
            ((SearchCommitQContract.View) this.mRootView).showMessage("长、短视频需分开回答");
        } else if (longVideoIds.size() > 4 || sVideoIds.size() > 4) {
            ((SearchCommitQContract.View) this.mRootView).showMessage("最多选择4部影片");
        } else if (!longVideoIds.isEmpty() || !sVideoIds.isEmpty()) {
            SavaPostq savaPostq = new SavaPostq();
            if (!longVideoIds.isEmpty()) {
                savaPostq.setAppendixType(2);
                savaPostq.setIds(longVideoIds);
            }
            if (!sVideoIds.isEmpty()) {
                savaPostq.setAppendixType(3);
                savaPostq.setIds(sVideoIds);
            }
            savaPostq.setCommentType(10);
            savaPostq.setObjId(Integer.valueOf(this.objId));
            CommunityModelService communityModelService = getCommunityModelService();
            ObservableTransformer<BaseRep<CommentErrorData>, BaseRep<CommentErrorData>> composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.saveOrUpdate(composeHasLoading, new NetModelCallback<CommentErrorData>() { // from class: com.seven.movie.search.mvp.presenter.SearchCommitQPresenter$saveOrUpdate$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable CommentErrorData commentErrorData) {
                    if (commentErrorData == null) {
                        SearchCommitQPresenter.access$getMRootView$p(SearchCommitQPresenter.this).showMessage("提交成功");
                        EventBus.getDefault().post(true, EventBusHub.REFRESH_APPLY_MOVIE_COMMENT_DATA);
                        SearchCommitQPresenter.access$getMRootView$p(SearchCommitQPresenter.this).killMyself();
                        return;
                    }
                    ApplyMovieCommitData.INSTANCE.saveErrorIds(commentErrorData.getErrorIdList());
                    EventBus.getDefault().post(true, EventBusHub.REFRESH_ERROR_ID_DATA);
                    SearchCommitQPresenter.access$getMRootView$p(SearchCommitQPresenter.this).showMessage("您选择的影片已经有用户推了，请重新选择");
                }
            }, savaPostq);
        } else {
            ((SearchCommitQContract.View) this.mRootView).showMessage("最少要选择一部影片");
        }
    }
}
