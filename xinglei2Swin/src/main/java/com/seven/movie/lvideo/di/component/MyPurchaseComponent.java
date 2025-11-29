package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyPurchaseModule;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.MyPurchaseFragment;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {MyPurchaseModule.class})
public interface MyPurchaseComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyPurchaseComponent build();

        @BindsInstance
        Builder view(MyPurchaseContract$View myPurchaseContract$View);
    }

    void inject(MyPurchaseFragment myPurchaseFragment);
}
