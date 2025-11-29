package com.slzhibo.library.model;

import android.text.TextUtils;
import java.io.Serializable;

public class BannedEntity implements Serializable {
    public String avatar;
    public String banPostStatus;
    public String clearTime;
    public int count = 0;
    public String createTime;
    public String duration;
    public String exp;
    public String expGrade;
    public String lastEnterTime;
    public String managerStatus;
    public String name;
    public String userId;

    public BannedEntity() {
        String str = "1";
        this.managerStatus = str;
        this.banPostStatus = str;
        str = "";
        this.exp = str;
        this.expGrade = str;
        this.duration = str;
        this.lastEnterTime = str;
        this.createTime = str;
    }

    public boolean isBanned() {
        return TextUtils.equals("1", this.banPostStatus);
    }

    public boolean isHouseManager() {
        return TextUtils.equals("1", this.managerStatus);
    }
}
