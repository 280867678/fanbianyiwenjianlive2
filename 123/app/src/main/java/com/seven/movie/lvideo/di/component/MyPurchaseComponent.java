package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.MyPurchaseModule;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.ui.fragment.MyPurchaseFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyPurchaseModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface MyPurchaseComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyPurchaseComponent build();

        @BindsInstance
        Builder view(MyPurchaseContract.View view);
    }

    void inject(MyPurchaseFragment myPurchaseFragment);
}
