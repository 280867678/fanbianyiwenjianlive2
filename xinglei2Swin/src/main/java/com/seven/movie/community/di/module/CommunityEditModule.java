package com.seven.movie.community.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.community.mvp.contract.CommunityEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityEditContract$View;
import com.seven.movie.community.mvp.model.CommunityEditModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/community/di/module/CommunityEditModule;", "", "view", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;", "(Lcom/seven/movie/community/mvp/contract/CommunityEditContract$View;)V", "provideCommunityEditModel", "Lcom/seven/movie/community/mvp/contract/CommunityEditContract$Model;", "model", "Lcom/seven/movie/community/mvp/model/CommunityEditModel;", "provideCommunityEditView", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class CommunityEditModule {
    private final CommunityEditContract$View view;

    @NotNull
    @FragmentScope
    @Provides
    public final CommunityEditContract$Model provideCommunityEditModel(@NotNull CommunityEditModel communityEditModel) {
        Intrinsics.checkNotNullParameter(communityEditModel, "model");
        return communityEditModel;
    }

    public CommunityEditModule(@NotNull CommunityEditContract$View communityEditContract$View) {
        Intrinsics.checkNotNullParameter(communityEditContract$View, "view");
        this.view = communityEditContract$View;
    }

    @NotNull
    @FragmentScope
    @Provides
    public final CommunityEditContract$View provideCommunityEditView() {
        return this.view;
    }
}
