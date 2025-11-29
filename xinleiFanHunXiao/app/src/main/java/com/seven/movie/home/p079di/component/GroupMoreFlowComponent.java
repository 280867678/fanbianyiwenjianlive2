package com.seven.movie.home.p079di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import com.seven.movie.home.mvp.p080ui.fragment.GroupMoreFlowFragment;
import com.seven.movie.home.p079di.module.GroupMoreFlowModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GroupMoreFlowModule.class})
/* renamed from: com.seven.movie.home.di.component.GroupMoreFlowComponent */
/* loaded from: classes11.dex */
public interface GroupMoreFlowComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.home.di.component.GroupMoreFlowComponent$Builder */
    /* loaded from: classes11.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GroupMoreFlowComponent build();

        @BindsInstance
        Builder view(GroupMoreFlowContract.View view);
    }

    void inject(GroupMoreFlowFragment groupMoreFlowFragment);
}
