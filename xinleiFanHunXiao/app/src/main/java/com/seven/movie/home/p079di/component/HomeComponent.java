package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.HomeContract;
import com.seven.movie.home.mvp.p080ui.fragment.HomeFragment;
import com.seven.movie.home.p079di.module.HomeModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {HomeModule.class})
/* renamed from: com.seven.movie.home.di.component.HomeComponent */
/* loaded from: classes11.dex */
public interface HomeComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.HomeComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        HomeComponent build();

        @BindsInstance
        Builder view(HomeContract.View view);
    }

    void inject(HomeFragment homeFragment);
}
