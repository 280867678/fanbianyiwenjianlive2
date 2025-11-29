package com.tencent.tinker.lib.tinker;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class TinkerLoadResult {
    private static final String TAG = "Tinker.TinkerLoadResult";
    public long costTime;
    public String currentVersion;
    public File dexDirectory;
    public HashMap<String, String> dexes;
    public File libraryDirectory;
    public HashMap<String, String> libs;
    public int loadCode;
    public String oatDir;
    public HashMap<String, String> packageConfig;
    public SharePatchInfo patchInfo;
    public File patchVersionDirectory;
    public File patchVersionFile;
    public File resourceDirectory;
    public File resourceFile;
    public boolean systemOTA;
    public boolean useInterpretMode;
    public boolean versionChanged;

    public boolean parseTinkerResult(Context context, Intent intent) {
        File file;
        File file2;
        String str;
        Tinker with = Tinker.with(context);
        this.loadCode = ShareIntentUtil.getIntentReturnCode(intent);
        this.costTime = ShareIntentUtil.getIntentPatchCostTime(intent);
        this.systemOTA = ShareIntentUtil.getBooleanExtra(intent, ShareIntentUtil.INTENT_PATCH_SYSTEM_OTA, false);
        this.oatDir = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_OAT_DIR);
        this.useInterpretMode = ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH.equals(this.oatDir);
        boolean isMainProcess = with.isMainProcess();
        TinkerLog.m26426i(TAG, "parseTinkerResult loadCode:%d, process name:%s, main process:%b, systemOTA:%b, fingerPrint:%s, oatDir:%s, useInterpretMode:%b", Integer.valueOf(this.loadCode), ShareTinkerInternals.getProcessName(context), Boolean.valueOf(isMainProcess), Boolean.valueOf(this.systemOTA), Build.FINGERPRINT, this.oatDir, Boolean.valueOf(this.useInterpretMode));
        String stringExtra = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_OLD_VERSION);
        String stringExtra2 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_NEW_VERSION);
        File patchDirectory = with.getPatchDirectory();
        File patchInfoFile = with.getPatchInfoFile();
        if (stringExtra == null || stringExtra2 == null) {
            file2 = patchInfoFile;
            file = patchDirectory;
            str = stringExtra2;
        } else {
            if (isMainProcess) {
                this.currentVersion = stringExtra2;
            } else {
                this.currentVersion = stringExtra;
            }
            TinkerLog.m26426i(TAG, "parseTinkerResult oldVersion:%s, newVersion:%s, current:%s", stringExtra, stringExtra2, this.currentVersion);
            String patchVersionDirectory = SharePatchFileUtil.getPatchVersionDirectory(this.currentVersion);
            if (!ShareTinkerInternals.isNullOrNil(patchVersionDirectory)) {
                this.patchVersionDirectory = new File(patchDirectory.getAbsolutePath() + "/" + patchVersionDirectory);
                this.patchVersionFile = new File(this.patchVersionDirectory.getAbsolutePath(), SharePatchFileUtil.getPatchVersionFile(this.currentVersion));
                this.dexDirectory = new File(this.patchVersionDirectory, ShareConstants.DEX_PATH);
                this.libraryDirectory = new File(this.patchVersionDirectory, "lib");
                this.resourceDirectory = new File(this.patchVersionDirectory, ShareConstants.RES_PATH);
                this.resourceFile = new File(this.resourceDirectory, ShareConstants.RES_NAME);
            }
            file2 = patchInfoFile;
            file = patchDirectory;
            this.patchInfo = new SharePatchInfo(stringExtra, stringExtra2, ShareIntentUtil.getBooleanExtra(intent, ShareIntentUtil.INTENT_IS_PROTECTED_APP, false), false, Build.FINGERPRINT, this.oatDir);
            str = stringExtra2;
            this.versionChanged = !stringExtra.equals(str);
        }
        Throwable intentPatchException = ShareIntentUtil.getIntentPatchException(intent);
        if (intentPatchException != null) {
            TinkerLog.m26426i(TAG, "Tinker load have exception loadCode:%d", Integer.valueOf(this.loadCode));
            int i = this.loadCode;
            int i2 = -1;
            if (i == -25) {
                i2 = -4;
            } else if (i == -23) {
                i2 = -3;
            } else if (i != -20 && i == -14) {
                i2 = -2;
            }
            with.getLoadReporter().onLoadException(intentPatchException, i2);
            return false;
        }
        int i3 = this.loadCode;
        if (i3 != -10000) {
            if (i3 == -24) {
                File file3 = this.resourceFile;
                if (file3 != null) {
                    TinkerLog.m26427e(TAG, "patch resource file md5 is mismatch: %s", file3.getAbsolutePath());
                    with.getLoadReporter().onLoadFileMd5Mismatch(this.resourceFile, 6);
                } else {
                    TinkerLog.m26427e(TAG, "resource file md5 mismatch, but patch resource file not found!", new Object[0]);
                    throw new TinkerRuntimeException("resource file md5 mismatch, but patch resource file not found!");
                }
            } else if (i3 != -22) {
                if (i3 != -21) {
                    switch (i3) {
                        case ShareConstants.ERROR_LOAD_PATCH_REWRITE_PATCH_INFO_FAIL /* -19 */:
                            TinkerLog.m26426i(TAG, "rewrite patch info file corrupted", new Object[0]);
                            with.getLoadReporter().onLoadPatchInfoCorrupted(stringExtra, str, file2);
                            break;
                        case ShareConstants.ERROR_LOAD_PATCH_VERSION_LIB_FILE_NOT_EXIST /* -18 */:
                            String stringExtra3 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_LIB_PATH);
                            if (stringExtra3 != null) {
                                TinkerLog.m26427e(TAG, "patch lib file not found:%s", stringExtra3);
                                with.getLoadReporter().onLoadFileNotFound(new File(stringExtra3), 5, false);
                                break;
                            } else {
                                TinkerLog.m26427e(TAG, "patch lib file not found, but path is null!!!!", new Object[0]);
                                throw new TinkerRuntimeException("patch lib file not found, but path is null!!!!");
                            }
                        case ShareConstants.ERROR_LOAD_PATCH_VERSION_LIB_DIRECTORY_NOT_EXIST /* -17 */:
                            if (this.patchVersionDirectory != null) {
                                TinkerLog.m26427e(TAG, "patch lib file directory not found:%s", this.libraryDirectory.getAbsolutePath());
                                with.getLoadReporter().onLoadFileNotFound(this.libraryDirectory, 5, true);
                                break;
                            } else {
                                TinkerLog.m26427e(TAG, "patch lib file directory not found, warning why the path is null!!!!", new Object[0]);
                                throw new TinkerRuntimeException("patch lib file directory not found, warning why the path is null!!!!");
                            }
                        case -16:
                            with.getLoadReporter().onLoadInterpret(2, ShareIntentUtil.getIntentInterpretException(intent));
                            break;
                        case -15:
                            with.getLoadReporter().onLoadInterpret(1, ShareIntentUtil.getIntentInterpretException(intent));
                            break;
                        default:
                            switch (i3) {
                                case -13:
                                    String stringExtra4 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISMATCH_DEX_PATH);
                                    if (stringExtra4 != null) {
                                        TinkerLog.m26427e(TAG, "patch dex file md5 is mismatch: %s", stringExtra4);
                                        with.getLoadReporter().onLoadFileMd5Mismatch(new File(stringExtra4), 3);
                                        break;
                                    } else {
                                        TinkerLog.m26427e(TAG, "patch dex file md5 is mismatch, but path is null!!!!", new Object[0]);
                                        throw new TinkerRuntimeException("patch dex file md5 is mismatch, but path is null!!!!");
                                    }
                                case -12:
                                    TinkerLog.m26427e(TAG, "patch dex load fail, classloader is null", new Object[0]);
                                    break;
                                case -11:
                                    String stringExtra5 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                                    if (stringExtra5 != null) {
                                        TinkerLog.m26427e(TAG, "patch dex opt file not found:%s", stringExtra5);
                                        with.getLoadReporter().onLoadFileNotFound(new File(stringExtra5), 4, false);
                                        break;
                                    } else {
                                        TinkerLog.m26427e(TAG, "patch dex opt file not found, but path is null!!!!", new Object[0]);
                                        throw new TinkerRuntimeException("patch dex opt file not found, but path is null!!!!");
                                    }
                                case -10:
                                    String stringExtra6 = ShareIntentUtil.getStringExtra(intent, ShareIntentUtil.INTENT_PATCH_MISSING_DEX_PATH);
                                    if (stringExtra6 != null) {
                                        TinkerLog.m26427e(TAG, "patch dex file not found:%s", stringExtra6);
                                        with.getLoadReporter().onLoadFileNotFound(new File(stringExtra6), 3, false);
                                        break;
                                    } else {
                                        TinkerLog.m26427e(TAG, "patch dex file not found, but path is null!!!!", new Object[0]);
                                        throw new TinkerRuntimeException("patch dex file not found, but path is null!!!!");
                                    }
                                case -9:
                                    File file4 = this.dexDirectory;
                                    if (file4 != null) {
                                        TinkerLog.m26427e(TAG, "patch dex file directory not found:%s", file4.getAbsolutePath());
                                        with.getLoadReporter().onLoadFileNotFound(this.dexDirectory, 3, true);
                                        break;
                                    } else {
                                        TinkerLog.m26427e(TAG, "patch dex file directory not found, warning why the path is null!!!!", new Object[0]);
                                        throw new TinkerRuntimeException("patch dex file directory not found, warning why the path is null!!!!");
                                    }
                                case -8:
                                    TinkerLog.m26426i(TAG, "patch package check fail", new Object[0]);
                                    if (this.patchVersionFile != null) {
                                        with.getLoadReporter().onLoadPackageCheckFail(this.patchVersionFile, intent.getIntExtra(ShareIntentUtil.INTENT_PATCH_PACKAGE_PATCH_CHECK, ShareConstants.ERROR_LOAD_GET_INTENT_FAIL));
                                        break;
                                    } else {
                                        throw new TinkerRuntimeException("error patch package check fail , but file is null");
                                    }
                                case -7:
                                    TinkerLog.m26427e(TAG, "patch version file not found, current version:%s", this.currentVersion);
                                    if (this.patchVersionFile != null) {
                                        with.getLoadReporter().onLoadFileNotFound(this.patchVersionFile, 1, false);
                                        break;
                                    } else {
                                        throw new TinkerRuntimeException("error load patch version file not exist, but file is null");
                                    }
                                case -6:
                                    TinkerLog.m26427e(TAG, "patch version directory not found, current version:%s", this.currentVersion);
                                    with.getLoadReporter().onLoadFileNotFound(this.patchVersionDirectory, 1, true);
                                    break;
                                case -5:
                                    TinkerLog.m26427e(TAG, "path info blank, wait main process to restart", new Object[0]);
                                    break;
                                case -4:
                                    TinkerLog.m26427e(TAG, "path info corrupted", new Object[0]);
                                    with.getLoadReporter().onLoadPatchInfoCorrupted(stringExtra, str, file2);
                                    break;
                                case -3:
                                case -2:
                                    TinkerLog.m26424w(TAG, "can't find patch file, is ok, just return", new Object[0]);
                                    break;
                                case -1:
                                    TinkerLog.m26424w(TAG, "tinker is disable, just return", new Object[0]);
                                    break;
                                case 0:
                                    TinkerLog.m26426i(TAG, "oh yeah, tinker load all success", new Object[0]);
                                    with.setTinkerLoaded(true);
                                    this.dexes = ShareIntentUtil.getIntentPatchDexPaths(intent);
                                    this.libs = ShareIntentUtil.getIntentPatchLibsPaths(intent);
                                    this.packageConfig = ShareIntentUtil.getIntentPackageConfig(intent);
                                    if (this.useInterpretMode) {
                                        with.getLoadReporter().onLoadInterpret(0, null);
                                    }
                                    if (isMainProcess && this.versionChanged) {
                                        with.getLoadReporter().onLoadPatchVersionChanged(stringExtra, str, file, this.patchVersionDirectory.getName());
                                    }
                                    return true;
                            }
                    }
                } else if (this.patchVersionDirectory != null) {
                    TinkerLog.m26427e(TAG, "patch resource file directory not found:%s", this.resourceDirectory.getAbsolutePath());
                    with.getLoadReporter().onLoadFileNotFound(this.resourceDirectory, 6, true);
                } else {
                    TinkerLog.m26427e(TAG, "patch resource file directory not found, warning why the path is null!!!!", new Object[0]);
                    throw new TinkerRuntimeException("patch resource file directory not found, warning why the path is null!!!!");
                }
            } else if (this.patchVersionDirectory != null) {
                TinkerLog.m26427e(TAG, "patch resource file not found:%s", this.resourceFile.getAbsolutePath());
                with.getLoadReporter().onLoadFileNotFound(this.resourceFile, 6, false);
            } else {
                TinkerLog.m26427e(TAG, "patch resource file not found, warning why the path is null!!!!", new Object[0]);
                throw new TinkerRuntimeException("patch resource file not found, warning why the path is null!!!!");
            }
            return false;
        }
        TinkerLog.m26427e(TAG, "can't get the right intent return code", new Object[0]);
        throw new TinkerRuntimeException("can't get the right intent return code");
    }

    public String getPackageConfigByName(String str) {
        HashMap<String, String> hashMap = this.packageConfig;
        if (hashMap != null) {
            return hashMap.get(str);
        }
        return null;
    }
}
