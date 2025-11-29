package com.seven.movie.pay.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.di.module.SVipBuyModule;
import com.seven.movie.pay.mvp.ui.fragment.SVipBuyFragment;
import dagger.Component;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Component(dependencies = {AppComponent.class}, modules = {SVipBuyModule.class})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/pay/di/component/SVipBuyComponent;", "", "inject", "", "activity", "Lcom/seven/movie/pay/mvp/ui/fragment/SVipBuyFragment;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes2.dex */
public interface SVipBuyComponent {
    void inject(@NotNull SVipBuyFragment sVipBuyFragment);
}
