package com.seven.movie.uploadfilm.log;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ZipUtils;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/uploadfilm/log/LogCtl;", "", "()V", "logName", "", "logPath", "Ljava/text/SimpleDateFormat;", "logfile", "mainHandler", "Landroid/os/Handler;", "checkLog", "", "fetchLogPath", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "getFileDirectory", "getLogPath", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class LogCtl {
    private String logName;
    private final SimpleDateFormat logPath = new SimpleDateFormat("yyyy-MM-dd");
    private final SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSSMMdd");
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public final void fetchLogPath(@Nullable final BizCallback<String> bizCallback) {
        final String fileDirectory = getFileDirectory();
        if (StringUtils.isEmpty(fileDirectory)) {
            if (bizCallback != null) {
                bizCallback.onError();
            }
        } else if (FileUtils.isDir(new File(fileDirectory))) {
            checkLog();
            final String str = this.logName;
            if (str == null) {
                str = getLogPath();
            }
            if (FileUtils.isFileExists(str)) {
                FileUtils.delete(str);
            }
            new Thread(new Runnable() { // from class: com.seven.movie.uploadfilm.log.LogCtl$fetchLogPath$1
                @Override // java.lang.Runnable
                public final void run() {
                    Handler handler;
                    Handler handler2;
                    try {
                        ZipUtils.zipFile(fileDirectory, str);
                        handler2 = LogCtl.this.mainHandler;
                        handler2.post(new Runnable() { // from class: com.seven.movie.uploadfilm.log.LogCtl$fetchLogPath$1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                LogCtl$fetchLogPath$1 logCtl$fetchLogPath$1 = LogCtl$fetchLogPath$1.this;
                                BizCallback bizCallback2 = bizCallback;
                                if (bizCallback2 != null) {
                                    bizCallback2.onSuccess(str);
                                }
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                        handler = LogCtl.this.mainHandler;
                        handler.post(new Runnable() { // from class: com.seven.movie.uploadfilm.log.LogCtl$fetchLogPath$1.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                BizCallback bizCallback2 = bizCallback;
                                if (bizCallback2 != null) {
                                    bizCallback2.onError();
                                }
                            }
                        });
                    }
                }
            }).start();
        } else if (bizCallback != null) {
            bizCallback.onError();
        }
    }

    private final String getFileDirectory() {
        File SDFile = Environment.getExternalStorageDirectory();
        String format = this.logPath.format(new Date());
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(SDFile, "SDFile");
        sb.append(SDFile.getAbsolutePath());
        sb.append(File.separator);
        sb.append('h');
        sb.append(File.separator);
        sb.append(format);
        return sb.toString();
    }

    private final String getLogPath() {
        File SDFile = Environment.getExternalStorageDirectory();
        String format = this.logfile.format(new Date());
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(SDFile, "SDFile");
        sb.append(SDFile.getAbsolutePath());
        sb.append(File.separator);
        sb.append('h');
        sb.append(File.separator);
        sb.append(format);
        sb.append(".zip");
        return sb.toString();
    }

    private final void checkLog() {
        boolean startsWith$default;
        boolean endsWith$default;
        boolean endsWith$default2;
        File SDFile = Environment.getExternalStorageDirectory();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(SDFile, "SDFile");
        sb.append(SDFile.getAbsolutePath());
        sb.append(File.separator);
        sb.append('h');
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (file.exists()) {
            String logFolder = this.logPath.format(new Date());
            File[] listFiles = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(listFiles, "listFiles");
            for (File it2 : listFiles) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                String name = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "it.name");
                Intrinsics.checkNotNullExpressionValue(logFolder, "logFolder");
                startsWith$default = StringsKt__StringsJVMKt.startsWith$default(name, logFolder, false, 2, null);
                if (startsWith$default) {
                    String name2 = it2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                    endsWith$default2 = StringsKt__StringsJVMKt.endsWith$default(name2, ".zip", false, 2, null);
                    if (endsWith$default2) {
                        this.logName = it2.getAbsolutePath();
                    }
                }
                String name3 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "it.name");
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(name3, ".zip", false, 2, null);
                if (endsWith$default) {
                    FileUtils.delete(it2);
                }
            }
        }
    }
}
