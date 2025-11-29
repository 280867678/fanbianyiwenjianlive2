package com.tomatolive.library.download;

import android.text.TextUtils;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.List;
import okhttp3.AbstractC19979ae;

/* loaded from: classes5.dex */
public class GiftDownLoaderImpl implements IGiftDownLoader {
    private GiftDownLoaderImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final GiftDownLoaderImpl INSTANCE = new GiftDownLoaderImpl();

        private SingletonHolder() {
        }
    }

    public static GiftDownLoaderImpl getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @Override // com.tomatolive.library.download.IGiftDownLoader
    public void startDownLoad(List<GiftDownloadItemEntity> list) {
        if (!(list == null || list.isEmpty())) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (giftDownloadItemEntity != null && !TextUtils.isEmpty(giftDownloadItemEntity.animalUrl)) {
                    downloadFile(giftDownloadItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, FileUtils.formatSVGAFileName(giftDownloadItemEntity.getLocalDirName()), giftDownloadItemEntity);
                }
            }
        }
    }

    public synchronized void downloadFile(String str, final String str2, final String str3, final GiftDownloadItemEntity giftDownloadItemEntity) {
        if (AppUtils.isDownloadService()) {
            GiftDownLoadManager.getInstance().updateDownloadItem(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 1);
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h<AbstractC19979ae, File>() { // from class: com.tomatolive.library.download.GiftDownLoaderImpl.2
                public File apply(@AbstractC17758e AbstractC19979ae aeVar) throws Exception {
                    return FileUtils.saveFile(aeVar, str2, str3);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new FileDownLoadObserver<File>() { // from class: com.tomatolive.library.download.GiftDownLoaderImpl.1
                @Override // com.tomatolive.library.download.FileDownLoadObserver
                public void onProgress(int i, long j) {
                }

                public void onDownLoadSuccess(File file) {
                    GiftDownLoaderImpl.this.dealDownLoadItem(giftDownloadItemEntity);
                }

                @Override // com.tomatolive.library.download.FileDownLoadObserver
                public void onDownLoadFail(Throwable th) {
                    GiftDownLoadManager.getInstance().updateDownloadItem(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealDownLoadItem(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity.giftDirPath = FileUtils.formatSVGAFileName(getGiftDirPath(giftDownloadItemEntity.getLocalDirName()));
            GiftDownLoadManager.getInstance().updateDownloadItem(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 2);
        }
    }

    private String getGiftDirPath(String str) {
        return GiftConfig.INSTANCE.animResRootPath + str;
    }
}
