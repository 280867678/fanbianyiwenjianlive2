package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.p093ui.fragment.UpLongVideoFragment;
import com.seven.movie.lvideo.p092di.module.UpLongVideoModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UpLongVideoModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/lvideo/di/component/UpLongVideoComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/lvideo/mvp/ui/fragment/UpLongVideoFragment;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.di.component.UpLongVideoComponent */
/* loaded from: classes14.dex */
public interface UpLongVideoComponent {
    void inject(@NotNull UpLongVideoFragment upLongVideoFragment);
}
