package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.LongVideoDetailPlayerModule;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract.View;
import com.seven.movie.player.mvp.ui.activity.LongVideoDetailPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {LongVideoDetailPlayerModule.class})
public interface LongVideoDetailPlayerComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoDetailPlayerComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity);
}
