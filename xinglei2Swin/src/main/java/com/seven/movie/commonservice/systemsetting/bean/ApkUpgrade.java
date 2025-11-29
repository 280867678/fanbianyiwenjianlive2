package com.seven.movie.commonservice.systemsetting.bean;

import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.BuildConfig;
import com.seven.movie.commonservice.api.ClientIdentity;
import java.util.List;
import java.util.Set;
import kotlin.text.Typography;

public class ApkUpgrade {
    private String apk;
    private String apkMd5;
    private String apkVersion;
    private String descRich;
    private boolean isFull;
    private Byte isUpdate;
    private String packageName;
    private List<String> packageNameFixArr;
    private Set<String> packageNameFullArr;
    private String soVersion;
    private String soVersionNew;
    private String soZip;
    private String soZipMd5;
    private String soZipMd5New;
    private String soZipNew;

    public boolean isForceUpgrade() {
        return this.isUpdate.byteValue() == (byte) 1;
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

    public Set<String> getPackageNameFullArr() {
        return this.packageNameFullArr;
    }

    public void setPackageNameFullArr(Set<String> set) {
        this.packageNameFullArr = set;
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
        String str3 = "\\.";
        try {
            str = str.split(str3);
            str2 = str2.split(str3);
            int length = str.length >= str2.length ? str2.length : str.length;
            for (int i = 0; i < length; i++) {
                int intValue = Integer.valueOf(str[i]).intValue();
                int intValue2 = Integer.valueOf(str2[i]).intValue();
                if (intValue > intValue2) {
                    return true;
                }
                if (intValue < intValue2) {
                    return false;
                }
            }
            return false;
        } catch (String str4) {
            str4.printStackTrace();
            return false;
        }
    }

    public boolean isUpgradeNewLibrary(String str) {
        if (this.isFull || StringUtils.isEmpty(this.soVersionNew) || StringUtils.isEmpty(this.soZipNew) || StringUtils.isEmpty(this.soZipMd5New) || FileUtils.isFileExists(str) != null) {
            return false;
        }
        return true;
    }

    public boolean isUpdateLibrary() {
        if (StringUtils.isEmpty(this.soVersion) || StringUtils.isEmpty(this.soZip) || StringUtils.isEmpty(this.soZipMd5) || StringUtils.isEmpty(getLibraryVersion())) {
            return false;
        }
        return true;
    }

    public String getLibraryVersion() {
        String libVersion = getLibVersion();
        String str = "";
        return (StringUtils.isEmpty(libVersion) || libVersion.equalsIgnoreCase(BuildConfig.INSTALL_EXTENAL_VERSION)) ? str : libVersion;
    }

    public static java.lang.String getLibVersion() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = com.jess.arms.integration.AppManager.getAppManager();	 Catch:{ NameNotFoundException -> 0x0024 }
        r1 = r1.getApp();	 Catch:{ NameNotFoundException -> 0x0024 }
        r2 = r1.getPackageManager();	 Catch:{ NameNotFoundException -> 0x0024 }
        r1 = r1.getPackageName();	 Catch:{ NameNotFoundException -> 0x0024 }
        r3 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ NameNotFoundException -> 0x0024 }
        r1 = r2.getApplicationInfo(r1, r3);	 Catch:{ NameNotFoundException -> 0x0024 }
        if (r1 == 0) goto L_0x0028;	 Catch:{ NameNotFoundException -> 0x0024 }
    L_0x0019:
        r1 = r1.metaData;	 Catch:{ NameNotFoundException -> 0x0024 }
        if (r1 == 0) goto L_0x0028;	 Catch:{ NameNotFoundException -> 0x0024 }
    L_0x001d:
        r2 = "com.dependent.library";	 Catch:{ NameNotFoundException -> 0x0024 }
        r0 = r1.get(r2);	 Catch:{ NameNotFoundException -> 0x0024 }
        goto L_0x0028;
    L_0x0024:
        r1 = move-exception;
        r1.printStackTrace();
    L_0x0028:
        if (r0 == 0) goto L_0x002f;
    L_0x002a:
        r0 = java.lang.String.valueOf(r0);	 Catch:{ Exception -> 0x002f }
        return r0;
    L_0x002f:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade.getLibVersion():java.lang.String");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"soVersion\":\"");
        stringBuilder.append(this.soVersion);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"soZip\":\"");
        stringBuilder.append(this.soZip);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"soZipMd5\":\"");
        stringBuilder.append(this.soZipMd5);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"soVersionNew\":\"");
        stringBuilder.append(this.soVersionNew);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"soZipNew\":\"");
        stringBuilder.append(this.soZipNew);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"soZipMd5New\":\"");
        stringBuilder.append(this.soZipMd5New);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"isUpdate\":");
        stringBuilder.append(this.isUpdate);
        stringBuilder.append(",\"apkVersion\":\"");
        stringBuilder.append(this.apkVersion);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"isFull\":");
        stringBuilder.append(this.isFull);
        stringBuilder.append(",\"apk\":\"");
        stringBuilder.append(this.apk);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"apkMd5\":\"");
        stringBuilder.append(this.apkMd5);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"descRich\":\"");
        stringBuilder.append(this.descRich);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"packageName\":\"");
        stringBuilder.append(this.packageName);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"packageNameFixArr\":");
        stringBuilder.append(this.packageNameFixArr);
        stringBuilder.append(",\"packageNameFullArr\":");
        stringBuilder.append(this.packageNameFullArr);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
