package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.ReportContract$Model;
import com.seven.movie.lvideo.mvp.model.ReportModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ReportModule {
    @Binds
    abstract ReportContract$Model bindReportModel(ReportModel reportModel);
}
