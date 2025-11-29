package com.hex.entity;

import android.graphics.drawable.Drawable;
import com.google.gson.annotations.SerializedName;
import com.hex.wanshiwu.home.models.AppData;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes2.dex */
public class ApkItem implements AppData {
    @SerializedName("android10")
    public int android10;
    @SerializedName("appid")
    public int appid;
    @SerializedName("appinfo")
    public String appinfo;
    @SerializedName("appname")
    public String appname;
    @SerializedName("appver")
    public String appver;
    @SerializedName("href1")
    public String href1;
    @SerializedName("href2")
    public String href2;
    @SerializedName(VUserManagerService.ATTR_ICON_PATH)
    public String icon;
    public Drawable icon2;
    @SerializedName("orderid")
    public long orderid;
    @SerializedName("pkgname")
    public String pkgname;
    @SerializedName("updateat")
    public long updateat;
    public String versionName;
    public boolean fastOpen = false;
    public boolean isFirstOpen = false;
    public boolean isLoading = false;
    public boolean isInstalling = false;
    public String orghref = "";
    public String orghref1 = "";
    @SerializedName("isfree")
    public int isfree = 0;

    public boolean canCreateShortcut() {
        return true;
    }

    public boolean canDelete() {
        return true;
    }

    public boolean canLaunch() {
        return true;
    }

    public boolean canReorder() {
        return true;
    }

    public Drawable getIcon() {
        return this.icon2;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getName() {
        return this.appname;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getPackageName() {
        return this.pkgname;
    }

    public boolean isFirstOpen() {
        return this.isFirstOpen;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isInstalling() {
        return this.isInstalling;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isLoading() {
        return this.isLoading;
    }

    public String versionName() {
        return this.versionName;
    }
}
