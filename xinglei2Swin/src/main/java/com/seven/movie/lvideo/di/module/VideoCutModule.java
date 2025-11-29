package com.seven.movie.lvideo.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$Model;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import com.seven.movie.lvideo.mvp.model.VideoCutModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/lvideo/di/module/VideoCutModule;", "", "view", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;", "(Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;)V", "provideVideoCutModel", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$Model;", "model", "Lcom/seven/movie/lvideo/mvp/model/VideoCutModel;", "provideVideoCutView", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class VideoCutModule {
    private final VideoCutContract$View view;

    @ActivityScope
    @NotNull
    @Provides
    public final VideoCutContract$Model provideVideoCutModel(@NotNull VideoCutModel videoCutModel) {
        Intrinsics.checkNotNullParameter(videoCutModel, "model");
        return videoCutModel;
    }

    public VideoCutModule(@NotNull VideoCutContract$View videoCutContract$View) {
        Intrinsics.checkNotNullParameter(videoCutContract$View, "view");
        this.view = videoCutContract$View;
    }

    @ActivityScope
    @NotNull
    @Provides
    public final VideoCutContract$View provideVideoCutView() {
        return this.view;
    }
}
