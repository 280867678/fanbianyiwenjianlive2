package com.seven.movie.pay.p096di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import com.seven.movie.pay.mvp.model.BindUsdtModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/pay/di/module/BindUsdtModule;", "", "view", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "(Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;)V", "provideBindUsdtModel", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;", "model", "Lcom/seven/movie/pay/mvp/model/BindUsdtModel;", "provideBindUsdtView", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.pay.di.module.BindUsdtModule */
/* loaded from: classes2.dex */
public final class BindUsdtModule {
    private final BindUsdtContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final BindUsdtContract.Model provideBindUsdtModel(@NotNull BindUsdtModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public BindUsdtModule(@NotNull BindUsdtContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final BindUsdtContract.View provideBindUsdtView() {
        return this.view;
    }
}
