package com.seven.movie.actress.di.module;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.VideoModel;
import dagger.Module;
import dagger.Provides;

@Module
public class ActressCollectModule {
    private ActressCollectContract$View view;

    @FragmentScope
    @Provides
    IVideoModel provideVideoModel(VideoModel videoModel) {
        return videoModel;
    }

    public ActressCollectModule(ActressCollectContract$View actressCollectContract$View) {
        this.view = actressCollectContract$View;
    }

    @FragmentScope
    @Provides
    ActressCollectContract$View provideActressCollectView() {
        return this.view;
    }
}
