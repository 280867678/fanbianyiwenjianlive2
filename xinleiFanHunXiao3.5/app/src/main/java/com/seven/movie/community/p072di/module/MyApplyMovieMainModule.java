package com.seven.movie.community.p072di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract;
import com.seven.movie.community.mvp.model.MyApplyMovieMainModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/community/di/module/MyApplyMovieMainModule;", "", "view", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;", "(Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$View;)V", "provideMyApplyMovieMainModel", "Lcom/seven/movie/community/mvp/contract/MyApplyMovieMainContract$Model;", "model", "Lcom/seven/movie/community/mvp/model/MyApplyMovieMainModel;", "provideMyApplyMovieMainView", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.community.di.module.MyApplyMovieMainModule */
/* loaded from: classes11.dex */
public final class MyApplyMovieMainModule {
    private final MyApplyMovieMainContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final MyApplyMovieMainContract.Model provideMyApplyMovieMainModel(@NotNull MyApplyMovieMainModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public MyApplyMovieMainModule(@NotNull MyApplyMovieMainContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final MyApplyMovieMainContract.View provideMyApplyMovieMainView() {
        return this.view;
    }
}
