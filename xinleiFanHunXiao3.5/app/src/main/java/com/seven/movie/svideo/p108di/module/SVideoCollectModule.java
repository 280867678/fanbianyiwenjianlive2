package com.seven.movie.svideo.p108di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.svideo.di.module.SVideoCollectModule */
/* loaded from: classes4.dex */
public class SVideoCollectModule {
    private SVideoCollectContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public IVideoModel provideVideoModel(VideoModel videoModel) {
        return videoModel;
    }

    public SVideoCollectModule(SVideoCollectContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public SVideoCollectContract.View provideSVideoCollectView() {
        return this.view;
    }
}
