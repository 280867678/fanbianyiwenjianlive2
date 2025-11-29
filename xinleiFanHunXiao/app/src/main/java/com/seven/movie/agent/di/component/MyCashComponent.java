package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.MyCashModule;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.ui.fragment.MyCashFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyCashModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface MyCashComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCashComponent build();

        @BindsInstance
        Builder view(MyCashContract.View view);
    }

    void inject(MyCashFragment myCashFragment);
}
