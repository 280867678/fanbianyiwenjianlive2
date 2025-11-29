package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.Serializable;

public class CarEntity implements Serializable {
    public String animalUrl;
    public String brief;
    public String description = "";
    public String id;
    public String imgUrl;
    public String isPermission;
    public String monthPrice;
    public String name;
    public String permissionUserList;
    public String versionCode = "0";
    public String weekPrice;

    public boolean isPublicCar() {
        if (!isPrivatePermission()) {
            return true;
        }
        int i = 0;
        if (TextUtils.isEmpty(this.permissionUserList)) {
            return false;
        }
        Object obj = ",";
        if (!this.permissionUserList.contains(obj)) {
            return TextUtils.equals(this.permissionUserList, UserInfoManager.getInstance().getAppOpenId());
        }
        String[] split = TextUtils.split(this.permissionUserList, obj);
        int length = split.length;
        boolean z = false;
        while (i < length) {
            if (TextUtils.equals(split[i], UserInfoManager.getInstance().getAppOpenId())) {
                z = true;
            }
            i++;
        }
        return z;
    }

    public boolean isPrivatePermission() {
        return TextUtils.equals(this.isPermission, "1");
    }

    public boolean isWeekStarCar() {
        return TextUtils.equals(this.isPermission, "2");
    }

    public String getWeekPrice() {
        return this.weekPrice;
    }

    public String getMonthPrice() {
        return this.monthPrice;
    }
}
