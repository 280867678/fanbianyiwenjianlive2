package com.seven.movie.player.p098di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment;
import com.seven.movie.player.p098di.module.HPlayerModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HPlayerModule.class})
/* renamed from: com.seven.movie.player.di.component.HPlayerComponent */
/* loaded from: classes3.dex */
public interface HPlayerComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.player.di.component.HPlayerComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HPlayerComponent build();

        @BindsInstance
        Builder view(HPlayerContract.View view);
    }

    void inject(HPlayerFragment hPlayerFragment);
}
