package com.tomatolive.library.download;

import android.text.TextUtils;
import com.blankj.utilcode.util.C3706w;
import com.tomatolive.library.model.SysParamsInfoEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.SysConfigInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19979ae;

/* loaded from: classes5.dex */
public class IconLoadManager {
    public final String destDir;

    public void dealResLoad(SysParamsInfoEntity sysParamsInfoEntity) {
    }

    private IconLoadManager() {
        this.destDir = GiftConfig.INSTANCE.resIconLoadRootPath;
    }

    /* loaded from: classes5.dex */
    private static class SingletonHolder {
        private static final IconLoadManager INSTANCE = new IconLoadManager();

        private SingletonHolder() {
        }
    }

    public static IconLoadManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void reLoad() {
        startDownloadRes(SysConfigInfoManager.getInstance().getLocalResUrl());
    }

    private void startDownloadRes(String str) {
        if (AppUtils.isDownloadService() && !TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C3706w.m58009y(str));
            stringBuffer.append(".zip");
            final String stringBuffer2 = stringBuffer.toString();
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$IconLoadManager$1SpzrAloiYDVu1CGARw2fUGcUfI
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return IconLoadManager.this.lambda$startDownloadRes$0$IconLoadManager(stringBuffer2, (AbstractC19979ae) obj);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<File>() { // from class: com.tomatolive.library.download.IconLoadManager.1
                public void accept(File file) {
                    IconLoadManager.this.dealFile(file);
                }
            });
        }
    }

    public /* synthetic */ File lambda$startDownloadRes$0$IconLoadManager(String str, AbstractC19979ae aeVar) throws Exception {
        return FileUtils.saveFile(aeVar, this.destDir, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealFile(File file) {
        if (file != null) {
            unZipRes(file.getAbsolutePath());
        }
    }

    public void unZipRes(final String str) {
        try {
            if (FileUtils.isFileExists(str) && FileUtils.unZip(str, this.destDir)) {
                AbstractC18590z.m15326b(5L, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.download.IconLoadManager.2
                    public void accept(Long l) {
                        FileUtils.deleteFile(str);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public File getDownloadFile(String str) {
        return FileUtils.getFileByPath(this.destDir + str);
    }
}
