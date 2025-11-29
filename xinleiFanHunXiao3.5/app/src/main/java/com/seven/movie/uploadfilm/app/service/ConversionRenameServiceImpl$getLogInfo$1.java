package com.seven.movie.uploadfilm.app.service;

import android.app.Activity;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, m104d2 = {"com/seven/movie/uploadfilm/app/service/ConversionRenameServiceImpl$getLogInfo$1", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "onError", "", "onSuccess", "data", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class ConversionRenameServiceImpl$getLogInfo$1 implements BizCallback<String> {
    final /* synthetic */ NetModelCallback $callback;
    final /* synthetic */ Ref.ObjectRef $loadingDialog;

    @Override // com.seven.movie.commonservice.common.BizCallback
    public /* synthetic */ void onError(int i) {
        BizCallback.CC.$default$onError(this, i);
    }

    @Override // com.seven.movie.commonservice.common.BizCallback
    public /* synthetic */ void onError(String str) {
        BizCallback.CC.$default$onError(this, str);
    }

    @Override // com.seven.movie.commonservice.common.BizCallback
    public /* synthetic */ void onProgress() {
        BizCallback.CC.$default$onProgress(this);
    }

    @Override // com.seven.movie.commonservice.common.BizCallback
    public /* synthetic */ void onSuccess() {
        BizCallback.CC.$default$onSuccess(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConversionRenameServiceImpl$getLogInfo$1(Ref.ObjectRef objectRef, NetModelCallback netModelCallback) {
        this.$loadingDialog = objectRef;
        this.$callback = netModelCallback;
    }

    public void onSuccess(@Nullable final String str) {
        ((LoadingDialog) this.$loadingDialog.element).hiddenDialog();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl$getLogInfo$1$onSuccess$1
                @Override // java.lang.Runnable
                public final void run() {
                    ConversionRenameServiceImpl$getLogInfo$1.this.$callback.onSuccess(str);
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.common.BizCallback
    public void onError() {
        ((LoadingDialog) this.$loadingDialog.element).hiddenDialog();
        this.$callback.onFail("");
    }
}
