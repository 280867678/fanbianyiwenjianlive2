package com.seven.movie.actress.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.di.module.ActressDetailModule;
import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.actress.mvp.ui.activity.ActressDetailActivity;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressDetailModule.class})
/* loaded from: classes7.dex */
public interface ActressDetailComponent {

    @Component.Builder
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressDetailComponent build();

        @BindsInstance
        Builder view(ActressDetailContract.View view);
    }

    void inject(ActressDetailActivity actressDetailActivity);
}
