package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.BindAlipayNewModule;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {BindAlipayNewModule.class})
/* loaded from: classes2.dex */
public interface BindAlipayNewComponent {

    @Component.Builder
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindAlipayNewComponent build();

        @BindsInstance
        Builder view(BindAlipayNewContract.View view);
    }

    void inject(BindAlipayNewFragment bindAlipayNewFragment);
}
