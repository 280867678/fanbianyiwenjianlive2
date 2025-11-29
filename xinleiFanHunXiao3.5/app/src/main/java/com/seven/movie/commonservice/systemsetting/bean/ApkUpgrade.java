package com.seven.movie.commonservice.systemsetting.bean;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.api.ClientIdentity;
import java.io.File;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes10.dex */
public class ApkUpgrade {
    private String apk;
    private String apkMd5;
    private String apkVersion;
    private String descRich;
    private boolean isFull;
    private Byte isUpdate;
    private String packageName;
    private List<String> packageNameFixArr;
    private List<String> packageNameFullArr;
    private String soVersion;
    private String soVersionNew;
    private String soZip;
    private String soZipMd5;
    private String soZipMd5New;
    private String soZipNew;

    public boolean isForceUpgrade() {
        return this.isUpdate.byteValue() == 1;
    }

    public String getSoVersion() {
        return this.soVersion;
    }

    public void setSoVersion(String str) {
        this.soVersion = str;
    }

    public String getSoZip() {
        return this.soZip;
    }

    public void setSoZip(String str) {
        this.soZip = str;
    }

    public String getSoZipMd5() {
        return this.soZipMd5;
    }

    public void setSoZipMd5(String str) {
        this.soZipMd5 = str;
    }

    public Byte getIsUpdate() {
        return this.isUpdate;
    }

    public void setIsUpdate(Byte b) {
        this.isUpdate = b;
    }

    public String getApkVersion() {
        return this.apkVersion;
    }

    public void setApkVersion(String str) {
        this.apkVersion = str;
    }

    public boolean isFull() {
        return this.isFull;
    }

    public void setFull(boolean z) {
        this.isFull = z;
    }

    public String getApk() {
        return this.apk;
    }

    public void setApk(String str) {
        this.apk = str;
    }

    public String getApkMd5() {
        return this.apkMd5;
    }

    public void setApkMd5(String str) {
        this.apkMd5 = str;
    }

    public String getDescRich() {
        return this.descRich;
    }

    public void setDescRich(String str) {
        this.descRich = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public List<String> getPackageNameFixArr() {
        return this.packageNameFixArr;
    }

    public void setPackageNameFixArr(List<String> list) {
        this.packageNameFixArr = list;
    }

    public List<String> getPackageNameFullArr() {
        return this.packageNameFullArr;
    }

    public void setPackageNameFullArr(List<String> list) {
        this.packageNameFullArr = list;
    }

    public String getSoVersionNew() {
        return this.soVersionNew;
    }

    public void setSoVersionNew(String str) {
        this.soVersionNew = str;
    }

    public String getSoZipNew() {
        return this.soZipNew;
    }

    public void setSoZipNew(String str) {
        this.soZipNew = str;
    }

    public String getSoZipMd5New() {
        return this.soZipMd5New;
    }

    public void setSoZipMd5New(String str) {
        this.soZipMd5New = str;
    }

    public boolean isApkUpgrade() {
        if (StringUtils.isEmpty(this.apk) || StringUtils.isEmpty(this.apkVersion)) {
            return false;
        }
        return checkVersion(this.apkVersion, ClientIdentity.getDefault().getVersioinId());
    }

    public boolean checkVersion(String str, String str2) {
        try {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int length = split.length >= split2.length ? split2.length : split.length;
            for (int i = 0; i < length; i++) {
                int intValue = Integer.valueOf(split[i]).intValue();
                int intValue2 = Integer.valueOf(split2[i]).intValue();
                if (intValue > intValue2) {
                    return true;
                }
                if (intValue < intValue2) {
                    return false;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isUpgradeNewLibrary() {
        return !this.isFull && !StringUtils.isEmpty(this.soVersionNew) && !StringUtils.isEmpty(this.soZipNew) && !StringUtils.isEmpty(this.soZipMd5New);
    }

    public boolean isUpgradeNewLibrary(String str, String str2) {
        if (this.isFull || StringUtils.isEmpty(this.soVersionNew) || StringUtils.isEmpty(this.soZipNew) || StringUtils.isEmpty(this.soZipMd5New) || StringUtils.isEmpty(str)) {
            return false;
        }
        String str3 = str + File.separator + this.soVersionNew + File.separator + str2;
        if (!FileUtils.isFileExists(str3)) {
            return false;
        }
        return !this.soZipMd5New.trim().equalsIgnoreCase(FileUtils.getFileMD5ToString(str3));
    }

    public boolean isUseExternalLib() {
        return !StringUtils.isEmpty(this.soVersion) && !StringUtils.isEmpty(this.soZip) && !StringUtils.isEmpty(this.soZipMd5) && !StringUtils.isEmpty(getLibraryVersion());
    }

    public static String getLibraryVersion() {
        String libVersion = getLibVersion();
        return (!StringUtils.isEmpty(libVersion) && !libVersion.equalsIgnoreCase("0.0.0")) ? libVersion : "";
    }

    private static String getLibVersion() {
        Bundle bundle;
        Object obj = null;
        try {
            Application app = AppManager.getAppManager().getApp();
            ApplicationInfo applicationInfo = app.getPackageManager().getApplicationInfo(app.getPackageName(), 128);
            if (!(applicationInfo == null || (bundle = applicationInfo.metaData) == null)) {
                obj = bundle.get("com.dependent.library");
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (obj == null) {
            return "";
        }
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return "";
        }
    }

    public String toString() {
        return "{\"soVersion\":\"" + this.soVersion + Typography.quote + ",\"soZip\":\"" + this.soZip + Typography.quote + ",\"soZipMd5\":\"" + this.soZipMd5 + Typography.quote + ",\"soVersionNew\":\"" + this.soVersionNew + Typography.quote + ",\"soZipNew\":\"" + this.soZipNew + Typography.quote + ",\"soZipMd5New\":\"" + this.soZipMd5New + Typography.quote + ",\"isUpdate\":" + this.isUpdate + ",\"apkVersion\":\"" + this.apkVersion + Typography.quote + ",\"isFull\":" + this.isFull + ",\"apk\":\"" + this.apk + Typography.quote + ",\"apkMd5\":\"" + this.apkMd5 + Typography.quote + ",\"descRich\":\"" + this.descRich + Typography.quote + ",\"packageName\":\"" + this.packageName + Typography.quote + ",\"packageNameFixArr\":" + this.packageNameFixArr + ",\"packageNameFullArr\":" + this.packageNameFullArr + '}';
    }
}
