package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.rep.RefreshBestMovieData;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/community/mvp/presenter/FushMoviePresenter$askVideoOver$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FushMoviePresenter$askVideoOver$1 implements NetModelCallback<String> {
    final /* synthetic */ IntRef $id;
    final /* synthetic */ FushMoviePresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    FushMoviePresenter$askVideoOver$1(FushMoviePresenter fushMoviePresenter, IntRef intRef) {
        this.this$0 = fushMoviePresenter;
        this.$id = intRef;
    }

    public void onSuccess(@Nullable String str) {
        str = this.this$0.communityApplyMovieAdapter;
        if (str != null) {
            str.setBestId(this.$id.element);
        }
        str = this.this$0.communityApplyMovieAdapter;
        if (str != null) {
            str.notifyDataSetChanged();
        }
        str = new RefreshBestMovieData();
        str.setBestId(Integer.valueOf(this.$id.element));
        str.setPosition(this.this$0.position);
        EventBus.getDefault().post(str, EventBusHub.REFRESH_BEST_MOVIE_ID);
    }
}
