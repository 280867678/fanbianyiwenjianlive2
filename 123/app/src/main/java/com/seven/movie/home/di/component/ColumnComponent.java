package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.ColumnModule;
import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.ui.fragment.ColumnFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ColumnModule.class})
/* loaded from: classes11.dex */
public interface ColumnComponent {

    @Component.Builder
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnComponent build();

        @BindsInstance
        Builder view(ColumnContract.View view);
    }

    void inject(ColumnFragment columnFragment);
}
