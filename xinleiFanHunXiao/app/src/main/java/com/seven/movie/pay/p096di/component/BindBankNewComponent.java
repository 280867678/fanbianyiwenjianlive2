package com.seven.movie.pay.p096di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.p097ui.fragment.BindBankNewFragment;
import com.seven.movie.pay.p096di.module.BindBankNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {BindBankNewModule.class})
/* renamed from: com.seven.movie.pay.di.component.BindBankNewComponent */
/* loaded from: classes2.dex */
public interface BindBankNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.pay.di.component.BindBankNewComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindBankNewComponent build();

        @BindsInstance
        Builder view(BindBankNewContract.View view);
    }

    void inject(BindBankNewFragment bindBankNewFragment);
}
