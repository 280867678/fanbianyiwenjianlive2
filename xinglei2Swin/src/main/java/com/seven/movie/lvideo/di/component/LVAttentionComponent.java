package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVAttentionModule;
import com.seven.movie.lvideo.mvp.contract.LVAttentionContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LVAttentionFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVAttentionModule.class})
@FragmentScope
public interface LVAttentionComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVAttentionComponent build();

        @BindsInstance
        Builder view(LVAttentionContract$View lVAttentionContract$View);
    }

    void inject(LVAttentionFragment lVAttentionFragment);
}
