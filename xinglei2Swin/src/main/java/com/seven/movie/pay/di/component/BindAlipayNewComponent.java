package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.pay.di.module.BindAlipayNewModule;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;
import com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {BindAlipayNewModule.class})
@FragmentScope
public interface BindAlipayNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        BindAlipayNewComponent build();

        @BindsInstance
        Builder view(View view);
    }

    void inject(BindAlipayNewFragment bindAlipayNewFragment);
}
