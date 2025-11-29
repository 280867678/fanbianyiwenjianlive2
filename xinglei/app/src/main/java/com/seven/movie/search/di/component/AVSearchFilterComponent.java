package com.seven.movie.search.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.search.di.module.AVSearchFilterModule;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.ui.fragment.AVSearchFilterFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {AVSearchFilterModule.class})
/* loaded from: classes3.dex */
public interface AVSearchFilterComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AVSearchFilterComponent build();

        @BindsInstance
        Builder view(AVSearchFilterContract.View view);
    }

    void inject(AVSearchFilterFragment aVSearchFilterFragment);
}
