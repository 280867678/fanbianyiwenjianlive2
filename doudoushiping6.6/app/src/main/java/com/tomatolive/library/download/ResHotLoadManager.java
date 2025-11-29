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

/* loaded from: classes3.dex */
public class ResHotLoadManager {
    public static final String AWARD_ANIM_RES = "lottery_anim_award.svga";
    public static final String BOOM_ANIM_RES = "lottery_anim_boom.svga";
    public static final String COMPOSE_ANIM_RES = "lottery_anim_compose.svga";
    public static final String IMG_LOTTERY_TURNTABLE_LIGHT = "fq_ic_lottery_turntable_light.png";
    public static final String IMG_NOBILITY_HD_RECOMMEND_BG = "fq_ic_nobility_hd_recommend_bg.png";
    public final String destDir;

    private ResHotLoadManager() {
        this.destDir = GiftConfig.INSTANCE.resHotLoadRootPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final ResHotLoadManager INSTANCE = new ResHotLoadManager();

        private SingletonHolder() {
        }
    }

    public static ResHotLoadManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void dealResLoad(SysParamsInfoEntity sysParamsInfoEntity) {
        if (!TextUtils.equals(SysConfigInfoManager.getInstance().getLocalResourceVersion(), sysParamsInfoEntity.resourceVersion)) {
            SysConfigInfoManager.getInstance().setLocalResourceVersion(sysParamsInfoEntity.resourceVersion);
            SysConfigInfoManager.getInstance().setLocalResUrl(sysParamsInfoEntity.resourceDownloadUrl);
            startDownloadRes(sysParamsInfoEntity.resourceDownloadUrl);
        }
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
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.download.-$$Lambda$ResHotLoadManager$48tQxpd8sFzoLW3pm7VAiXSbH5s
                @Override // io.reactivex.p468c.AbstractC17774h
                public final Object apply(Object obj) {
                    return ResHotLoadManager.this.lambda$startDownloadRes$0$ResHotLoadManager(stringBuffer2, (AbstractC19979ae) obj);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).subscribe(new SimpleRxObserver<File>() { // from class: com.tomatolive.library.download.ResHotLoadManager.1
                public void accept(File file) {
                    ResHotLoadManager.this.dealFile(file);
                }
            });
        }
    }

    public /* synthetic */ File lambda$startDownloadRes$0$ResHotLoadManager(String str, AbstractC19979ae aeVar) throws Exception {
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
                AbstractC18590z.m15326b(5L, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.download.ResHotLoadManager.2
                    public void accept(Long l) {
                        FileUtils.deleteFile(str);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getResHotLoadPath(String str) {
        return this.destDir + str;
    }

    public boolean isExitResHotLoadFile(String str) {
        return FileUtils.isFileExists(getResHotLoadPath(str));
    }
}
