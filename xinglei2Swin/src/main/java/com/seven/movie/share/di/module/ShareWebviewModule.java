package com.seven.movie.share.di.module;

import com.seven.movie.share.mvp.contract.ShareWebviewContract.Model;
import com.seven.movie.share.mvp.model.ShareWebviewModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ShareWebviewModule {
    @Binds
    abstract Model bindShareWebviewModel(ShareWebviewModel shareWebviewModel);
}
