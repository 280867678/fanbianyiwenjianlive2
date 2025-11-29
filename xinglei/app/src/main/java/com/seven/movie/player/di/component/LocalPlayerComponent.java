package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.LocalPlayerModule;
import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import com.seven.movie.player.mvp.ui.activity.LocalPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LocalPlayerModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface LocalPlayerComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LocalPlayerComponent build();

        @BindsInstance
        Builder view(LocalPlayerContract.View view);
    }

    void inject(LocalPlayerActivity localPlayerActivity);
}
