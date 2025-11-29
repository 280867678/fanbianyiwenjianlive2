package com.seven.movie.actress.p058di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressCollectContract;
import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.actress.di.module.ActressCollectModule */
/* loaded from: classes8.dex */
public class ActressCollectModule {
    private ActressCollectContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public IVideoModel provideVideoModel(VideoModel videoModel) {
        return videoModel;
    }

    public ActressCollectModule(ActressCollectContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @FragmentScope
    @Provides
    public ActressCollectContract.View provideActressCollectView() {
        return this.view;
    }
}
