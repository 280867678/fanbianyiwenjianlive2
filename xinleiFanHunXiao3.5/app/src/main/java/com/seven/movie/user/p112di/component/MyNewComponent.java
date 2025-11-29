package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.p113ui.fragment.MyNewFragment;
import com.seven.movie.user.p112di.module.MyNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyNewModule.class})
/* renamed from: com.seven.movie.user.di.component.MyNewComponent */
/* loaded from: classes6.dex */
public interface MyNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.user.di.component.MyNewComponent$Builder */
    /* loaded from: classes6.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        MyNewComponent build();

        @BindsInstance
        Builder view(MyNewContract.View view);
    }

    void inject(MyNewFragment myNewFragment);
}
