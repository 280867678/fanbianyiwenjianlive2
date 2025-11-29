package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoModule.class})
/* loaded from: classes13.dex */
public interface LVideoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoComponent build();

        @BindsInstance
        Builder view(LVideoContract.View view);
    }

    void inject(LVideoFragment lVideoFragment);
}
