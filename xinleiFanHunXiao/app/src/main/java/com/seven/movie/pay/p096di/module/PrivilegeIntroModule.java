package com.seven.movie.pay.p096di.module;

import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.model.PrivilegeIntroModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.pay.di.module.PrivilegeIntroModule */
/* loaded from: classes2.dex */
public abstract class PrivilegeIntroModule {
    @Binds
    abstract PrivilegeIntroContract.Model bindPrivilegeIntroModel(PrivilegeIntroModel privilegeIntroModel);
}
