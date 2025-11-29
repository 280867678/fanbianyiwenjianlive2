package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.LongVideoDetailPlayerModule;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import com.seven.movie.player.mvp.ui.activity.LongVideoDetailPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LongVideoDetailPlayerModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface LongVideoDetailPlayerComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoDetailPlayerComponent build();

        @BindsInstance
        Builder view(LongVideoDetailPlayerContract.View view);
    }

    void inject(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity);
}
