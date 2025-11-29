package com.seven.movie.hotfix.fix;

import android.util.Log;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$Builder;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eJ\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0002J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J,\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eJ\b\u0010\u001a\u001a\u00020\u0004H\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0006\u0010\u001d\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/seven/movie/hotfix/fix/FixCtl;", "", "()V", "hotfixFilename", "", "getHotfixFilename", "()Ljava/lang/String;", "setHotfixFilename", "(Ljava/lang/String;)V", "checkFixFile", "", "newHotfixName", "fixMd5", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "checkHotfixFile", "newHotfixVersion", "createDownloadHotfixTask", "Lcom/liulishuo/okdownload/DownloadTask;", "url", "filename", "movieFolder", "Ljava/io/File;", "downloadFixFile", "", "fixFileUrl", "fixRootPath", "moveNewFixToUse", "sourceHotFixPath", "useLocalDex", "Companion", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FixCtl {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String KEY_CACHE_HOTFIX_FILENAME = "key_cache_hotfix_filename";
    @NotNull
    public static final String KEY_CACHE_HOTFIX_VERSION = "key_cache_hotfix_version";
    @NotNull
    private String hotfixFilename = "";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/hotfix/fix/FixCtl$Companion;", "", "()V", "KEY_CACHE_HOTFIX_FILENAME", "", "KEY_CACHE_HOTFIX_VERSION", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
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

    public final boolean checkFixFile(@NotNull String str, @NotNull String str2, @Nullable BizCallback<String> bizCallback) {
        Intrinsics.checkNotNullParameter(str, "newHotfixName");
        Intrinsics.checkNotNullParameter(str2, "fixMd5");
        String fixRootPath = fixRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(fixRootPath);
        stringBuilder.append(str);
        fixRootPath = stringBuilder.toString();
        if (!FileUtils.isFileExists(fixRootPath) || StringUtils.equalsIgnoreCase(FileUtils.getFileMD5ToString(fixRootPath), str2) == null) {
            return false;
        }
        str2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(str2, "AppManager.getAppManager()");
        str2 = str2.getApp().getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
        Intrinsics.checkNotNullExpressionValue(str2, "AppManager.getAppManager…x\", Context.MODE_PRIVATE)");
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2.getAbsolutePath());
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        if (FileUtils.isFileExists(str) == null) {
            FileUtils.copyFile(fixRootPath, str);
        }
        if (bizCallback != null) {
            bizCallback.onSuccess();
        }
        return true;
    }

    public final void downloadFixFile(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull BizCallback<String> bizCallback) {
        Intrinsics.checkNotNullParameter(str, "newHotfixName");
        Intrinsics.checkNotNullParameter(str2, "fixMd5");
        Intrinsics.checkNotNullParameter(str3, "fixFileUrl");
        Intrinsics.checkNotNullParameter(bizCallback, "callback");
        if (!checkFixFile(str, str2, bizCallback)) {
            this.hotfixFilename = str;
            str = createDownloadHotfixTask(str3, this.hotfixFilename, new File(fixRootPath()));
            if (str != null) {
                str.enqueue(new FixCtl$downloadFixFile$1(this, str2, bizCallback));
            }
        }
    }

    public final void useLocalDex() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("3.1.16");
        stringBuilder.append(".1.dex");
        this.hotfixFilename = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("/sdcard/");
        Values values = Values.instance;
        Intrinsics.checkNotNullExpressionValue(values, "Values.instance");
        stringBuilder.append(values.getMovieCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("fixCache");
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        FileUtils.isFileExists(stringBuilder2);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append(this.hotfixFilename);
        stringBuilder2 = stringBuilder3.toString();
        String str = "HotFix";
        Log.i(str, "use local hotfixPath !");
        if (FileUtils.isFileExists(stringBuilder2)) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("use hotfix: ");
            stringBuilder4.append(stringBuilder2);
            Log.i(str, stringBuilder4.toString());
            moveNewFixToUse(stringBuilder2);
        }
    }

    private final String fixRootPath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppDataPath());
        stringBuilder.append(File.separator);
        stringBuilder.append("fixCache");
        stringBuilder.append(File.separator);
        String stringBuilder2 = stringBuilder.toString();
        FileUtils.createOrExistsDir(stringBuilder2);
        return stringBuilder2;
    }

    private final boolean checkHotfixFile(String str) {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_CACHE_HOTFIX_VERSION);
        boolean commonBoolCache = SessionManager.getDefault().getCommonBoolCache(KEY_CACHE_HOTFIX_FILENAME);
        if (commonCache == null) {
            return false;
        }
        if ((str != null ? str.equals(commonCache) : null) != null) {
            return false;
        }
        str = new StringBuilder();
        str.append(fixRootPath());
        str.append(commonBoolCache);
        return FileUtils.isFileExists(str.toString());
    }

    private final DownloadTask createDownloadHotfixTask(String str, String str2, File file) {
        return new DownloadTask$Builder(str, file).setFilename(str2).setConnectionCount(1).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }

    private final void moveNewFixToUse(String str) {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        File dir = appManager.getApp().getDir(ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH, 0);
        Intrinsics.checkNotNullExpressionValue(dir, "AppManager.getAppManager…x\", Context.MODE_PRIVATE)");
        FileUtils.deleteAllInDir(dir);
        FileUtils.copyFile(str, new File(dir, this.hotfixFilename).getAbsolutePath());
    }
}
