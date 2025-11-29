package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.community.mvp.contract.StoryMenuContract;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.model.entity.req.QueryNextReq;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/StoryMenuPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/StoryMenuContract$Model;", "Lcom/seven/movie/community/mvp/contract/StoryMenuContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/StoryMenuContract$Model;Lcom/seven/movie/community/mvp/contract/StoryMenuContract$View;)V", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "getPostsMenuRep", "()Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "setPostsMenuRep", "(Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;)V", "checkRequest", "", "sort", "dataBundle", "Landroid/content/Intent;", "initParameter", "", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class StoryMenuPresenter extends HLWBasePresenter<StoryMenuContract.Model, StoryMenuContract.View> {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String DATA = "story_menu_data";
    @NotNull
    public static final String DATA_REQUEST = "story_menu_request_data";
    @Nullable
    private PostsMenuRep postsMenuRep;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public StoryMenuPresenter(@NotNull StoryMenuContract.Model model, @NotNull StoryMenuContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final PostsMenuRep getPostsMenuRep() {
        return this.postsMenuRep;
    }

    public final void setPostsMenuRep(@Nullable PostsMenuRep postsMenuRep) {
        this.postsMenuRep = postsMenuRep;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/StoryMenuPresenter$Companion;", "", "()V", ApiConstant.DATA, "", "DATA_REQUEST", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.postsMenuRep = (PostsMenuRep) dataBundle.getParcelableExtra(DATA);
        PostsMenuRep postsMenuRep = this.postsMenuRep;
        if (postsMenuRep != null) {
            dataBundle.putExtra(DATA_REQUEST, new QueryNextReq(postsMenuRep.getId(), 0, 0));
            ((StoryMenuContract.View) this.mRootView).startRequest();
        }
    }

    public final boolean checkRequest(boolean z, @NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        PostsMenuRep postsMenuRep = this.postsMenuRep;
        if (postsMenuRep == null) {
            return false;
        }
        dataBundle.putExtra(DATA_REQUEST, new QueryNextReq(postsMenuRep.getId(), 0, !z ? 1 : 0));
        ((StoryMenuContract.View) this.mRootView).refreshRequest();
        return true;
    }
}
