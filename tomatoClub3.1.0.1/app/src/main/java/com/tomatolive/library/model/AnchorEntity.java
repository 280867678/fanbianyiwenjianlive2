package com.tomatolive.library.model;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AnchorEntity implements Serializable {
    public String anchor_id;
    public String avatar;
    public int isChecked;
    public int isFrozen;
    public String liveId;
    public String name;
    public String nickname;
    public String phone;
    public String realName;
    public String sex;
    public String sign;
    public String userId = "";
    public String followerCount = "0";
    public String followAnchorCount = "0";
    public String isLiving = "0";
    public String liveStatus = "0";
    public String followed = "0";
    public String followStatus = "0";
    public String income = "0";
    public String expend = "0";
    public String contribution = "";
    public String streamName = "";
    public String balance = "";
    public String exp = "";
    public String expGrade = "";
    public String nextGradeExp = "";
    public String guardType = "";
    public String pullStreamUrl = "";

    public boolean isAttention() {
        return TextUtils.equals("1", this.followed) || TextUtils.equals("1", this.followStatus);
    }
}
