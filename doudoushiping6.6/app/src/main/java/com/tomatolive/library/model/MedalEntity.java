package com.tomatolive.library.model;

import android.text.TextUtils;
import com.blankj.utilcode.util.C3652az;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.utils.SystemUtils;
import com.xiaomi.mipush.sdk.C16737c;

/* loaded from: classes5.dex */
public class MedalEntity {
    public String desc;
    public long endTime;
    public String markId;
    public String markUrl;
    public int pos = -1;

    public long getEndTime() {
        return this.endTime * 1000;
    }

    public String getEndTimeStr() {
        String b = C3652az.m58941b(getEndTime(), 1);
        if (TextUtils.isEmpty(b)) {
            return SystemUtils.getResString(C14375R.string.fq_1_day);
        }
        if (b.contains(C16737c.f52603s)) {
            return null;
        }
        return b;
    }
}
