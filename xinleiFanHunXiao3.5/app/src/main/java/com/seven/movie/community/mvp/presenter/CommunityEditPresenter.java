package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.community.mvp.contract.CommunityEditContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityEditPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityEditContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;)V", "currentPosition", "", "isShortVideo", "", "init", "dataBundle", "Landroid/os/Bundle;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class CommunityEditPresenter extends HLWBasePresenter<CommunityEditContract.Model, CommunityEditContract.View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityEditPresenter(@NotNull CommunityEditContract.Model model, @NotNull CommunityEditContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("position")) : null;
        ((CommunityEditContract.View) this.mRootView).initView(valueOf != null ? valueOf.intValue() : 0);
    }

    @Subscriber(tag = EventBusHub.JUMP_TO_REVIEW)
    public final void currentPosition(boolean z) {
        ((CommunityEditContract.View) this.mRootView).showReviewPosition();
    }
}
