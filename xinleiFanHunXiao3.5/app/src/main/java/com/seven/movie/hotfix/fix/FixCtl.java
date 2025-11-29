package com.seven.movie.hotfix.fix;

import android.util.Log;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.fix.FixCtl;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eJ\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eJ\b\u0010\u001a\u001a\u00020\u0004H\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0006\u0010\u001d\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/hotfix/fix/FixCtl;", "", "()V", "hotfixFilename", "", "getHotfixFilename", "()Ljava/lang/String;", "setHotfixFilename", "(Ljava/lang/String;)V", "checkFixFile", "", "newHotfixName", "fixMd5", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "checkHotfixFile", "newHotfixVersion", "createDownloadHotfixTask", "Lcom/liulishuo/okdownload/DownloadTask;", "url", "filename", "movieFolder", "Ljava/io/File;", "downloadFixFile", "", "fixFileUrl", "fixRootPath", "moveNewFixToUse", "sourceHotFixPath", "useLocalDex", "Companion", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class FixCtl {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String KEY_CACHE_HOTFIX_FILENAME = "key_cache_hotfix_filename";
    @NotNull
    public static final String KEY_CACHE_HOTFIX_VERSION = "key_cache_hotfix_version";
    @NotNull
    private String hotfixFilename = "";

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[EndCause.values().length];

        static {
            $EnumSwitchMapping$0[EndCause.COMPLETED.ordinal()] = 1;
            $EnumSwitchMapping$0[EndCause.LAST_COMPLETED.ordinal()] = 2;
        }
    }

    @NotNull
    public final String getHotfixFilename() {
        return this.hotfixFilename;
    }

    public final void setHotfixFilename(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hotfixFilename = str;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/hotfix/fix/FixCtl$Companion;", "", "()V", "KEY_CACHE_HOTFIX_FILENAME", "", "KEY_CACHE_HOTFIX_VERSION", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean checkFixFile(@NotNull String newHotfixName, @NotNull String fixMd5, @Nullable BizCallback<String> bizCallback) {
        File dir;
        Intrinsics.checkNotNullParameter(newHotfixName, "newHotfixName");
        Intrinsics.checkNotNullParameter(fixMd5, "fixMd5");
        String str = fixRootPath() + newHotfixName;
        if (!FileUtils.isFileExists(str) || !StringUtils.equalsIgnoreCase(FileUtils.getFileMD5ToString(str), fixMd5)) {
            return false;
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Intrinsics.checkNotNullExpressionValue(appManager.getApp().getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0), "AppManager.getAppManager…x\", Context.MODE_PRIVATE)");
        String str2 = dir.getAbsolutePath() + IOUtils.DIR_SEPARATOR_UNIX + newHotfixName;
        if (!FileUtils.isFileExists(str2)) {
            FileUtils.copyFile(str, str2);
        }
        if (bizCallback == null) {
            return true;
        }
        bizCallback.onSuccess();
        return true;
    }

    public final void downloadFixFile(@NotNull String newHotfixName, @NotNull final String fixMd5, @NotNull String fixFileUrl, @NotNull final BizCallback<String> callback) {
        Intrinsics.checkNotNullParameter(newHotfixName, "newHotfixName");
        Intrinsics.checkNotNullParameter(fixMd5, "fixMd5");
        Intrinsics.checkNotNullParameter(fixFileUrl, "fixFileUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!checkFixFile(newHotfixName, fixMd5, callback)) {
            this.hotfixFilename = newHotfixName;
            DownloadTask createDownloadHotfixTask = createDownloadHotfixTask(fixFileUrl, this.hotfixFilename, new File(fixRootPath()));
            if (createDownloadHotfixTask != null) {
                createDownloadHotfixTask.enqueue(new DownloadListener3() { // from class: com.seven.movie.hotfix.fix.FixCtl$downloadFixFile$1
                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
                    protected void canceled(@NotNull DownloadTask p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
                    protected void completed(@NotNull DownloadTask downloadTask) {
                        Intrinsics.checkNotNullParameter(downloadTask, "downloadTask");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
                    public void connected(@NotNull DownloadTask p0, int i, long j, long j2) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
                    protected void error(@NotNull DownloadTask p0, @NotNull Exception p1) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
                    public void progress(@NotNull DownloadTask p0, long j, long j2) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
                    public void retry(@NotNull DownloadTask p0, @NotNull ResumeFailedCause p1) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
                    protected void started(@NotNull DownloadTask p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
                    protected void warn(@NotNull DownloadTask p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
                    public void taskEnd(@NotNull DownloadTask task, @NotNull EndCause cause, @Nullable Exception exc, @NotNull Listener1Assist.Listener1Model model) {
                        String str;
                        Intrinsics.checkNotNullParameter(task, "task");
                        Intrinsics.checkNotNullParameter(cause, "cause");
                        Intrinsics.checkNotNullParameter(model, "model");
                        super.taskEnd(task, cause, exc, model);
                        Log.i("FixCtl", "taskEnd:" + cause.name());
                        int i = FixCtl.WhenMappings.$EnumSwitchMapping$0[cause.ordinal()];
                        if (i == 1 || i == 2) {
                            File file = task.getFile();
                            String absolutePath = file != null ? file.getAbsolutePath() : null;
                            String fileMD5ToString = FileUtils.getFileMD5ToString(absolutePath);
                            Log.i("FixCtl", "cacheFixFileMd5:" + fileMD5ToString + ",fixMd5:" + fixMd5 + ",fixFilePath:" + absolutePath);
                            if (StringUtils.equalsIgnoreCase(fileMD5ToString, fixMd5)) {
                                FixCtl fixCtl = FixCtl.this;
                                File file2 = task.getFile();
                                if (file2 == null || (str = file2.getAbsolutePath()) == null) {
                                    str = "";
                                }
                                fixCtl.moveNewFixToUse(str);
                                BizCallback bizCallback = callback;
                                if (bizCallback != null) {
                                    bizCallback.onSuccess();
                                    return;
                                }
                                return;
                            }
                            FileUtils.delete(task.getFile());
                            BizCallback bizCallback2 = callback;
                            if (bizCallback2 != null) {
                                bizCallback2.onError();
                                return;
                            }
                            return;
                        }
                        FileUtils.delete(task.getFile());
                        BizCallback bizCallback3 = callback;
                        if (bizCallback3 != null) {
                            bizCallback3.onError();
                        }
                    }
                });
            }
        }
    }

    public final void useLocalDex() {
        this.hotfixFilename = "3.3.2.1.dex";
        StringBuilder sb = new StringBuilder();
        sb.append("/sdcard/");
        Values values = Values.instance;
        Intrinsics.checkNotNullExpressionValue(values, "Values.instance");
        sb.append(values.getMovieCachePath());
        sb.append(File.separator);
        sb.append("fixCache");
        sb.append(File.separator);
        String sb2 = sb.toString();
        FileUtils.isFileExists(sb2);
        String str = sb2 + this.hotfixFilename;
        Log.i("HotFix", "use local hotfixPath !");
        if (FileUtils.isFileExists(str)) {
            Log.i("HotFix", "use hotfix: " + str);
            moveNewFixToUse(str);
        }
    }

    private final String fixRootPath() {
        String str = PathUtils.getExternalAppDataPath() + File.separator + "fixCache" + File.separator;
        FileUtils.createOrExistsDir(str);
        return str;
    }

    private final boolean checkHotfixFile(String str) {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_CACHE_HOTFIX_VERSION);
        boolean commonBoolCache = SessionManager.getDefault().getCommonBoolCache(KEY_CACHE_HOTFIX_FILENAME);
        if (commonCache == null) {
            return false;
        }
        if (str != null ? str.equals(commonCache) : false) {
            return false;
        }
        return FileUtils.isFileExists(fixRootPath() + commonBoolCache);
    }

    private final DownloadTask createDownloadHotfixTask(String str, String str2, File file) {
        return new DownloadTask.Builder(str, file).setFilename(str2).setConnectionCount(1).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveNewFixToUse(String str) {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        File dir = appManager.getApp().getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
        Intrinsics.checkNotNullExpressionValue(dir, "AppManager.getAppManager…x\", Context.MODE_PRIVATE)");
        FileUtils.deleteAllInDir(dir);
        FileUtils.copyFile(str, new File(dir, this.hotfixFilename).getAbsolutePath());
    }
}
