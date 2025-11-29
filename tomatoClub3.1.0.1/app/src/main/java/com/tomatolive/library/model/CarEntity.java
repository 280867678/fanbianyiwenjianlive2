package com.tomatolive.library.model;

import android.text.TextUtils;
import com.tomatolive.library.utils.UserInfoManager;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CarEntity implements Serializable {
    public String brief;
    public String id;
    public String imgUrl;
    public String isPermission;
    public String monthGold;
    public String monthPrice;
    public String name;
    public String onlineUrl;
    public String permissionUserList;
    public String weekGold;
    public String weekPrice;
    public String zipUrl;
    public String versionCode = "0";
    public String description = "";

    public boolean isPublicCar() {
        if (isPublicPermission()) {
            return true;
        }
        if (TextUtils.isEmpty(this.permissionUserList)) {
            return false;
        }
        if (!this.permissionUserList.contains(",")) {
            return TextUtils.equals(this.permissionUserList, UserInfoManager.getInstance().getAppOpenId());
        }
        boolean z = false;
        for (String str : TextUtils.split(this.permissionUserList, ",")) {
            if (TextUtils.equals(str, UserInfoManager.getInstance().getAppOpenId())) {
                z = true;
            }
        }
        return z;
    }

    public boolean isPublicPermission() {
        return TextUtils.equals(this.isPermission, "0");
    }
}
