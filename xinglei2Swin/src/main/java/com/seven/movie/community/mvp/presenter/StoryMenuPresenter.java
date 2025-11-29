package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.StoryMenuContract$Model;
import com.seven.movie.community.mvp.contract.StoryMenuContract$View;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.model.entity.req.QueryNextReq;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/StoryMenuPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/StoryMenuContract$Model;", "Lcom/seven/movie/community/mvp/contract/StoryMenuContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/StoryMenuContract$Model;Lcom/seven/movie/community/mvp/contract/StoryMenuContract$View;)V", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "getPostsMenuRep", "()Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "setPostsMenuRep", "(Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;)V", "checkRequest", "", "sort", "dataBundle", "Landroid/content/Intent;", "initParameter", "", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class StoryMenuPresenter extends HLWBasePresenter<StoryMenuContract$Model, StoryMenuContract$View> {
    public static final StoryMenuPresenter$Companion Companion = new StoryMenuPresenter$Companion(null);
    @NotNull
    public static final String DATA = "story_menu_data";
    @NotNull
    public static final String DATA_REQUEST = "story_menu_request_data";
    @Nullable
    private PostsMenuRep postsMenuRep;

    @Inject
    public StoryMenuPresenter(@NotNull StoryMenuContract$Model storyMenuContract$Model, @NotNull StoryMenuContract$View storyMenuContract$View) {
        Intrinsics.checkNotNullParameter(storyMenuContract$Model, "model");
        Intrinsics.checkNotNullParameter(storyMenuContract$View, "rootView");
        super(storyMenuContract$Model, storyMenuContract$View);
    }

    @Nullable
    public final PostsMenuRep getPostsMenuRep() {
        return this.postsMenuRep;
    }

    public final void setPostsMenuRep(@Nullable PostsMenuRep postsMenuRep) {
        this.postsMenuRep = postsMenuRep;
    }

    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        this.postsMenuRep = (PostsMenuRep) intent.getParcelableExtra(DATA);
        PostsMenuRep postsMenuRep = this.postsMenuRep;
        if (postsMenuRep != null) {
            intent.putExtra(DATA_REQUEST, new QueryNextReq(postsMenuRep.getId(), 0, 0));
            ((StoryMenuContract$View) this.mRootView).startRequest();
        }
    }

    public final boolean checkRequest(boolean z, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        PostsMenuRep postsMenuRep = this.postsMenuRep;
        if (postsMenuRep == null) {
            return false;
        }
        intent.putExtra(DATA_REQUEST, new QueryNextReq(postsMenuRep.getId(), 0, z ^ true));
        ((StoryMenuContract$View) this.mRootView).refreshRequest();
        return true;
    }
}
