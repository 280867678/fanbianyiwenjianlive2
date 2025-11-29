package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$Model;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityQueryPostsPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;)V", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "refreshData", "msg", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityQueryPostsPresenter extends HLWBasePresenter<CommunityQueryPostsContract$Model, CommunityQueryPostsContract$View> {
    protected void initParameter(@Nullable Bundle bundle) {
    }

    @Inject
    public CommunityQueryPostsPresenter(@NotNull CommunityQueryPostsContract$Model communityQueryPostsContract$Model, @NotNull CommunityQueryPostsContract$View communityQueryPostsContract$View) {
        Intrinsics.checkNotNullParameter(communityQueryPostsContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityQueryPostsContract$View, "rootView");
        super(communityQueryPostsContract$Model, communityQueryPostsContract$View);
    }

    @Subscriber(tag = "community_like_remove")
    public final void refreshData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        CommunityQueryPostsContract$View communityQueryPostsContract$View = (CommunityQueryPostsContract$View) this.mRootView;
        if (communityQueryPostsContract$View != null) {
            communityQueryPostsContract$View.refreshData();
        }
    }
}
