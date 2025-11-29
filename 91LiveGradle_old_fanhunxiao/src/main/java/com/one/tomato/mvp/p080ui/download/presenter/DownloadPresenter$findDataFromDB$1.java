package com.one.tomato.mvp.p080ui.download.presenter;

import com.one.tomato.entity.p079db.VideoDownload;
import com.one.tomato.thirdpart.m3u8.download.M3U8DownloadManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.ObservableEmitter;
import p114io.reactivex.ObservableOnSubscribe;

/* renamed from: com.one.tomato.mvp.ui.download.presenter.DownloadPresenter$findDataFromDB$1 */
/* compiled from: DownloadPresenter.kt */
public final class DownloadPresenter$findDataFromDB$1 implements ObservableOnSubscribe<ArrayList<VideoDownload>> {
    DownloadPresenter$findDataFromDB$1() {
    }

    @Override // p114io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter<ArrayList<VideoDownload>> observableEmitter) {
        Intrinsics.checkParameterIsNotNull(observableEmitter, "emitter");
        M3U8DownloadManager instance = M3U8DownloadManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "M3U8DownloadManager.getInstance()");
        ArrayList<VideoDownload> videoBeanFormFileList = instance.getVideoBeanFormFileList();
        Iterator<VideoDownload> it = videoBeanFormFileList.iterator();
        while (it.hasNext()) {
            VideoDownload next = it.next();
            Intrinsics.checkExpressionValueIsNotNull(next, "item");
            if (next.getState() != 3) {
                next.setState(0);
            }
        }
        observableEmitter.onNext(videoBeanFormFileList);
        observableEmitter.onComplete();
    }
}
