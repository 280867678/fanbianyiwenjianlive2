package com.seven.movie.search.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.CommentErrorData;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/search/mvp/presenter/SearchCommitQPresenter$saveOrUpdate$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/content/bean/CommentErrorData;", "onFail", "", "code", "", "onSuccess", "data", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchCommitQPresenter$saveOrUpdate$2 implements NetModelCallback<CommentErrorData> {
    final /* synthetic */ SearchCommitQPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    SearchCommitQPresenter$saveOrUpdate$2(SearchCommitQPresenter searchCommitQPresenter) {
        this.this$0 = searchCommitQPresenter;
    }

    public void onSuccess(@Nullable CommentErrorData commentErrorData) {
        Boolean valueOf = Boolean.valueOf(true);
        if (commentErrorData == null) {
            SearchCommitQPresenter.access$getMRootView$p(this.this$0).showMessage("提交成功");
            EventBus.getDefault().post(valueOf, EventBusHub.REFRESH_APPLY_MOVIE_COMMENT_DATA);
            SearchCommitQPresenter.access$getMRootView$p(this.this$0).killMyself();
            return;
        }
        ApplyMovieCommitData.INSTANCE.saveErrorIds(commentErrorData.getErrorIdList());
        EventBus.getDefault().post(valueOf, EventBusHub.REFRESH_ERROR_ID_DATA);
        SearchCommitQPresenter.access$getMRootView$p(this.this$0).showMessage("您选择的影片已经有用户推了，请重新选择");
    }
}
