package com.lody.virtual.p369os;

import android.content.Context;
import android.os.Build;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.helper.utils.EncodeUtils;
import com.lody.virtual.helper.utils.FileUtils;
import com.lody.virtual.helper.utils.VLog;
import java.io.File;

/* renamed from: com.lody.virtual.os.VEnvironment */
/* loaded from: classes2.dex */
public class VEnvironment {
    public static final File DALVIK_CACHE_DIRECTORY;
    public static final File DATA_DIRECTORY;
    public static final File ROOT;
    public static final String TAG = "VEnvironment";
    public static final File USER_DIRECTORY;

    static {
        File file = new File(new File(getContext().getApplicationInfo().dataDir), "virtual");
        ensureCreated(file);
        ROOT = file;
        File file2 = new File(ROOT, "data");
        ensureCreated(file2);
        DATA_DIRECTORY = file2;
        File file3 = new File(DATA_DIRECTORY, "user");
        ensureCreated(file3);
        USER_DIRECTORY = file3;
        File file4 = new File(ROOT, "opt");
        ensureCreated(file4);
        DALVIK_CACHE_DIRECTORY = file4;
    }

    public static File ensureCreated(File file) {
        if (!file.exists() && !file.mkdirs()) {
            VLog.m8609w(TAG, "Unable to create the directory: %s.", file.getPath());
        }
        return file;
    }

    public static File getAccountConfigFile() {
        return new File(getSystemSecureDirectory(), "account-list.ini");
    }

    public static File getAppLibDirectory(String str) {
        File file = new File(getDataAppPackageDirectory(str), "lib");
        ensureCreated(file);
        return file;
    }

    public static File getBakPackageListFile() {
        return new File(getSystemSecureDirectory(), "packages.ini.bak");
    }

    public static File getBakUidListFile() {
        return new File(getSystemSecureDirectory(), "uid-list.ini.bak");
    }

    public static Context getContext() {
        return VirtualCore.get().getContext();
    }

    public static File getDalvikCacheDirectory() {
        return DALVIK_CACHE_DIRECTORY;
    }

    public static File getDataAppDirectory() {
        File file = new File(getDataDirectory(), ServiceManagerNative.APP);
        ensureCreated(file);
        return file;
    }

    public static File getDataAppPackageDirectory(String str) {
        File file = new File(getDataAppDirectory(), str);
        ensureCreated(file);
        return file;
    }

    public static File getDataDirectory() {
        return DATA_DIRECTORY;
    }

    public static File getDataUserPackageDirectory(int i, String str) {
        File file = new File(getUserSystemDirectory(i), str);
        ensureCreated(file);
        return file;
    }

    public static File getDeviceInfoFile() {
        return new File(getSystemSecureDirectory(), "device-info.ini");
    }

    public static File getJobConfigFile() {
        return new File(getSystemSecureDirectory(), "job-list.ini");
    }

    public static File getOdexFile(String str) {
        File file = DALVIK_CACHE_DIRECTORY;
        return new File(file, EncodeUtils.decode("ZGF0YUBhcHBA") + str + EncodeUtils.decode("LTFAYmFzZS5hcGtAY2xhc3Nlcy5kZXg="));
    }

    public static File getPackageCacheFile(String str) {
        return new File(getDataAppPackageDirectory(str), "package.ini");
    }

    public static File getPackageInstallerStageDir() {
        File file = new File(DATA_DIRECTORY, ".session_dir");
        ensureCreated(file);
        return file;
    }

    public static File getPackageListFile() {
        return new File(getSystemSecureDirectory(), "packages.ini");
    }

    public static File getPackageResourcePath(String str) {
        return new File(getDataAppPackageDirectory(str), EncodeUtils.decode("YmFzZS5hcGs="));
    }

    public static File getSignatureFile(String str) {
        return new File(getDataAppPackageDirectory(str), "signature.ini");
    }

    public static File getSystemSecureDirectory() {
        File file = new File(getDataAppDirectory(), "system");
        ensureCreated(file);
        return file;
    }

    public static File getUidListFile() {
        return new File(getSystemSecureDirectory(), "uid-list.ini");
    }

    public static File getUserSystemDirectory() {
        return USER_DIRECTORY;
    }

    public static File getVSConfigFile() {
        return new File(getSystemSecureDirectory(), "vss.ini");
    }

    public static File getVirtualLocationFile() {
        return new File(getSystemSecureDirectory(), "virtual-loc.ini");
    }

    public static File getWifiMacFile(int i) {
        return new File(getUserSystemDirectory(i), EncodeUtils.decode("d2lmaU1hY0FkZHJlc3M="));
    }

    public static void systemReady() {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                FileUtils.chmod(ROOT.getAbsolutePath(), 493);
                FileUtils.chmod(DATA_DIRECTORY.getAbsolutePath(), 493);
                FileUtils.chmod(getDataAppDirectory().getAbsolutePath(), 493);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static File getUserSystemDirectory(int i) {
        return new File(USER_DIRECTORY, String.valueOf(i));
    }
}
