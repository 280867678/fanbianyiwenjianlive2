package com.one.tomato.mvp.p080ui.download.presenter;

import com.one.tomato.entity.p079db.VideoDownload;
import com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView;
import com.one.tomato.utils.LogUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.download.presenter.DownloadPresenter$findDataFromDB$2 */
/* compiled from: DownloadPresenter.kt */
public final class DownloadPresenter$findDataFromDB$2 implements Observer<ArrayList<VideoDownload>> {
    final /* synthetic */ DownloadPresenter this$0;

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        Intrinsics.checkParameterIsNotNull(disposable, "d");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    DownloadPresenter$findDataFromDB$2(DownloadPresenter downloadPresenter) {
        this.this$0 = downloadPresenter;
    }

    @Override // p114io.reactivex.Observer
    public void onComplete() {
        LogUtil.m2056d("yan");
    }

    public void onNext(ArrayList<VideoDownload> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "t");
        IDownloadContact$IDownloadView access$getMView$p = DownloadPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.setDataFromDB(arrayList);
        }
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
        IDownloadContact$IDownloadView access$getMView$p = DownloadPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError(th.getMessage());
        }
        Thread.currentThread();
    }
}
