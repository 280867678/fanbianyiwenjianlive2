package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.thirdpart.pictureselector.SelectPicTypeUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterUpdateActivity$openPhoto$1 */
/* compiled from: RegisterUpdateActivity.kt */
public final class RegisterUpdateActivity$openPhoto$1 implements Observer<Boolean> {
    final /* synthetic */ RegisterUpdateActivity this$0;

    @Override // p114io.reactivex.Observer
    public void onComplete() {
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
    }

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        Intrinsics.checkParameterIsNotNull(disposable, "d");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterUpdateActivity$openPhoto$1(RegisterUpdateActivity registerUpdateActivity) {
        this.this$0 = registerUpdateActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p114io.reactivex.Observer
    public /* bridge */ /* synthetic */ void onNext(Boolean bool) {
        onNext(bool.booleanValue());
    }

    public void onNext(boolean z) {
        if (z) {
            SelectPicTypeUtil selectPicTypeUtil = this.this$0.selectPicTypeUtil;
            if (selectPicTypeUtil != null) {
                selectPicTypeUtil.selectCommonPhoto(1, true, false, true, this.this$0.selectList);
                return;
            }
            return;
        }
        ToastUtil.showCenterToast((int) R.string.permission_camera);
    }
}
