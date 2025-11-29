package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ModifyPasswordModule;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyPasswordModule.class})
@ActivityScope
/* loaded from: classes2.dex */
public interface ModifyPasswordComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPasswordComponent build();

        @BindsInstance
        Builder view(ModifyPasswordContract.View view);
    }

    void inject(ModifyPasswordActivity modifyPasswordActivity);
}
