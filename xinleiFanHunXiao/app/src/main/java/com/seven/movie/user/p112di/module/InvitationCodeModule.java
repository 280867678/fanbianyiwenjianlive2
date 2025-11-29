package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.model.InvitationCodeModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.user.di.module.InvitationCodeModule */
/* loaded from: classes5.dex */
public abstract class InvitationCodeModule {
    @Binds
    abstract InvitationCodeContract.Model bindInvitationCodeModel(InvitationCodeModel invitationCodeModel);
}
