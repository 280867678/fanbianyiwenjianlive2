package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPasswordActivity;
import com.seven.movie.pay.p096di.module.ModifyPasswordModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyPasswordModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.ModifyPasswordComponent */
/* loaded from: classes2.dex */
public interface ModifyPasswordComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.ModifyPasswordComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPasswordComponent build();

        @BindsInstance
        Builder view(ModifyPasswordContract.View view);
    }

    void inject(ModifyPasswordActivity modifyPasswordActivity);
}
