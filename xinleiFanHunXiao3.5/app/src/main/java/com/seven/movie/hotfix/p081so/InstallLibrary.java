package com.seven.movie.hotfix.p081so;

import android.app.Activity;
import android.app.Application;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.ZipUtils;
import com.jess.arms.integration.AppManager;
import com.p048mh.movie.cipher.CryptoUtils;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.p082tk.p083so.TinkerLoadLibrary;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p134io.FilesKt__FileReadWriteKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B\u0007\b\u0016¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\nH\u0002J\b\u0010\u0012\u001a\u00020\nH\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u0018\u0010\u0014\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\nH\u0002R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/hotfix/so/InstallLibrary;", "", "soZipPath", "", "soZipMd5", "mLibraryVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", "libraryFolderPath", "canLibraryUse", "", "checkInstallLibrary", "checkLibrary", "", "callback", "Lcom/seven/movie/commonservice/common/BizCallback;", "libraryPath", "checkSo", "checkSoZip", "fetchInstallPath", "install", "installLibrary", "moveLibraryToAppSpace", "Companion", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.hotfix.so.InstallLibrary */
/* loaded from: classes12.dex */
public final class InstallLibrary {
    public static final int CHECK_CODE_DOWNLOAD_FULL_APK = 11;
    public static final int CHECK_CODE_DOWNLOAD_ZIP = 10;
    public static final int CHECK_CODE_INSTALL = 2;
    public static final int CHECK_CODE_SUCCESS = 1;
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String INSTALL_FOLDER_NAME = "armeabi-v7h";
    private String libraryFolderPath;
    private String mLibraryVersion;
    private String soZipMd5;
    private String soZipPath;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/hotfix/so/InstallLibrary$Companion;", "", "()V", "CHECK_CODE_DOWNLOAD_FULL_APK", "", "CHECK_CODE_DOWNLOAD_ZIP", "CHECK_CODE_INSTALL", "CHECK_CODE_SUCCESS", "INSTALL_FOLDER_NAME", "", "module_hotfix_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.hotfix.so.InstallLibrary$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public InstallLibrary(@NotNull String soZipPath, @NotNull String soZipMd5, @NotNull String mLibraryVersion) {
        Intrinsics.checkNotNullParameter(soZipPath, "soZipPath");
        Intrinsics.checkNotNullParameter(soZipMd5, "soZipMd5");
        Intrinsics.checkNotNullParameter(mLibraryVersion, "mLibraryVersion");
        this.soZipPath = "";
        this.soZipMd5 = "";
        this.mLibraryVersion = "";
        this.libraryFolderPath = "";
        this.soZipPath = soZipPath;
        this.soZipMd5 = soZipMd5;
        this.mLibraryVersion = mLibraryVersion;
    }

    public InstallLibrary() {
        this.soZipPath = "";
        this.soZipMd5 = "";
        this.mLibraryVersion = "";
        this.libraryFolderPath = "";
    }

