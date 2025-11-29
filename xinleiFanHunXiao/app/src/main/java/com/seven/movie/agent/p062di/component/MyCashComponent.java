package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.p063ui.fragment.MyCashFragment;
import com.seven.movie.agent.p062di.module.MyCashModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyCashModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.MyCashComponent */
/* loaded from: classes8.dex */
public interface MyCashComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.MyCashComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCashComponent build();

        @BindsInstance
        Builder view(MyCashContract.View view);
    }

    void inject(MyCashFragment myCashFragment);
}
