package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.SelectPayContract;
import com.seven.movie.pay.mvp.p097ui.activity.SelectPayActivity;
import com.seven.movie.pay.p096di.module.SelectPayModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SelectPayModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.SelectPayComponent */
/* loaded from: classes2.dex */
public interface SelectPayComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.SelectPayComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SelectPayComponent build();

        @BindsInstance
        Builder view(SelectPayContract.View view);
    }

    void inject(SelectPayActivity selectPayActivity);
}
