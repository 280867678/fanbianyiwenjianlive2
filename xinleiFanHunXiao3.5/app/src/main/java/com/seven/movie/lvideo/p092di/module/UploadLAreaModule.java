package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.UploadLAreaContract;
import com.seven.movie.lvideo.mvp.model.UploadLAreaModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.UploadLAreaModule */
/* loaded from: classes14.dex */
public abstract class UploadLAreaModule {
    @Binds
    abstract UploadLAreaContract.Model bindUploadLAreaModel(UploadLAreaModel uploadLAreaModel);
}
