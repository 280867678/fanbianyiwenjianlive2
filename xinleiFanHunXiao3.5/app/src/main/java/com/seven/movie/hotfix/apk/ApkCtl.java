package com.seven.movie.hotfix.apk;

import android.os.Environment;
import com.common.use.util.FileUtils;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.common.utils.ZipManager;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/hotfix/apk/ApkCtl;", "", "()V", "channelFileName", "", "apkTempPath", "channelFilePath", "fetchAndCreateChannelFile", "generateApkWithChannelFile", "", "srcApkPath", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ApkCtl {
    private final String channelFileName = "app.properties";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Properties] */
    /* JADX WARN: Unknown variable types count: 4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String fetchAndCreateChannelFile() {
        BufferedReader bufferedReader;
        Exception e;
        ?? properties;
        FileWriter fileWriter;
        FileWriter fileWriter2;
        String e2 = "/META-INF/" + this.channelFileName;
        String str = "";
        Exception e3 = null;
        r2 = null;
        e3 = null;
        r2 = null;
        e3 = null;
        FileWriter fileWriter3 = null;
        e3 = null;
        try {
            try {
                try {
                    e2 = getClass().getResourceAsStream(e2);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(e2));
                        try {
                            properties = new Properties();
                            properties.load(bufferedReader);
                            str = channelFilePath();
                            fileWriter = new FileWriter(str);
                        } catch (Exception e4) {
                            e = e4;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = null;
                    }
                } catch (Exception e6) {
                    e2 = e6;
                    e2.printStackTrace();
                }
            } catch (Exception e7) {
                e = e7;
                e2 = 0;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                e2 = 0;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            ?? r2 = "app info";
            properties.store(fileWriter, r2);
            try {
                fileWriter.close();
                fileWriter2 = r2;
            } catch (Exception e8) {
                e8.printStackTrace();
                fileWriter2 = e8;
            }
            try {
                bufferedReader.close();
                e3 = fileWriter2;
            } catch (Exception e9) {
                e9.printStackTrace();
                e3 = e9;
            }
        } catch (Exception e10) {
            e = e10;
            fileWriter3 = fileWriter;
            e.printStackTrace();
            e3 = fileWriter3;
            if (fileWriter3 != null) {
                try {
                    fileWriter3.close();
                    e3 = fileWriter3;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    e3 = e11;
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e12) {
                    e3 = e12;
                    e3.printStackTrace();
                }
            }
            if (e2 != 0) {
                e2.close();
                e2 = e2;
                e3 = e3;
            }
            return str;
        } catch (Throwable th4) {
            th = th4;
            e3 = fileWriter;
            if (e3 != null) {
                try {
                    e3.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
            if (e2 != 0) {
                try {
                    e2.close();
                } catch (Exception e15) {
                    e15.printStackTrace();
                }
            }
            throw th;
        }
        if (e2 != 0) {
            e2.close();
            e2 = e2;
            e3 = e3;
        }
        return str;
    }

    public final void generateApkWithChannelFile(@NotNull final String srcApkPath, @Nullable final BizCallback<Boolean> bizCallback) {
        Intrinsics.checkNotNullParameter(srcApkPath, "srcApkPath");
        if (FileUtils.isFileExists(srcApkPath)) {
            new Thread(new Runnable() { // from class: com.seven.movie.hotfix.apk.ApkCtl$generateApkWithChannelFile$1
                @Override // java.lang.Runnable
                public final void run() {
                    String fetchAndCreateChannelFile;
                    String str;
                    fetchAndCreateChannelFile = ApkCtl.this.fetchAndCreateChannelFile();
                    if ((fetchAndCreateChannelFile == null || fetchAndCreateChannelFile.length() == 0) || !FileUtils.isFileExists(fetchAndCreateChannelFile)) {
                        BizCallback bizCallback2 = bizCallback;
                        if (bizCallback2 != null) {
                            bizCallback2.onError();
                            return;
                        }
                        return;
                    }
                    File file = new File(srcApkPath);
                    StringBuilder sb = new StringBuilder();
                    sb.append("META-INF/");
                    str = ApkCtl.this.channelFileName;
                    sb.append(str);
                    String sb2 = sb.toString();
                    String[] strArr = {sb2};
                    try {
                        ZipManager.deleteZipEntry(file, new String[]{sb2});
                        ZipManager.addEntrys(file, strArr, new String[]{fetchAndCreateChannelFile});
                        FileUtils.delete(fetchAndCreateChannelFile);
                        BizCallback bizCallback3 = bizCallback;
                        if (bizCallback3 != null) {
                            bizCallback3.onSuccess();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        BizCallback bizCallback4 = bizCallback;
                        if (bizCallback4 != null) {
                            bizCallback4.onError();
                        }
                    }
                }
            }).start();
        } else if (bizCallback != null) {
            bizCallback.onError();
        }
    }

    private final String channelFilePath() {
        String str = apkTempPath() + IOUtils.DIR_SEPARATOR_UNIX + this.channelFileName;
        if (FileUtils.isFileExists(str)) {
            FileUtils.delete(str);
        }
        return str;
    }

    private final String apkTempPath() {
        Values instance = Values.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "Values.getInstance()");
        String movieCachePath = instance.getMovieCachePath();
        StringBuilder sb = new StringBuilder();
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
        sb.append(externalStorageDirectory.getAbsolutePath());
        sb.append(File.separator);
        sb.append(movieCachePath);
        sb.append(File.separator);
        sb.append("apk");
        String sb2 = sb.toString();
        FileUtils.createOrExistsDir(sb2);
        return sb2;
    }
}
