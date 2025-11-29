package com.tencent.tinker.lib.util;

import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.commons.util.IOHelper;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.lib.tinker.Tinker;
import com.tencent.tinker.lib.tinker.TinkerInstaller;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* loaded from: classes3.dex */
public class UpgradePatchRetry {
    private static final String RETRY_COUNT_PROPERTY = "times";
    private static final String RETRY_FILE_MD5_PROPERTY = "md5";
    private static final String RETRY_INFO_NAME = "patch.retry";
    private static final int RETRY_MAX_COUNT = 20;
    private static final String TAG = "Tinker.UpgradePatchRetry";
    private static final String TEMP_PATCH_NAME = "temp.apk";
    private static UpgradePatchRetry sInstance;
    private Context context;
    private boolean isRetryEnable = true;
    private int maxRetryCount = 20;
    private File retryInfoFile;
    private File tempPatchFile;

    public UpgradePatchRetry(Context context) {
        this.retryInfoFile = null;
        this.tempPatchFile = null;
        this.context = null;
        this.context = context;
        this.retryInfoFile = new File(SharePatchFileUtil.getPatchTempDirectory(context), RETRY_INFO_NAME);
        this.tempPatchFile = new File(SharePatchFileUtil.getPatchTempDirectory(context), TEMP_PATCH_NAME);
    }

