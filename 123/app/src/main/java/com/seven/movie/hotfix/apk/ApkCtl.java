package com.seven.movie.hotfix.apk;

import android.os.Environment;
import com.common.use.util.FileUtils;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.common.utils.ZipManager;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/hotfix/apk/ApkCtl;", "", "()V", "channelFileName", "", "apkTempPath", "channelFilePath", "fetchAndCreateChannelFile", "generateApkWithChannelFile", "", "srcApkPath", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String fetchAndCreateChannelFile() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "/META-INF/"
            r0.append(r1)
            java.lang.String r1 = r6.channelFileName
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = ""
            r2 = 0
            java.lang.Class r3 = r6.getClass()     // Catch: all -> 0x0069, Exception -> 0x006d
            java.io.InputStream r0 = r3.getResourceAsStream(r0)     // Catch: all -> 0x0069, Exception -> 0x006d
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: all -> 0x0062, Exception -> 0x0065
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: all -> 0x0062, Exception -> 0x0065
            r4.<init>(r0)     // Catch: all -> 0x0062, Exception -> 0x0065
            r3.<init>(r4)     // Catch: all -> 0x0062, Exception -> 0x0065
            java.util.Properties r4 = new java.util.Properties     // Catch: Exception -> 0x0060, all -> 0x008e
            r4.<init>()     // Catch: Exception -> 0x0060, all -> 0x008e
            r4.load(r3)     // Catch: Exception -> 0x0060, all -> 0x008e
            java.lang.String r1 = r6.channelFilePath()     // Catch: Exception -> 0x0060, all -> 0x008e
            java.io.FileWriter r5 = new java.io.FileWriter     // Catch: Exception -> 0x0060, all -> 0x008e
            r5.<init>(r1)     // Catch: Exception -> 0x0060, all -> 0x008e
            java.lang.String r2 = "app info"
            r4.store(r5, r2)     // Catch: all -> 0x0059, Exception -> 0x005c
            r5.close()     // Catch: Exception -> 0x0042
            goto L_0x0046
        L_0x0042:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0046:
            r3.close()     // Catch: Exception -> 0x004a
            goto L_0x004e
        L_0x004a:
            r2 = move-exception
            r2.printStackTrace()
        L_0x004e:
            if (r0 == 0) goto L_0x008d
            r0.close()     // Catch: Exception -> 0x0054
            goto L_0x008d
        L_0x0054:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x008d
        L_0x0059:
            r1 = move-exception
            r2 = r5
            goto L_0x008f
        L_0x005c:
            r2 = move-exception
            r4 = r2
            r2 = r5
            goto L_0x0071
        L_0x0060:
            r4 = move-exception
            goto L_0x0071
        L_0x0062:
            r1 = move-exception
            r3 = r2
            goto L_0x008f
        L_0x0065:
            r3 = move-exception
            r4 = r3
            r3 = r2
            goto L_0x0071
        L_0x0069:
            r1 = move-exception
            r0 = r2
            r3 = r0
            goto L_0x008f
        L_0x006d:
            r0 = move-exception
            r4 = r0
            r0 = r2
            r3 = r0
        L_0x0071:
            r4.printStackTrace()     // Catch: all -> 0x008e
            if (r2 == 0) goto L_0x007e
            r2.close()     // Catch: Exception -> 0x007a
            goto L_0x007e
        L_0x007a:
            r2 = move-exception
            r2.printStackTrace()
        L_0x007e:
            if (r3 == 0) goto L_0x0088
            r3.close()     // Catch: Exception -> 0x0084
            goto L_0x0088
        L_0x0084:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0088:
            if (r0 == 0) goto L_0x008d
            r0.close()     // Catch: Exception -> 0x0054
        L_0x008d:
            return r1
        L_0x008e:
            r1 = move-exception
        L_0x008f:
            if (r2 == 0) goto L_0x0099
            r2.close()     // Catch: Exception -> 0x0095
            goto L_0x0099
        L_0x0095:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0099:
            if (r3 == 0) goto L_0x00a3
            r3.close()     // Catch: Exception -> 0x009f
            goto L_0x00a3
        L_0x009f:
            r2 = move-exception
            r2.printStackTrace()
        L_0x00a3:
            if (r0 == 0) goto L_0x00ad
            r0.close()     // Catch: Exception -> 0x00a9
            goto L_0x00ad
        L_0x00a9:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00ad:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.apk.ApkCtl.fetchAndCreateChannelFile():java.lang.String");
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
