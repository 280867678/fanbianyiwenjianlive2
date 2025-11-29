package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.model.ReportModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.ReportModule */
/* loaded from: classes13.dex */
public abstract class ReportModule {
    @Binds
    abstract ReportContract.Model bindReportModel(ReportModel reportModel);
}
