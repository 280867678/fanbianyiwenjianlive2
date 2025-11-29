package com.tencent.imsdk.ext.group;

/* loaded from: classes.dex */
public enum TIMGroupMemberRoleFilter {
    All(0),
    Owner(1),
    Admin(2),
    Normal(4);
    
    private long filter;

    TIMGroupMemberRoleFilter(long j) {
        this.filter = 0L;
        this.filter = j;
    }

    public long value() {
        return this.filter;
    }
}
