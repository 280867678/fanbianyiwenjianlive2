package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ModifyPayPasswordModule;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyPayPasswordModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface ModifyPayPasswordComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPayPasswordComponent build();

        @BindsInstance
        Builder view(ModifyPayPasswordContract.View view);
    }

    void inject(ModifyPayPasswordActivity modifyPayPasswordActivity);
}
