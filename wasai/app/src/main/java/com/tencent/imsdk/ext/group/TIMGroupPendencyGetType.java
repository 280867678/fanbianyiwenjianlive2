package com.tencent.imsdk.ext.group;

/* loaded from: classes.dex */
public enum TIMGroupPendencyGetType {
    APPLY_BY_SELF(0),
    INVITED_BY_OTHER(1),
    BOTH_SELFAPPLY_AND_INVITED(2);
    
    private int value;

    TIMGroupPendencyGetType(int i) {
        this.value = 0;
        this.value = i;
    }

    public long getValue() {
        return this.value;
    }
}
