package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.SelectPayModule;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.ui.activity.SelectPayActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SelectPayModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface SelectPayComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SelectPayComponent build();

        @BindsInstance
        Builder view(SelectPayContract.View view);
    }

    void inject(SelectPayActivity selectPayActivity);
}
