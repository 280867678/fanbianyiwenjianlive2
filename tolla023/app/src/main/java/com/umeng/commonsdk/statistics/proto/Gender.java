package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6838az;

/* loaded from: classes2.dex */
public enum Gender implements AbstractC6838az {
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

    @Override // com.umeng.analytics.pro.AbstractC6838az
    public int getValue() {
        return this.value;
    }
}
