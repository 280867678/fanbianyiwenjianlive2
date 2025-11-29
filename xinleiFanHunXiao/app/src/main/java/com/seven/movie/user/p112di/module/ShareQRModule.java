package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ShareQRContract;
import com.seven.movie.user.mvp.model.ShareQRModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.ShareQRModule */
/* loaded from: classes5.dex */
public class ShareQRModule {
    private ShareQRContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ShareQRContract.Model provideShareQRModel(ShareQRModel shareQRModel) {
        return shareQRModel;
    }

    public ShareQRModule(ShareQRContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ShareQRContract.View provideShareQRView() {
        return this.view;
    }
}
