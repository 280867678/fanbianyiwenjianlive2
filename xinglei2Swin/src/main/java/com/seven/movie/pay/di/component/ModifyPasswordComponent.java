package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.ModifyPasswordModule;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View;
import com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {ModifyPasswordModule.class})
public interface ModifyPasswordComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ModifyPasswordComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(ModifyPasswordActivity modifyPasswordActivity);
}
