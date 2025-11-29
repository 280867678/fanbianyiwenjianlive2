package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.actress.mvp.p059ui.activity.ActressDetailActivity;
import com.seven.movie.actress.p058di.module.ActressDetailModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressDetailModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressDetailComponent */
/* loaded from: classes7.dex */
public interface ActressDetailComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.ActressDetailComponent$Builder */
    /* loaded from: classes7.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressDetailComponent build();

        @BindsInstance
        Builder view(ActressDetailContract.View view);
    }

    void inject(ActressDetailActivity actressDetailActivity);
}