    public final void checkLibrary(@Nullable final BizCallback<Boolean> bizCallback) {
        if (checkInstallLibrary()) {
            install(bizCallback);
        } else {
            new Thread(new Runnable() { // from class: com.seven.movie.hotfix.so.InstallLibrary$checkLibrary$1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean checkSoZip;
                    boolean checkSo;
                    boolean moveLibraryToAppSpace;
                    checkSoZip = InstallLibrary.this.checkSoZip();
                    if (!checkSoZip) {
                        BizCallback bizCallback2 = bizCallback;
                        if (bizCallback2 != null) {
                            bizCallback2.onError(10);
                            return;
                        }
                        return;
                    }
                    checkSo = InstallLibrary.this.checkSo();
                    if (!checkSo) {
                        BizCallback bizCallback3 = bizCallback;
                        if (bizCallback3 != null) {
                            bizCallback3.onError(10);
                            return;
                        }
                        return;
                    }
                    moveLibraryToAppSpace = InstallLibrary.this.moveLibraryToAppSpace();
                    if (!moveLibraryToAppSpace) {
                        BizCallback bizCallback4 = bizCallback;
                        if (bizCallback4 != null) {
                            bizCallback4.onError(10);
                            return;
                        }
                        return;
                    }
                    InstallLibrary.this.install(bizCallback);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void install(final BizCallback<Boolean> bizCallback) {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.hotfix.so.InstallLibrary$install$1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean installLibrary;
                    installLibrary = InstallLibrary.this.installLibrary();
                    if (installLibrary) {
                        BizCallback bizCallback2 = bizCallback;
                        if (bizCallback2 != null) {
                            bizCallback2.onSuccess();
                            return;
                        }
                        return;
                    }
                    BizCallback bizCallback3 = bizCallback;
                    if (bizCallback3 != null) {
                        bizCallback3.onError(11);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkSoZip() {
        boolean equals;
        if (!FileUtils.isFileExists(this.soZipPath)) {
            return false;
        }
        equals = StringsKt__StringsJVMKt.equals(FileUtils.getFileMD5ToString(this.soZipPath), this.soZipMd5, true);
        return equals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkSo() {
        int indexOf$default;
        File file = new File(this.soZipPath);
        String parent = file.getParent();
        String srcName = file.getName();
        Intrinsics.checkNotNullExpressionValue(srcName, "srcName");
        indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) srcName, ".", 0, false, 6, (Object) null);
        String substring = srcName.substring(0, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        this.libraryFolderPath = parent + IOUtils.DIR_SEPARATOR_UNIX + substring;
        File file2 = new File(this.libraryFolderPath);
        if (FileUtils.isDir(file2)) {
            FileUtils.deleteDir(file2);
            Timber.Tree tag = Timber.tag("LLL");
            tag.mo18i("delete library :" + this.libraryFolderPath, new Object[0]);
        }
        try {
            ZipUtils.unzipFile(file, new File(parent));
            boolean checkLibrary = checkLibrary(this.libraryFolderPath);
            Timber.Tree tag2 = Timber.tag("LLL");
            tag2.mo18i("library is ok:" + checkLibrary, new Object[0]);
            return checkLibrary;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final boolean checkLibrary(String str) {
        List<String> readLines;
        boolean z;
        boolean endsWith$default;
        boolean equals;
        List split$default;
        if (!FileUtils.isDir(str)) {
            return false;
        }
        File file = new File(str, "meta.info");
        if (!FileUtils.isFileExists(file)) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        readLines = FilesKt__FileReadWriteKt.readLines(file, Charsets.UTF_8);
        for (String str2 : readLines) {
            if (!(str2 == null || str2.length() == 0)) {
                split$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"#"}, false, 0, 6, (Object) null);
                if ((!split$default.isEmpty()) && split$default.size() == 2) {
                    linkedHashMap.put((String) split$default.get(0), (String) split$default.get(1));
                }
            }
        }
        String str3 = (String) linkedHashMap.get("version");
        Timber.Tree tag = Timber.tag("LLL");
        tag.mo18i("libraryVersion:" + str3, new Object[0]);
        if ((str3 == null || str3.length() == 0) || (!Intrinsics.areEqual(str3, this.mLibraryVersion))) {
            return false;
        }
        File[] listFiles = new File(str).listFiles();
        Intrinsics.checkNotNullExpressionValue(listFiles, "libraryFile.listFiles()");
        int length = listFiles.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            File it2 = listFiles[i];
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            String fileName = it2.getName();
            Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
            endsWith$default = StringsKt__StringsJVMKt.endsWith$default(fileName, ".so", false, 2, null);
            if (endsWith$default) {
                i2++;
                String str4 = (String) linkedHashMap.get(fileName);
                String fileMD5ToString = FileUtils.getFileMD5ToString(it2);
                Timber.Tree tag2 = Timber.tag("LLL");
                tag2.mo18i("fileName:" + fileName + " , soLibraryMd5:" + str4 + " , curSoMd5:" + fileMD5ToString, new Object[0]);
                equals = StringsKt__StringsJVMKt.equals(str4, fileMD5ToString, true);
                if (!equals) {
                    z = false;
                    break;
                }
            }
            i++;
        }
        if (!z) {
            return false;
        }
        String str5 = (String) linkedHashMap.get("so-count");
        Timber.Tree tag3 = Timber.tag("LLL");
        tag3.mo18i("libraryCount:" + str5, new Object[0]);
        return str5 != null && Integer.parseInt(str5) == i2;
    }

    public final boolean checkInstallLibrary() {
        String str = PathUtils.getInternalAppFilesPath() + File.separator + INSTALL_FOLDER_NAME;
        Timber.tag("LLL").mo18i("installPath:" + str, new Object[0]);
        if (!FileUtils.isDir(str)) {
            return false;
        }
        boolean checkLibrary = checkLibrary(str);
        Timber.tag("LLL").mo18i("libraryIsOk:" + checkLibrary, new Object[0]);
        return checkLibrary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean moveLibraryToAppSpace() {
        String fetchInstallPath = fetchInstallPath();
        if (FileUtils.isDir(fetchInstallPath)) {
            FileUtils.deleteDir(fetchInstallPath);
            Timber.Tree tag = Timber.tag("LLL");
            tag.mo18i("delete install library :" + fetchInstallPath, new Object[0]);
        }
        FileUtils.createOrExistsDir(fetchInstallPath);
        if (!FileUtils.isDir(this.libraryFolderPath)) {
            return false;
        }
        FileUtils.copyDir(this.libraryFolderPath, fetchInstallPath);
        boolean checkLibrary = checkLibrary(fetchInstallPath);
        Timber.Tree tag2 = Timber.tag("LLL");
        tag2.mo18i("check install library :" + checkLibrary, new Object[0]);
        return checkLibrary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean installLibrary() {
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
        Timber.Tree tag = Timber.tag("LLL");
        tag.mo18i("check so use: " + isLoadSo, new Object[0]);
        return isLoadSo;
    }

    private final String fetchInstallPath() {
        return PathUtils.getInternalAppFilesPath() + File.separator + INSTALL_FOLDER_NAME;
    }
}
