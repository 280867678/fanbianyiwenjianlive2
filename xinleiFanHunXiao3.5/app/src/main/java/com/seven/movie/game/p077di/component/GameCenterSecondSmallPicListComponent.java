package com.seven.movie.game.p077di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.game.mvp.p078ui.fragment.GameCenterSecondSmallPicListFragment;
import com.seven.movie.game.p077di.module.GameCenterSecondSmallPicListModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterSecondSmallPicListModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/game/di/component/GameCenterSecondSmallPicListComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/game/mvp/ui/fragment/GameCenterSecondSmallPicListFragment;", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.game.di.component.GameCenterSecondSmallPicListComponent */
/* loaded from: classes12.dex */
public interface GameCenterSecondSmallPicListComponent {
    void inject(@NotNull GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment);
}
