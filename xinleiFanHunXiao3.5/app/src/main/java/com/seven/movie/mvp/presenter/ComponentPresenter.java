package com.seven.movie.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.mvp.contract.ComponentContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0014¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/mvp/presenter/ComponentPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/mvp/contract/ComponentContract$Model;", "Lcom/seven/movie/mvp/contract/ComponentContract$View;", "model", "rootView", "(Lcom/seven/movie/mvp/contract/ComponentContract$Model;Lcom/seven/movie/mvp/contract/ComponentContract$View;)V", "backActivity", "", "msg", "", "initParameter", "dataBundle", "Landroid/content/Intent;", "hlw_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class ComponentPresenter extends HLWBasePresenter<ComponentContract.Model, ComponentContract.View> {
    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ComponentPresenter(@NotNull ComponentContract.Model model, @NotNull ComponentContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Subscriber(tag = EventBusHub.PLAYER_CONTAINER.BACK_ACTIVITY)
    public final void backActivity(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        ((ComponentContract.View) mRootView).getHActivity().onBackPressed();
    }
}