    public static UpgradePatchRetry getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new UpgradePatchRetry(context);
        }
        return sInstance;
    }

    public void setRetryEnable(boolean z) {
        this.isRetryEnable = z;
    }

    public void setMaxRetryCount(int i) {
        if (i <= 0) {
            TinkerLog.m26427e(TAG, "max count must large than 0", new Object[0]);
        } else {
            this.maxRetryCount = i;
        }
    }

    public boolean onPatchRetryLoad() {
        if (!this.isRetryEnable) {
            TinkerLog.m26424w(TAG, "onPatchRetryLoad retry disabled, just return", new Object[0]);
            return false;
        } else if (!Tinker.with(this.context).isMainProcess()) {
            TinkerLog.m26424w(TAG, "onPatchRetryLoad retry is not main process, just return", new Object[0]);
            return false;
        } else if (!this.retryInfoFile.exists()) {
            TinkerLog.m26424w(TAG, "onPatchRetryLoad retry info not exist, just return", new Object[0]);
            return false;
        } else if (TinkerServiceInternals.isTinkerPatchServiceRunning(this.context)) {
            TinkerLog.m26424w(TAG, "onPatchRetryLoad tinker service is running, just return", new Object[0]);
            return false;
        } else {
            String absolutePath = this.tempPatchFile.getAbsolutePath();
            if (absolutePath == null || !new File(absolutePath).exists()) {
                TinkerLog.m26424w(TAG, "onPatchRetryLoad patch file: %s is not exist, just return", absolutePath);
                return false;
            }
            TinkerLog.m26424w(TAG, "onPatchRetryLoad patch file: %s is exist, retry to patch", absolutePath);
            TinkerInstaller.onReceiveUpgradePatch(this.context, absolutePath);
            return true;
        }
    }

    public void onPatchServiceStart(Intent intent) {
        RetryInfo retryInfo;
        if (!this.isRetryEnable) {
            TinkerLog.m26424w(TAG, "onPatchServiceStart retry disabled, just return", new Object[0]);
        } else if (intent == null) {
            TinkerLog.m26427e(TAG, "onPatchServiceStart intent is null, just return", new Object[0]);
        } else {
            String patchPathExtra = TinkerPatchService.getPatchPathExtra(intent);
            if (patchPathExtra == null) {
                TinkerLog.m26424w(TAG, "onPatchServiceStart patch path is null, just return", new Object[0]);
                return;
            }
            File file = new File(patchPathExtra);
            String md5 = SharePatchFileUtil.getMD5(file);
            if (md5 == null) {
                TinkerLog.m26424w(TAG, "onPatchServiceStart patch md5 is null, just return", new Object[0]);
                return;
            }
            if (this.retryInfoFile.exists()) {
                retryInfo = RetryInfo.readRetryProperty(this.retryInfoFile);
                if (retryInfo.md5 == null || retryInfo.times == null || !md5.equals(retryInfo.md5)) {
                    copyToTempFile(file);
                    retryInfo.md5 = md5;
                    retryInfo.times = "1";
                } else {
                    int parseInt = Integer.parseInt(retryInfo.times);
                    if (parseInt >= this.maxRetryCount) {
                        SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
                        TinkerLog.m26424w(TAG, "onPatchServiceStart retry more than max count, delete retry info file!", new Object[0]);
                        return;
                    }
                    retryInfo.times = String.valueOf(parseInt + 1);
                }
            } else {
                copyToTempFile(file);
                retryInfo = new RetryInfo(md5, "1");
            }
            RetryInfo.writeRetryProperty(this.retryInfoFile, retryInfo);
        }
    }

    public boolean onPatchListenerCheck(String str) {
        int parseInt;
        if (!this.isRetryEnable) {
            TinkerLog.m26424w(TAG, "onPatchListenerCheck retry disabled, just return", new Object[0]);
            return true;
        } else if (!this.retryInfoFile.exists()) {
            TinkerLog.m26424w(TAG, "onPatchListenerCheck retry file is not exist, just return", new Object[0]);
            return true;
        } else if (str == null) {
            TinkerLog.m26424w(TAG, "onPatchListenerCheck md5 is null, just return", new Object[0]);
            return true;
        } else {
            RetryInfo readRetryProperty = RetryInfo.readRetryProperty(this.retryInfoFile);
            if (!str.equals(readRetryProperty.md5) || (parseInt = Integer.parseInt(readRetryProperty.times)) < this.maxRetryCount) {
                return true;
            }
            TinkerLog.m26424w(TAG, "onPatchListenerCheck, retry count %d must exceed than max retry count", Integer.valueOf(parseInt));
            SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
            return false;
        }
    }

    public boolean onPatchResetMaxCheck(String str) {
        if (!this.isRetryEnable) {
            TinkerLog.m26424w(TAG, "onPatchResetMaxCheck retry disabled, just return", new Object[0]);
            return true;
        } else if (!this.retryInfoFile.exists()) {
            TinkerLog.m26424w(TAG, "onPatchResetMaxCheck retry file is not exist, just return", new Object[0]);
            return true;
        } else if (str == null) {
            TinkerLog.m26424w(TAG, "onPatchResetMaxCheck md5 is null, just return", new Object[0]);
            return true;
        } else {
            RetryInfo readRetryProperty = RetryInfo.readRetryProperty(this.retryInfoFile);
            if (str.equals(readRetryProperty.md5)) {
                TinkerLog.m26426i(TAG, "onPatchResetMaxCheck, reset max check to 1", new Object[0]);
                readRetryProperty.times = "1";
                RetryInfo.writeRetryProperty(this.retryInfoFile, readRetryProperty);
            }
            return true;
        }
    }

    public void onPatchServiceResult() {
        if (!this.isRetryEnable) {
            TinkerLog.m26424w(TAG, "onPatchServiceResult retry disabled, just return", new Object[0]);
        } else if (this.tempPatchFile.exists()) {
            SharePatchFileUtil.safeDeleteFile(this.tempPatchFile);
        }
    }

    private void copyToTempFile(File file) {
        if (!file.getAbsolutePath().equals(this.tempPatchFile.getAbsolutePath())) {
            TinkerLog.m26424w(TAG, "try copy file: %s to %s", file.getAbsolutePath(), this.tempPatchFile.getAbsolutePath());
            try {
                SharePatchFileUtil.copyFileUsingStream(file, this.tempPatchFile);
            } catch (IOException unused) {
                TinkerLog.m26427e(TAG, "fail to copy file: %s to %s", file.getAbsolutePath(), this.tempPatchFile.getAbsolutePath());
            }
        }
    }

    /* loaded from: classes2.dex */
    static class RetryInfo {
        String md5;
        String times;

        RetryInfo(String str, String str2) {
            this.md5 = str;
            this.times = str2;
        }

        static RetryInfo readRetryProperty(File file) {
            Throwable th;
            FileInputStream fileInputStream;
            String str;
            IOException e;
            Properties properties = new Properties();
            String str2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        properties.load(fileInputStream);
                        str = properties.getProperty(UpgradePatchRetry.RETRY_FILE_MD5_PROPERTY);
                    } catch (IOException e2) {
                        e = e2;
                        str = null;
                    }
                    try {
                        str2 = properties.getProperty(UpgradePatchRetry.RETRY_COUNT_PROPERTY);
                    } catch (IOException e3) {
                        e = e3;
                        TinkerLog.m26427e(UpgradePatchRetry.TAG, "fail to readRetryProperty:" + e, new Object[0]);
                        IOHelper.closeQuietly(fileInputStream);
                        return new RetryInfo(str, str2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOHelper.closeQuietly(fileInputStream);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                str = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                IOHelper.closeQuietly(fileInputStream);
                throw th;
            }
            IOHelper.closeQuietly(fileInputStream);
            return new RetryInfo(str, str2);
        }

        static void writeRetryProperty(File file, RetryInfo retryInfo) {
            Throwable th;
            Exception e;
            FileOutputStream fileOutputStream;
            if (retryInfo != null) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                Properties properties = new Properties();
                properties.put(UpgradePatchRetry.RETRY_FILE_MD5_PROPERTY, retryInfo.md5);
                properties.put(UpgradePatchRetry.RETRY_COUNT_PROPERTY, retryInfo.times);
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(file, false);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    properties.store(fileOutputStream, (String) null);
                    IOHelper.closeQuietly(fileOutputStream);
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream2 = fileOutputStream;
                    TinkerLog.printErrStackTrace(UpgradePatchRetry.TAG, e, "retry write property fail", new Object[0]);
                    IOHelper.closeQuietly(fileOutputStream2);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    IOHelper.closeQuietly(fileOutputStream2);
                    throw th;
                }
            }
        }
    }
}
