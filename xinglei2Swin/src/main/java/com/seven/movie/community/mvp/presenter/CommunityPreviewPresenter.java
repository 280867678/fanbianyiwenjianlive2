package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$Model;
import com.seven.movie.community.mvp.contract.CommunityPreviewContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPreviewPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityPreviewContract$View;)V", "initParameter", "", "dataBundle", "Landroid/content/Intent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPreviewPresenter extends HLWBasePresenter<CommunityPreviewContract$Model, CommunityPreviewContract$View> {
    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
    }

    @Inject
    public CommunityPreviewPresenter(@NotNull CommunityPreviewContract$Model communityPreviewContract$Model, @NotNull CommunityPreviewContract$View communityPreviewContract$View) {
        Intrinsics.checkNotNullParameter(communityPreviewContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityPreviewContract$View, "rootView");
        super(communityPreviewContract$Model, communityPreviewContract$View);
    }
}
