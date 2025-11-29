package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.DetailPlayerModule;
import com.seven.movie.player.mvp.contract.DetailPlayerContract.View;
import com.seven.movie.player.mvp.ui.activity.DetailPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {DetailPlayerModule.class})
public interface DetailPlayerComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DetailPlayerComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(DetailPlayerActivity detailPlayerActivity);
}
