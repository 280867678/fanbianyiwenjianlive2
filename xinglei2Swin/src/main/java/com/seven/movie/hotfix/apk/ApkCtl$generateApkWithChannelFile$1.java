package com.seven.movie.hotfix.apk;

import com.common.use.util.FileUtils;
import com.seven.movie.common.utils.ZipManager;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.File;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ApkCtl$generateApkWithChannelFile$1 implements Runnable {
    final /* synthetic */ BizCallback $callback;
    final /* synthetic */ String $srcApkPath;
    final /* synthetic */ ApkCtl this$0;

    ApkCtl$generateApkWithChannelFile$1(ApkCtl apkCtl, BizCallback bizCallback, String str) {
        this.this$0 = apkCtl;
        this.$callback = bizCallback;
        this.$srcApkPath = str;
    }

    public final void run() {
        Object obj;
        File file;
        String stringBuilder;
        String[] strArr;
        BizCallback bizCallback;
        String access$fetchAndCreateChannelFile = this.this$0.fetchAndCreateChannelFile();
        if (access$fetchAndCreateChannelFile != null) {
            if (access$fetchAndCreateChannelFile.length() != 0) {
                obj = null;
                if (obj == null) {
                    if (!FileUtils.isFileExists(access$fetchAndCreateChannelFile)) {
                        file = new File(this.$srcApkPath);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("META-INF/");
                        stringBuilder2.append(this.this$0.channelFileName);
                        stringBuilder = stringBuilder2.toString();
                        strArr = new String[]{stringBuilder};
                        try {
                            ZipManager.deleteZipEntry(file, new String[]{stringBuilder});
                            ZipManager.addEntrys(file, strArr, new String[]{access$fetchAndCreateChannelFile});
                            FileUtils.delete(access$fetchAndCreateChannelFile);
                            bizCallback = this.$callback;
                            if (bizCallback != null) {
                                bizCallback.onSuccess();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            bizCallback = this.$callback;
                            if (bizCallback != null) {
                                bizCallback.onError();
                            }
                        }
                        return;
                    }
                }
                bizCallback = this.$callback;
                if (bizCallback != null) {
                    bizCallback.onError();
                }
            }
        }
        obj = 1;
        if (obj == null) {
            if (!FileUtils.isFileExists(access$fetchAndCreateChannelFile)) {
                file = new File(this.$srcApkPath);
                StringBuilder stringBuilder22 = new StringBuilder();
                stringBuilder22.append("META-INF/");
                stringBuilder22.append(this.this$0.channelFileName);
                stringBuilder = stringBuilder22.toString();
                strArr = new String[]{stringBuilder};
                ZipManager.deleteZipEntry(file, new String[]{stringBuilder});
                ZipManager.addEntrys(file, strArr, new String[]{access$fetchAndCreateChannelFile});
                FileUtils.delete(access$fetchAndCreateChannelFile);
                bizCallback = this.$callback;
                if (bizCallback != null) {
                    bizCallback.onSuccess();
                }
                return;
            }
        }
        bizCallback = this.$callback;
        if (bizCallback != null) {
            bizCallback.onError();
        }
    }
}
