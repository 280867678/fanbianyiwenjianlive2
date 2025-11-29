package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyPurchaseFragment;
import com.seven.movie.lvideo.p092di.module.MyPurchaseModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MyPurchaseModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.MyPurchaseComponent */
/* loaded from: classes14.dex */
public interface MyPurchaseComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.MyPurchaseComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyPurchaseComponent build();

        @BindsInstance
        Builder view(MyPurchaseContract.View view);
    }

    void inject(MyPurchaseFragment myPurchaseFragment);
}
