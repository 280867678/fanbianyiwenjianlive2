package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.p097ui.fragment.BindAlipayNewFragment;
import com.seven.movie.pay.p096di.module.BindAlipayNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {BindAlipayNewModule.class})
/* renamed from: com.seven.movie.pay.di.component.BindAlipayNewComponent */
/* loaded from: classes2.dex */
public interface BindAlipayNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.BindAlipayNewComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindAlipayNewComponent build();

        @BindsInstance
        Builder view(BindAlipayNewContract.View view);
    }

    void inject(BindAlipayNewFragment bindAlipayNewFragment);
}
