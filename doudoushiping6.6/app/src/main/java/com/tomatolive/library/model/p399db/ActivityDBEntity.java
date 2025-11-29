package com.tomatolive.library.model.p399db;

import android.text.TextUtils;
import com.blankj.utilcode.util.C3652az;

/* renamed from: com.tomatolive.library.model.db.ActivityDBEntity */
/* loaded from: classes5.dex */
public class ActivityDBEntity extends BaseDBEntity {
    public String activityId;
    public String activityName;
    public String appId;
    public long createTime;
    public long endTime;
    public String frequency;
    public long startTime;
    public String todayRemindStatus;
    public String userId;

    public boolean isTodayNoRemind() {
        return TextUtils.equals("1", this.todayRemindStatus) && C3652az.m58912d(this.createTime);
    }

    public boolean isShowActivityDialog() {
        if (!TextUtils.equals("2", this.frequency) || !C3652az.m58912d(this.createTime)) {
            return !isTodayNoRemind();
        }
        return false;
    }
}
