package com.tomatolive.library.model;

import com.blankj.utilcode.util.C3652az;
import com.tomatolive.library.utils.NumberUtils;

/* loaded from: classes5.dex */
public class RelationLastLiveEntity {
    public String createTime;
    public String relationStartLiveId;
    public String relationStartLiveTag;
    public String relationStartLiveTopic;

    public String getCreateTime() {
        return C3652az.m58965a(NumberUtils.string2long(this.createTime) * 1000, "yyyy-MM-dd HH:mm");
    }
}
