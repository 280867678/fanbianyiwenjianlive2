package com.seven.movie.community.p072di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieEditItemFragment;
import com.seven.movie.community.p072di.module.CommunityApplyMovieEditItemModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {CommunityApplyMovieEditItemModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/di/component/CommunityApplyMovieEditItemComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieEditItemFragment;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.di.component.CommunityApplyMovieEditItemComponent */
/* loaded from: classes11.dex */
public interface CommunityApplyMovieEditItemComponent {
    void inject(@NotNull CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment);
}
