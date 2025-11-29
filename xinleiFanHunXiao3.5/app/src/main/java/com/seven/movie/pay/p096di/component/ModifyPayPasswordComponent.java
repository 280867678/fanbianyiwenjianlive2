package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPayPasswordActivity;
import com.seven.movie.pay.p096di.module.ModifyPayPasswordModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyPayPasswordModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.ModifyPayPasswordComponent */
/* loaded from: classes2.dex */
public interface ModifyPayPasswordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.ModifyPayPasswordComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPayPasswordComponent build();

        @BindsInstance
        Builder view(ModifyPayPasswordContract.View view);
    }

    void inject(ModifyPayPasswordActivity modifyPayPasswordActivity);
}
