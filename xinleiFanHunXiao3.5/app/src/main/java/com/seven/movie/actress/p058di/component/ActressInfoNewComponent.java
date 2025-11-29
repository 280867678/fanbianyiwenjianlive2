package com.seven.movie.actress.p058di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.p059ui.fragment.ActressInfoNewFragment;
import com.seven.movie.actress.p058di.module.ActressInfoNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {ActressInfoNewModule.class})
/* renamed from: com.seven.movie.actress.di.component.ActressInfoNewComponent */
/* loaded from: classes8.dex */
public interface ActressInfoNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.actress.di.component.ActressInfoNewComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        ActressInfoNewComponent build();

        @BindsInstance
        Builder view(ActressInfoNewContract.View view);
    }

    void inject(ActressInfoNewFragment actressInfoNewFragment);
}
