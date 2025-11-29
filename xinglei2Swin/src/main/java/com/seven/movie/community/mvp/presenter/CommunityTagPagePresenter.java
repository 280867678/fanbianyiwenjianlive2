package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bB\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\f"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityTagPagePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityTagPageContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityTagPageContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityTagPageContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityTagPageContract$View;)V", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityTagPagePresenter extends HLWBasePresenter<CommunityTagPageContract$Model, CommunityTagPageContract$View> {
    public static final CommunityTagPagePresenter$Companion Companion = new CommunityTagPagePresenter$Companion(null);
    @NotNull
    public static final String TAG_ID = "tag_id";
    @NotNull
    public static final String TAG_TYPE = "tag_type";

    protected void initParameter(@Nullable Bundle bundle) {
    }

    @Inject
    public CommunityTagPagePresenter(@NotNull CommunityTagPageContract$Model communityTagPageContract$Model, @NotNull CommunityTagPageContract$View communityTagPageContract$View) {
        Intrinsics.checkNotNullParameter(communityTagPageContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityTagPageContract$View, "rootView");
        super(communityTagPageContract$Model, communityTagPageContract$View);
    }
}
