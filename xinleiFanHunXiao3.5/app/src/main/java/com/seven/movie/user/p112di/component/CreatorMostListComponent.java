package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.CreatorMostListActivity;
import com.seven.movie.user.p112di.module.CreatorMostListModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Component(dependencies = {AppComponent.class}, modules = {CreatorMostListModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/user/di/component/CreatorMostListComponent;", "", "inject", "", "activity", "Lcom/seven/movie/user/mvp/ui/activity/CreatorMostListActivity;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.CreatorMostListComponent */
/* loaded from: classes6.dex */
public interface CreatorMostListComponent {
    void inject(@NotNull CreatorMostListActivity creatorMostListActivity);
}
