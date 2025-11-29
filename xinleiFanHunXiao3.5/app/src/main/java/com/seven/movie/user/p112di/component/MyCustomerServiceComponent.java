package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.user.mvp.p113ui.fragment.MyCustomerServiceFragment;
import com.seven.movie.user.p112di.module.MyCustomerServiceModule;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {MyCustomerServiceModule.class})
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/user/di/component/MyCustomerServiceComponent;", "", "inject", "", "fragment", "Lcom/seven/movie/user/mvp/ui/fragment/MyCustomerServiceFragment;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.di.component.MyCustomerServiceComponent */
/* loaded from: classes6.dex */
public interface MyCustomerServiceComponent {
    void inject(@NotNull MyCustomerServiceFragment myCustomerServiceFragment);
}
