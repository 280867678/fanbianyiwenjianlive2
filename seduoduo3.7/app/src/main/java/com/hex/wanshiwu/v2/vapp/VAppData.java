package com.hex.wanshiwu.v2.vapp;

import com.hex.entity.ApkItem;
import com.hex.wanshiwu.download.DownData;

/* renamed from: com.hex.wanshiwu.v2.vapp.VAppData */
/* loaded from: classes2.dex */
public class VAppData {
    public DownData apkDownloadInfo;
    public String appPkg;
    public String appTitle;
    public String appVersion;
    public int downloadProgress;
    public String iconUrl;
    public boolean isFree;
    public boolean isHot;
    public boolean isInstalling;
    public boolean isLoading;
    public boolean isNeedUpdate;
    public String shareUrl;

    public VAppData() {
        this.downloadProgress = 100;
        this.isFree = false;
        this.isHot = false;
        this.isNeedUpdate = false;
        this.shareUrl = "";
    }

    public static VAppData parse(ApkItem apkItem) {
        DownData downData = new DownData();
        downData.f28559a = apkItem.icon;
        downData.f28560b = apkItem.href1;
        String str = "";
        downData.f28561c = str;
        downData.f28562d = apkItem.pkgname.trim();
        downData.f28563e = str;
        downData.f28564f = str;
        downData.f28565g = str;
        downData.f28566h = str;
        downData.f28567i = apkItem.versionName;
        downData.f28568j = apkItem.appname;
        if (!apkItem.orghref.isEmpty()) {
            str = apkItem.orghref;
        }
        if (!apkItem.orghref1.isEmpty()) {
            str = apkItem.orghref1;
        }
        return new VAppData(apkItem.icon, apkItem.appname, apkItem.pkgname, apkItem.appver, downData, apkItem.isfree != 0, str);
    }

    public int getVAppInstallProgress() {
        if (this.downloadProgress != 100 || this.isInstalling || this.isLoading) {
            return (int) (this.downloadProgress * 0.95d);
        }
        return 100;
    }

    public void resetInstallVAppFlow() {
        this.downloadProgress = 100;
        this.isInstalling = false;
        this.isLoading = false;
    }

    public void startInstallVAppFlow() {
        this.downloadProgress = 0;
        this.isInstalling = true;
        this.isLoading = true;
    }

    public String toString() {
        return "VAppData{iconUrl='" + this.iconUrl + "', appTitle='" + this.appTitle + "', appPkg='" + this.appPkg + "', appVersion='" + this.appVersion + "', apkDownloadInfo=" + this.apkDownloadInfo + ", downloadProgress=" + this.downloadProgress + ", isInstalling=" + this.isInstalling + ", isLoading=" + this.isLoading + ", isFree=" + this.isFree + ", isHot=" + this.isHot + ", isNeedUpdate=" + this.isNeedUpdate + ", shareUrl='" + this.shareUrl + "'}";
    }

    public VAppData(String str, String str2, String str3, String str4, DownData downData, boolean z, String str5) {
        this.downloadProgress = 100;
        this.isFree = false;
        this.isHot = false;
        this.isNeedUpdate = false;
        this.shareUrl = "";
        this.iconUrl = str;
        this.appTitle = str2;
        this.appPkg = str3;
        this.appVersion = str4;
        this.apkDownloadInfo = downData;
        this.isFree = z;
        this.shareUrl = str5;
    }
}
