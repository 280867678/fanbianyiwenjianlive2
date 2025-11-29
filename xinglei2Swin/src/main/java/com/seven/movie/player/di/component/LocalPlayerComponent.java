package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.LocalPlayerModule;
import com.seven.movie.player.mvp.contract.LocalPlayerContract$View;
import com.seven.movie.player.mvp.ui.activity.LocalPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {LocalPlayerModule.class})
public interface LocalPlayerComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LocalPlayerComponent build();

        @BindsInstance
        Builder view(LocalPlayerContract$View localPlayerContract$View);
    }

    void inject(LocalPlayerActivity localPlayerActivity);
}
