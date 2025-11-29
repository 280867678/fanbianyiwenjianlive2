package com.seven.movie.hotfix.so;

import android.app.Application;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.ZipUtils;
import com.jess.arms.integration.AppManager;
import com.mh.movie.cipher.CryptoUtils;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.tk.so.TinkerLoadLibrary;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eJ\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002J\b\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/seven/movie/hotfix/so/InstallLibrary;", "", "soZipPath", "", "soZipMd5", "mLibraryVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libraryFolderPath", "canLibraryUse", "", "checkInstallLibrary", "checkLibrary", "", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "libraryPath", "checkSo", "checkSoZip", "fetchInstallPath", "install", "installLibrary", "moveLibraryToAppSpace", "Companion", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class InstallLibrary {
    public static final int CHECK_CODE_DOWNLOAD_FULL_APK = 11;
    public static final int CHECK_CODE_DOWNLOAD_ZIP = 10;
    public static final int CHECK_CODE_SUCCESS = 1;
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String INSTALL_FOLDER_NAME = "armeabi-v7h";
    private String libraryFolderPath;
    private String mLibraryVersion;
    private String soZipMd5;
    private String soZipPath;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/hotfix/so/InstallLibrary$Companion;", "", "()V", "CHECK_CODE_DOWNLOAD_FULL_APK", "", "CHECK_CODE_DOWNLOAD_ZIP", "CHECK_CODE_SUCCESS", "INSTALL_FOLDER_NAME", "", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    public InstallLibrary(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "soZipPath");
        Intrinsics.checkNotNullParameter(str2, "soZipMd5");
        Intrinsics.checkNotNullParameter(str3, "mLibraryVersion");
        String str4 = "";
        this.soZipPath = str4;
        this.soZipMd5 = str4;
        this.mLibraryVersion = str4;
        this.libraryFolderPath = str4;
        this.soZipPath = str;
        this.soZipMd5 = str2;
        this.mLibraryVersion = str3;
    }

    public final void checkLibrary(@Nullable BizCallback<Boolean> bizCallback) {
        if (checkInstallLibrary()) {
            install(bizCallback);
        } else {
            new Thread(new InstallLibrary$checkLibrary$1(this, bizCallback)).start();
        }
    }

    private final void install(BizCallback<Boolean> bizCallback) {
        if (installLibrary()) {
            if (canLibraryUse()) {
                if (bizCallback != null) {
                    bizCallback.onSuccess();
                }
            } else if (bizCallback != null) {
                bizCallback.onError(11);
            }
            return;
        }
        if (bizCallback != null) {
            bizCallback.onError(11);
        }
    }

    private final boolean checkSoZip() {
        if (FileUtils.isFileExists(this.soZipPath) && StringsKt.equals(FileUtils.getFileMD5ToString(this.soZipPath), this.soZipMd5, true)) {
            return true;
        }
        return false;
    }

    private final boolean checkSo() {
        File file = new File(this.soZipPath);
        String parent = file.getParent();
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "srcName");
        String substring = name.substring(0, StringsKt.indexOf$default(name, ".", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent);
        stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
        stringBuilder.append(substring);
        this.libraryFolderPath = stringBuilder.toString();
        File file2 = new File(this.libraryFolderPath);
        String str = "LLL";
        if (FileUtils.isDir(file2)) {
            FileUtils.deleteDir(file2);
            Tree tag = Timber.tag(str);
            stringBuilder = new StringBuilder();
            stringBuilder.append("delete library :");
            stringBuilder.append(this.libraryFolderPath);
            tag.i(stringBuilder.toString(), new Object[0]);
        }
        try {
            ZipUtils.unzipFile(file, new File(parent));
            boolean checkLibrary = checkLibrary(this.libraryFolderPath);
            Tree tag2 = Timber.tag(str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("library is ok:");
            stringBuilder2.append(checkLibrary);
            tag2.i(stringBuilder2.toString(), new Object[0]);
            return checkLibrary;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final boolean checkLibrary(String str) {
        if (!FileUtils.isDir(str)) {
            return false;
        }
        File file = new File(str, "meta.info");
        if (!FileUtils.isFileExists(file)) {
            return false;
        }
        Object obj;
        int i;
        String str2;
        String fileMD5ToString;
        Map linkedHashMap = new LinkedHashMap();
        for (String str3 : FilesKt.readLines(file, Charsets.UTF_8)) {
            Object obj2;
            List split$default;
            if (str3 != null) {
                if (str3.length() != 0) {
                    obj2 = null;
                    if (obj2 == null) {
                        split$default = StringsKt.split$default(str3, new String[]{"#"}, false, 0, 6, null);
                        if ((split$default.isEmpty() ^ 1) != 0 && split$default.size() == 2) {
                            linkedHashMap.put((String) split$default.get(0), (String) split$default.get(1));
                        }
                    }
                }
            }
            obj2 = 1;
            if (obj2 == null) {
                split$default = StringsKt.split$default(str3, new String[]{"#"}, false, 0, 6, null);
                linkedHashMap.put((String) split$default.get(0), (String) split$default.get(1));
            }
        }
        String str4 = (String) linkedHashMap.get("version");
        String str5 = "LLL";
        Tree tag = Timber.tag(str5);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("libraryVersion:");
        stringBuilder.append(str4);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (str4 != null) {
            if (str4.length() != 0) {
                obj = null;
                if (obj == null || (Intrinsics.areEqual(str4, this.mLibraryVersion) ^ 1) != 0) {
                    return false;
                }
                str = new File(str).listFiles();
                Intrinsics.checkNotNullExpressionValue(str, "libraryFile.listFiles()");
                i = 0;
                for (File file2 : str) {
                    String name;
                    Intrinsics.checkNotNullExpressionValue(file2, "it");
                    name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "fileName");
                    if (StringsKt.endsWith$default(name, ".so", false, 2, null)) {
                        i++;
                        str2 = (String) linkedHashMap.get(name);
                        fileMD5ToString = FileUtils.getFileMD5ToString(file2);
                        Tree tag2 = Timber.tag(str5);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("fileName:");
                        stringBuilder2.append(name);
                        stringBuilder2.append(" , soLibraryMd5:");
                        stringBuilder2.append(str2);
                        stringBuilder2.append(" , curSoMd5:");
                        stringBuilder2.append(fileMD5ToString);
                        tag2.i(stringBuilder2.toString(), new Object[0]);
                        if (!StringsKt.equals(str2, fileMD5ToString, true)) {
                            str = null;
                            break;
                        }
                    }
                }
                str = true;
                if (str == null) {
                    return false;
                }
                str = (String) linkedHashMap.get("so-count");
                Tree tag3 = Timber.tag(str5);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("libraryCount:");
                stringBuilder3.append(str);
                tag3.i(stringBuilder3.toString(), new Object[0]);
                if (str != null) {
                    if (Integer.parseInt(str) != i) {
                        return true;
                    }
                }
                return false;
            }
        }
        obj = 1;
        if (obj == null) {
            return false;
        }
        str = new File(str).listFiles();
        Intrinsics.checkNotNullExpressionValue(str, "libraryFile.listFiles()");
        i = 0;
        for (File file22 : str) {
            Intrinsics.checkNotNullExpressionValue(file22, "it");
            name = file22.getName();
            Intrinsics.checkNotNullExpressionValue(name, "fileName");
            if (StringsKt.endsWith$default(name, ".so", false, 2, null)) {
                i++;
                str2 = (String) linkedHashMap.get(name);
                fileMD5ToString = FileUtils.getFileMD5ToString(file22);
                Tree tag22 = Timber.tag(str5);
                StringBuilder stringBuilder22 = new StringBuilder();
                stringBuilder22.append("fileName:");
                stringBuilder22.append(name);
                stringBuilder22.append(" , soLibraryMd5:");
                stringBuilder22.append(str2);
                stringBuilder22.append(" , curSoMd5:");
                stringBuilder22.append(fileMD5ToString);
                tag22.i(stringBuilder22.toString(), new Object[0]);
                if (!StringsKt.equals(str2, fileMD5ToString, true)) {
                    str = null;
                    break;
                }
            }
        }
        str = true;
        if (str == null) {
            return false;
        }
        str = (String) linkedHashMap.get("so-count");
        Tree tag32 = Timber.tag(str5);
        StringBuilder stringBuilder32 = new StringBuilder();
        stringBuilder32.append("libraryCount:");
        stringBuilder32.append(str);
        tag32.i(stringBuilder32.toString(), new Object[0]);
        if (str != null) {
            if (Integer.parseInt(str) != i) {
                return true;
            }
        }
        return false;
    }

    private final boolean checkInstallLibrary() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getInternalAppFilesPath());
        stringBuilder.append(File.separator);
        stringBuilder.append(INSTALL_FOLDER_NAME);
        String stringBuilder2 = stringBuilder.toString();
        String str = "LLL";
        Tree tag = Timber.tag(str);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("installPath:");
        stringBuilder3.append(stringBuilder2);
        tag.i(stringBuilder3.toString(), new Object[0]);
        if (!FileUtils.isDir(stringBuilder2)) {
            return false;
        }
        boolean checkLibrary = checkLibrary(stringBuilder2);
        Tree tag2 = Timber.tag(str);
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("libraryIsOk:");
        stringBuilder4.append(checkLibrary);
        tag2.i(stringBuilder4.toString(), new Object[0]);
        return checkLibrary;
    }

    private final boolean moveLibraryToAppSpace() {
        String fetchInstallPath = fetchInstallPath();
        String str = "LLL";
        if (FileUtils.isDir(fetchInstallPath)) {
            FileUtils.deleteDir(fetchInstallPath);
            Tree tag = Timber.tag(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("delete install library :");
            stringBuilder.append(fetchInstallPath);
            tag.i(stringBuilder.toString(), new Object[0]);
        }
        FileUtils.createOrExistsDir(fetchInstallPath);
        if (!FileUtils.isDir(this.libraryFolderPath)) {
            return false;
        }
        FileUtils.copyDir(this.libraryFolderPath, fetchInstallPath);
        boolean checkLibrary = checkLibrary(fetchInstallPath);
        tag = Timber.tag(str);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("check install library :");
        stringBuilder2.append(checkLibrary);
        tag.i(stringBuilder2.toString(), new Object[0]);
        return checkLibrary;
    }

    private final boolean installLibrary() {
        String fetchInstallPath = fetchInstallPath();
        try {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Application app = appManager.getApp();
            Intrinsics.checkNotNullExpressionValue(app, "AppManager.getAppManager().app");
            TinkerLoadLibrary.installNativeLibraryPath(app.getClassLoader(), new File(fetchInstallPath));
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private final boolean canLibraryUse() {
        CryptoUtils.loadSo();
        boolean isLoadSo = CryptoUtils.isLoadSo();
        Tree tag = Timber.tag("LLL");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("check so use: ");
        stringBuilder.append(isLoadSo);
        tag.i(stringBuilder.toString(), new Object[0]);
        return false;
    }

    private final String fetchInstallPath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getInternalAppFilesPath());
        stringBuilder.append(File.separator);
        stringBuilder.append(INSTALL_FOLDER_NAME);
        return stringBuilder.toString();
    }
}
