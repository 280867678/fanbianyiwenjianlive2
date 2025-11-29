package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.model.ShareAccessPrivilegeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes5.dex */
public abstract class ShareAccessPrivilegeModule {
    @Binds
    abstract ShareAccessPrivilegeContract.Model bindShareAccessPrivilegeModel(ShareAccessPrivilegeModel shareAccessPrivilegeModel);
}
