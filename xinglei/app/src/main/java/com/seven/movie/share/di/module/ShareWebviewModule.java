package com.seven.movie.share.di.module;

import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import com.seven.movie.share.mvp.model.ShareWebviewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes3.dex */
public abstract class ShareWebviewModule {
    @Binds
    abstract ShareWebviewContract.Model bindShareWebviewModel(ShareWebviewModel shareWebviewModel);
}
