package com.seven.movie.user.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import com.seven.movie.user.mvp.model.MySearchPromotionModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/user/di/module/MySearchPromotionModule;", "", "view", "Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$View;", "(Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$View;)V", "provideMySearchPromotionModel", "Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$Model;", "model", "Lcom/seven/movie/user/mvp/model/MySearchPromotionModel;", "provideMySearchPromotionView", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
/* loaded from: classes5.dex */
public final class MySearchPromotionModule {
    private final MySearchPromotionContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final MySearchPromotionContract.Model provideMySearchPromotionModel(@NotNull MySearchPromotionModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public MySearchPromotionModule(@NotNull MySearchPromotionContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final MySearchPromotionContract.View provideMySearchPromotionView() {
        return this.view;
    }
}
