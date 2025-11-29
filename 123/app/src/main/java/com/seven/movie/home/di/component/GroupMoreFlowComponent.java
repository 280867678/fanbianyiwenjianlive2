package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.home.di.module.GroupMoreFlowModule;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import com.seven.movie.home.mvp.ui.fragment.GroupMoreFlowFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GroupMoreFlowModule.class})
/* loaded from: classes11.dex */
public interface GroupMoreFlowComponent {

    @Component.Builder
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GroupMoreFlowComponent build();

        @BindsInstance
        Builder view(GroupMoreFlowContract.View view);
    }

    void inject(GroupMoreFlowFragment groupMoreFlowFragment);
}
