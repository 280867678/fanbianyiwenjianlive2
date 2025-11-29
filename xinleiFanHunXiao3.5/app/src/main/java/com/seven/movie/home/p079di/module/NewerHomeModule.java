package com.seven.movie.home.p079di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.NewerHomeModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/home/di/module/NewerHomeModule;", "", "view", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "(Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;)V", "provideNewerHomeModel", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "model", "Lcom/seven/movie/home/mvp/model/NewerHomeModel;", "provideNewerHomeView", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.home.di.module.NewerHomeModule */
/* loaded from: classes12.dex */
public final class NewerHomeModule {
    private final NewerHomeContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final NewerHomeContract.Model provideNewerHomeModel(@NotNull NewerHomeModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public NewerHomeModule(@NotNull NewerHomeContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final NewerHomeContract.View provideNewerHomeView() {
        return this.view;
    }
}
