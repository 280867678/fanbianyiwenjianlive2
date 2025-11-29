package tencent.p109cq;

import com.qq.entity.ApkItem;
import tencent.p531qb.DownData;
import tencent.p583s1.outline;

/* renamed from: tencent.cq.d */
/* loaded from: classes.dex */
public class VAppData {
    public DownData apkDownloadInfo;
    public String appPkg;
    public String appTitle;
    public int downloadProgress;
    public String iconUrl;
    public boolean isFree;
    public boolean isHot;
    public boolean isInstalled;
    public boolean isInstalling;
    public boolean isLoading;
    public boolean isNeedUpdate;
    public String shareUrl;
    public Integer versionCode;

    public VAppData() {
        this.downloadProgress = 100;
        this.isFree = false;
        this.isHot = false;
        this.isNeedUpdate = false;
        this.shareUrl = "";
        this.isInstalled = false;
    }

    public static VAppData parse(ApkItem apkItem) {
        DownData aVar = new DownData();
        aVar.f18100a = apkItem.href1;
        aVar.f18101b = apkItem.apkHash;
        aVar.f18102c = apkItem.pkgName.trim();
        aVar.f18103d = apkItem.appName;
        String str = !apkItem.orgHref.isEmpty() ? apkItem.orgHref : "";
        if (!apkItem.orgHref1.isEmpty()) {
            str = apkItem.orgHref1;
        }
        return new VAppData(apkItem.icon, apkItem.appName, apkItem.pkgName, aVar, apkItem.isFree != 0, str, Integer.valueOf(Integer.parseInt(apkItem.appVer)));
    }

    public boolean canShare() {
        return !this.shareUrl.isEmpty();
    }

    public int getVAppInstallProgress() {
        int i = this.downloadProgress;
        if (i != 100 || this.isInstalling || this.isLoading) {
            return (int) (i * 0.95d);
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
        StringBuilder T = outline.m3646T("VAppData{iconUrl='");
        outline.m3604r0(T, this.iconUrl, '\'', ", appTitle='");
        outline.m3604r0(T, this.appTitle, '\'', ", appPkg='");
        outline.m3604r0(T, this.appPkg, '\'', ", versionCode=");
        T.append(this.versionCode);
        T.append(", apkDownloadInfo=");
        T.append(this.apkDownloadInfo);
        T.append(", downloadProgress=");
        T.append(this.downloadProgress);
        T.append(", isInstalling=");
        T.append(this.isInstalling);
        T.append(", isLoading=");
        T.append(this.isLoading);
        T.append(", isFree=");
        T.append(this.isFree);
        T.append(", isHot=");
        T.append(this.isHot);
        T.append(", isNeedUpdate=");
        T.append(this.isNeedUpdate);
        T.append(", shareUrl='");
        outline.m3604r0(T, this.shareUrl, '\'', ", isInstalled=");
        T.append(this.isInstalled);
        T.append('}');
        return T.toString();
    }

    public VAppData(String str, String str2, String str3, DownData aVar, boolean z, String str4, Integer num) {
        this.downloadProgress = 100;
        this.isFree = false;
        this.isHot = false;
        this.isNeedUpdate = false;
        this.shareUrl = "";
        this.isInstalled = false;
        this.iconUrl = str;
        this.appTitle = str2;
        this.appPkg = str3;
        this.apkDownloadInfo = aVar;
        this.isFree = z;
        this.shareUrl = str4;
        this.versionCode = num;
    }
}
