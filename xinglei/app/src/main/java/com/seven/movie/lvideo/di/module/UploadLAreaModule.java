package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.model.UploadLAreaModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class UploadLAreaModule {
    @Binds
    abstract UploadLAreaContract.Model bindUploadLAreaModel(UploadLAreaModel uploadLAreaModel);
}
