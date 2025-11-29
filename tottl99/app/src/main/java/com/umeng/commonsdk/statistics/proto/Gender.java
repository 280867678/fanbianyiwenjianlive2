package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6469az;

/* loaded from: classes.dex */
public enum Gender implements AbstractC6469az {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);
    
    private final int value;

    Gender(int i) {
        this.value = i;
    }

    public static Gender findByValue(int i) {
        if (i != 0) {
            if (i == 1) {
                return FEMALE;
            }
            if (i == 2) {
                return UNKNOWN;
            }
            return null;
        }
        return MALE;
    }

    @Override // com.umeng.analytics.pro.AbstractC6469az
    public int getValue() {
        return this.value;
    }
}
