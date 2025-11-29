package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.player.di.module.DetailPlayerModule;
import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import com.seven.movie.player.mvp.ui.activity.DetailPlayerActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {DetailPlayerModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface DetailPlayerComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DetailPlayerComponent build();

        @BindsInstance
        Builder view(DetailPlayerContract.View view);
    }

    void inject(DetailPlayerActivity detailPlayerActivity);
}
