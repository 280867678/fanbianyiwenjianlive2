package com.seven.movie.svideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.svideo.di.module.SVideoSearchFilterModule;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {SVideoSearchFilterModule.class})
/* loaded from: classes4.dex */
public interface SVideoSearchFilterComponent {

    @Component.Builder
    /* loaded from: classes4.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SVideoSearchFilterComponent build();

        @BindsInstance
        Builder view(SVideoSearchFilterContract.View view);
    }

    void inject(SVideoSearchFilterFragment sVideoSearchFilterFragment);
}
