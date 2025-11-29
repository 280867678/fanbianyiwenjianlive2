package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LongVideoModule;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LongVideoModule.class})
/* loaded from: classes13.dex */
public interface LongVideoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoComponent build();

        @BindsInstance
        Builder view(LongVideoContract.View view);
    }

    void inject(LongVideoFragment longVideoFragment);
}
