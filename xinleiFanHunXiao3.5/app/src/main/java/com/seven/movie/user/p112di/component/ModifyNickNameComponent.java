package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.p113ui.activity.ModifyNickNameActivity;
import com.seven.movie.user.p112di.module.ModifyNickNameModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ModifyNickNameModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.ModifyNickNameComponent */
/* loaded from: classes6.dex */
public interface ModifyNickNameComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.ModifyNickNameComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyNickNameComponent build();

        @BindsInstance
        Builder view(ModifyNickNameContract.View view);
    }

    void inject(ModifyNickNameActivity modifyNickNameActivity);
}
