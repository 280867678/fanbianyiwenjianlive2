package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoColumnModule;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoColumnFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoColumnModule.class})
/* loaded from: classes4.dex */
public interface SVideoColumnComponent {

    @Component.Builder
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SVideoColumnComponent build();

        @BindsInstance
        Builder view(SVideoColumnContract.View view);
    }

    void inject(SVideoColumnFragment sVideoColumnFragment);
}
