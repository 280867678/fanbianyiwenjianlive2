package com.one.tomato.mvp.p080ui.download.presenter;

import com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.download.presenter.DownloadPresenter$findCachedSize$2 */
/* compiled from: DownloadPresenter.kt */
public final class DownloadPresenter$findCachedSize$2 implements Observer<String[]> {
    final /* synthetic */ DownloadPresenter this$0;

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
    DownloadPresenter$findCachedSize$2(DownloadPresenter downloadPresenter) {
        this.this$0 = downloadPresenter;
    }

    public void onNext(String[] strArr) {
        Intrinsics.checkParameterIsNotNull(strArr, "t");
        IDownloadContact$IDownloadView access$getMView$p = DownloadPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.setCachedSize(strArr);
        }
    }
}
