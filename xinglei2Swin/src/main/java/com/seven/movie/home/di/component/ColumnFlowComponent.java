package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.home.di.module.ColumnFlowModule;
import com.seven.movie.home.mvp.contract.ColumnFlowContract$View;
import com.seven.movie.home.mvp.ui.fragment.ColumnFlowFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ColumnFlowModule.class})
public interface ColumnFlowComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ColumnFlowComponent build();

        @BindsInstance
        Builder view(ColumnFlowContract$View columnFlowContract$View);
    }

    void inject(ColumnFlowFragment columnFlowFragment);
}
