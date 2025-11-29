package com.one.tomato.mvp.p080ui.download.presenter;

import com.one.tomato.entity.p079db.VideoDownload;
import com.one.tomato.thirdpart.m3u8.download.M3U8DownloadManager;
import com.one.tomato.thirdpart.m3u8.download.utils.MUtils;
import com.one.tomato.utils.FileUtil;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.ObservableEmitter;
import p114io.reactivex.ObservableOnSubscribe;

/* renamed from: com.one.tomato.mvp.ui.download.presenter.DownloadPresenter$findCachedSize$1 */
/* compiled from: DownloadPresenter.kt */
public final class DownloadPresenter$findCachedSize$1 implements ObservableOnSubscribe<String[]> {
    DownloadPresenter$findCachedSize$1() {
    }

    @Override // p114io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter<String[]> observableEmitter) {
        Intrinsics.checkParameterIsNotNull(observableEmitter, "emitter");
        M3U8DownloadManager instance = M3U8DownloadManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "M3U8DownloadManager.getInstance()");
        Iterator<VideoDownload> it = instance.getVideoBeanFormFileList().iterator();
        long j = 0;
        while (it.hasNext()) {
            VideoDownload next = it.next();
            Intrinsics.checkExpressionValueIsNotNull(next, "bean");
            j += FileUtil.getFolderSize(new File(MUtils.generateM3U8Folder(next.getUrl(), true)));
        }
        String formatFileSize = FileUtil.formatFileSize(j);
        String formatFileSize2 = FileUtil.formatFileSize(FileUtil.getFreeSpaceOfExternalStorage());
        Intrinsics.checkExpressionValueIsNotNull(formatFileSize, "cachedSize");
        Intrinsics.checkExpressionValueIsNotNull(formatFileSize2, "sdcardFree");
        observableEmitter.onNext(new String[]{formatFileSize, formatFileSize2});
        observableEmitter.onComplete();
    }
}
