package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressInfoModule;
import com.seven.movie.actress.mvp.contract.ActressInfoContract$View;
import com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ActressInfoModule.class})
@FragmentScope
public interface ActressInfoComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoComponent build();

        @BindsInstance
        Builder view(ActressInfoContract$View actressInfoContract$View);
    }

    void inject(ActressInfoFragment actressInfoFragment);
}
