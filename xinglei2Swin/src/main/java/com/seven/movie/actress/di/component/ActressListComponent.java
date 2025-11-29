package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressListModule;
import com.seven.movie.actress.mvp.contract.ActressListContract$View;
import com.seven.movie.actress.mvp.ui.fragment.ActressListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ActressListModule.class})
@FragmentScope
public interface ActressListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressListComponent build();

        @BindsInstance
        Builder view(ActressListContract$View actressListContract$View);
    }

    void inject(ActressListFragment actressListFragment);
}
