package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.UpLongVideoModule;
import com.seven.movie.lvideo.mvp.ui.fragment.UpLongVideoFragment;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {UpLongVideoModule.class})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/lvideo/di/component/UpLongVideoComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/lvideo/mvp/ui/fragment/UpLongVideoFragment;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public interface UpLongVideoComponent {
    void inject(@NotNull UpLongVideoFragment upLongVideoFragment);
}
