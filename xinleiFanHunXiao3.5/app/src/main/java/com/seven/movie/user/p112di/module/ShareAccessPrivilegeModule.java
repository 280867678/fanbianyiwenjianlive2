package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.model.ShareAccessPrivilegeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.ShareAccessPrivilegeModule */
/* loaded from: classes6.dex */
public abstract class ShareAccessPrivilegeModule {
    @Binds
    abstract ShareAccessPrivilegeContract.Model bindShareAccessPrivilegeModel(ShareAccessPrivilegeModel shareAccessPrivilegeModel);
}
