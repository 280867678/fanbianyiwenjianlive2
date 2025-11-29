package com.seven.movie.player.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.player.di.module.HPlayerModule;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HPlayerModule.class})
/* loaded from: classes2.dex */
public interface HPlayerComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HPlayerComponent build();

        @BindsInstance
        Builder view(HPlayerContract.View view);
    }

    void inject(HPlayerFragment hPlayerFragment);
}
