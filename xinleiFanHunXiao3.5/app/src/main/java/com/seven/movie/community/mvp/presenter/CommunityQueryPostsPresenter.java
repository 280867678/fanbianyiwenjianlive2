package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityQueryPostsPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityQueryPostsContract$View;)V", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "refreshData", "msg", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class CommunityQueryPostsPresenter extends HLWBasePresenter<CommunityQueryPostsContract.Model, CommunityQueryPostsContract.View> {
    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityQueryPostsPresenter(@NotNull CommunityQueryPostsContract.Model model, @NotNull CommunityQueryPostsContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Subscriber(tag = EventBusHub.Community.LIKE_REMOVE)
    public final void refreshData(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CommunityQueryPostsContract.View view = (CommunityQueryPostsContract.View) this.mRootView;
        if (view != null) {
            view.refreshData();
        }
    }
}
