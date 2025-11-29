package com.seven.movie.smallweb.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.smallweb.di.module.SmallWebModule;
import com.seven.movie.smallweb.mvp.contract.SmallWebContract;
import com.seven.movie.smallweb.mvp.ui.activity.SmallWebActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SmallWebModule.class})
@ActivityScope
/* loaded from: classes3.dex */
public interface SmallWebComponent {

    @Component.Builder
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        SmallWebComponent build();

        @BindsInstance
        Builder view(SmallWebContract.View view);
    }

    void inject(SmallWebActivity smallWebActivity);
}
