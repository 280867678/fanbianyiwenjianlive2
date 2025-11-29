package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.p093ui.activity.SelectPicActivity;
import com.seven.movie.lvideo.p092di.module.SelectPicModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Component(dependencies = {AppComponent.class}, modules = {SelectPicModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/lvideo/di/component/SelectPicComponent;", "", "inject", "", "activity", "Lcom/seven/movie/lvideo/mvp/ui/activity/SelectPicActivity;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.SelectPicComponent */
/* loaded from: classes14.dex */
public interface SelectPicComponent {
    void inject(@NotNull SelectPicActivity selectPicActivity);
}
