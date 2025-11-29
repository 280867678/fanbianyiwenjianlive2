package com.one.tomato.mvp.p080ui.download.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.p080ui.download.impl.IDownloadContact;
import com.one.tomato.mvp.p080ui.download.impl.IDownloadContact$IDownloadView;
import com.one.tomato.utils.RxUtils;
import java.util.concurrent.TimeUnit;
import p114io.reactivex.Observable;

/* renamed from: com.one.tomato.mvp.ui.download.presenter.DownloadPresenter */
/* compiled from: DownloadPresenter.kt */
public final class DownloadPresenter extends MvpBasePresenter<IDownloadContact$IDownloadView> implements IDownloadContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IDownloadContact$IDownloadView access$getMView$p(DownloadPresenter downloadPresenter) {
        return (IDownloadContact$IDownloadView) downloadPresenter.getMView();
    }

    public void findDataFromDB() {
        Observable.create(new DownloadPresenter$findDataFromDB$1()).timeout(30, TimeUnit.SECONDS).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).subscribe(new DownloadPresenter$findDataFromDB$2(this));
    }

    public void findCachedSize() {
        Observable.create(new DownloadPresenter$findCachedSize$1()).delay(1, TimeUnit.SECONDS).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).subscribe(new DownloadPresenter$findCachedSize$2(this));
    }
}
