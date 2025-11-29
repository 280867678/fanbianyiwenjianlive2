package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.GroupMoreFlowModule;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$View;
import com.seven.movie.home.mvp.ui.fragment.GroupMoreFlowFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GroupMoreFlowModule.class})
@FragmentScope
public interface GroupMoreFlowComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GroupMoreFlowComponent build();

        @BindsInstance
        Builder view(GroupMoreFlowContract$View groupMoreFlowContract$View);
    }

    void inject(GroupMoreFlowFragment groupMoreFlowFragment);
}
