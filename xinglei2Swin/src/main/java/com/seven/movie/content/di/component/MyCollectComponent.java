package com.seven.movie.content.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.content.di.module.MyCollectModule;
import com.seven.movie.content.mvp.contract.MyCollectContract$View;
import com.seven.movie.content.mvp.ui.fragment.MyCollectFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyCollectModule.class})
@FragmentScope
public interface MyCollectComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCollectComponent build();

        @BindsInstance
        Builder view(MyCollectContract$View myCollectContract$View);
    }

    void inject(MyCollectFragment myCollectFragment);
}
