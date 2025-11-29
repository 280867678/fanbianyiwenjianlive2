package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieEditPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditContract$View;)V", "init", "", "dataBundle", "Landroid/os/Bundle;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityApplyMovieEditPresenter extends HLWBasePresenter<CommunityApplyMovieEditContract$Model, CommunityApplyMovieEditContract$View> {
    @Inject
    public CommunityApplyMovieEditPresenter(@NotNull CommunityApplyMovieEditContract$Model communityApplyMovieEditContract$Model, @NotNull CommunityApplyMovieEditContract$View communityApplyMovieEditContract$View) {
        Intrinsics.checkNotNullParameter(communityApplyMovieEditContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityApplyMovieEditContract$View, "rootView");
        super(communityApplyMovieEditContract$Model, communityApplyMovieEditContract$View);
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        ((CommunityApplyMovieEditContract$View) this.mRootView).initView(bundle != null ? bundle.getInt("type") : null);
    }
}
