package com.seven.movie.content.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.content.di.module.MyCollectModule;
import com.seven.movie.content.mvp.contract.MyCollectContract;
import com.seven.movie.content.mvp.ui.fragment.MyCollectFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyCollectModule.class})
/* loaded from: classes10.dex */
public interface MyCollectComponent {

    @Component.Builder
    /* loaded from: classes10.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyCollectComponent build();

        @BindsInstance
        Builder view(MyCollectContract.View view);
    }

    void inject(MyCollectFragment myCollectFragment);
}
