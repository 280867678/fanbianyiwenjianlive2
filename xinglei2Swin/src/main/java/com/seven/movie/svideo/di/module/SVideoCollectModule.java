package com.seven.movie.svideo.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.svideo.mvp.contract.SVideoCollectContract$View;
import dagger.Module;
import dagger.Provides;

@Module
public class SVideoCollectModule {
    private SVideoCollectContract$View view;

    @FragmentScope
    @Provides
    IVideoModel provideVideoModel(VideoModel videoModel) {
        return videoModel;
    }

    public SVideoCollectModule(SVideoCollectContract$View sVideoCollectContract$View) {
        this.view = sVideoCollectContract$View;
    }

    @FragmentScope
    @Provides
    SVideoCollectContract$View provideSVideoCollectView() {
        return this.view;
    }
}
