package com.seven.movie.pay.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.pay.mvp.contract.LoufengPayContract.Model;
import com.seven.movie.pay.mvp.contract.LoufengPayContract.View;
import com.seven.movie.pay.mvp.model.LoufengPayModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/pay/di/module/LoufengPayModule;", "", "view", "Lcom/seven/movie/pay/mvp/contract/LoufengPayContract$View;", "(Lcom/seven/movie/pay/mvp/contract/LoufengPayContract$View;)V", "provideLoufengPayModel", "Lcom/seven/movie/pay/mvp/contract/LoufengPayContract$Model;", "model", "Lcom/seven/movie/pay/mvp/model/LoufengPayModel;", "provideLoufengPayView", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class LoufengPayModule {
    private final View view;

    @ActivityScope
    @NotNull
    @Provides
    public final Model provideLoufengPayModel(@NotNull LoufengPayModel loufengPayModel) {
        Intrinsics.checkNotNullParameter(loufengPayModel, "model");
        return loufengPayModel;
    }

    public LoufengPayModule(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @ActivityScope
    @NotNull
    @Provides
    public final View provideLoufengPayView() {
        return this.view;
    }
}
