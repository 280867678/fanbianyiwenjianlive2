package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPreviewPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;)V", "initParameter", "", "dataBundle", "Landroid/content/Intent;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class CommunityPreviewPresenter extends HLWBasePresenter<CommunityPreviewContract.Model, CommunityPreviewContract.View> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityPreviewPresenter(@NotNull CommunityPreviewContract.Model model, @NotNull CommunityPreviewContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }
}
