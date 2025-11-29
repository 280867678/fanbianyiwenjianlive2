package com.tomatolive.library.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class LiveEndEntity {
    public String avatar;
    public String endTime;
    public String expGrade;
    public String herald;
    public String isFollowed;
    public String liveCount;
    public String liveCoverUrl;
    public String liveId;
    public String nickname;
    public String onlineUserCountPeekValue;
    public String publishTime;
    public String sex;
    public String startTime;
    public String tag;
    public String topic;
    public String userId;
    public String popularity = "0";
    public String maxPopularity = "0";

    public boolean isAttention() {
        return TextUtils.equals(this.isFollowed, "1");
    }
}
