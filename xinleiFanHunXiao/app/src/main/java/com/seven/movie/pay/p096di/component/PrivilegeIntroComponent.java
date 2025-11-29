package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.p097ui.activity.PrivilegeIntroActivity;
import com.seven.movie.pay.p096di.module.PrivilegeIntroModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {PrivilegeIntroModule.class})
@ActivityScope
/* renamed from: com.seven.movie.pay.di.component.PrivilegeIntroComponent */
/* loaded from: classes2.dex */
public interface PrivilegeIntroComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.PrivilegeIntroComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        PrivilegeIntroComponent build();

        @BindsInstance
        Builder view(PrivilegeIntroContract.View view);
    }

    void inject(PrivilegeIntroActivity privilegeIntroActivity);
}
