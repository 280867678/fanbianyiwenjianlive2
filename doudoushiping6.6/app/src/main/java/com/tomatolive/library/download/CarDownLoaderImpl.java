package com.tomatolive.library.download;

import android.text.TextUtils;
import com.tomatolive.library.model.CarDownloadEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;

/* loaded from: classes5.dex */
public class CarDownLoaderImpl implements ICarDownLoader {
    private CarDownLoaderImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final CarDownLoaderImpl INSTANCE = new CarDownLoaderImpl();

        private SingletonHolder() {
        }
    }

    public static CarDownLoaderImpl getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @Override // com.tomatolive.library.download.ICarDownLoader
    public void startDownLoad(List<CarDownloadEntity> list) {
        if (!(list == null || list.isEmpty())) {
            for (CarDownloadEntity carDownloadEntity : list) {
                if (carDownloadEntity != null) {
                    if (!TextUtils.isEmpty(carDownloadEntity.animalUrl)) {
                        downloadFile(carDownloadEntity.animalUrl, GiftConfig.INSTANCE.carAnimResRootPath, FileUtils.formatSVGAFileName(carDownloadEntity.getCarFileName()), carDownloadEntity);
                    }
                    if (!TextUtils.isEmpty(carDownloadEntity.imgUrl)) {
                        downloadFile(carDownloadEntity.imgUrl, GiftConfig.INSTANCE.carAnimResRootPath, carDownloadEntity.imgUrl, null);
                    }
                }
            }
        }
    }

    public void downloadFile(String str, final String str2, final String str3, final CarDownloadEntity carDownloadEntity) {
        if (AppUtils.isDownloadService()) {
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h<AbstractC19979ae, File>() { // from class: com.tomatolive.library.download.CarDownLoaderImpl.2
                public File apply(@AbstractC17758e AbstractC19979ae aeVar) throws Exception {
                    return FileUtils.saveFile(aeVar, str2, str3);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).m15202e(1L, TimeUnit.SECONDS).subscribe(new FileDownLoadObserver<File>() { // from class: com.tomatolive.library.download.CarDownLoaderImpl.1
                @Override // com.tomatolive.library.download.FileDownLoadObserver
                public void onDownLoadFail(Throwable th) {
                }

                @Override // com.tomatolive.library.download.FileDownLoadObserver
                public void onProgress(int i, long j) {
                }

                public void onDownLoadSuccess(File file) {
                    CarDownloadEntity carDownloadEntity2 = carDownloadEntity;
                    if (carDownloadEntity2 != null) {
                        CarDownLoaderImpl.this.dealDownLoadItem(carDownloadEntity2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealDownLoadItem(CarDownloadEntity carDownloadEntity) {
        if (carDownloadEntity != null) {
            carDownloadEntity.animLocalPath = FileUtils.formatSVGAFileName(getGiftDirPath(carDownloadEntity.getCarFileName()));
            CarDownLoadManager.getInstance().updateDownloadItem(carDownloadEntity);
        }
    }

    private String getGiftDirPath(String str) {
        return GiftConfig.INSTANCE.carAnimResRootPath + str;
    }
}
