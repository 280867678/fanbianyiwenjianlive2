package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.home.di.module.ColumnFlowModule;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import com.seven.movie.home.mvp.ui.fragment.ColumnFlowFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ColumnFlowModule.class})
@ActivityScope
/* loaded from: classes11.dex */
public interface ColumnFlowComponent {

    @Component.Builder
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnFlowComponent build();

        @BindsInstance
        Builder view(ColumnFlowContract.View view);
    }

    void inject(ColumnFlowFragment columnFlowFragment);
}
