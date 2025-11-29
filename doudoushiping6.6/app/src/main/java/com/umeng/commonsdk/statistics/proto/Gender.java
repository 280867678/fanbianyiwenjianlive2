package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.AbstractC16051av;

/* loaded from: classes5.dex */
public enum Gender implements AbstractC16051av {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);
    
    private final int value;

    Gender(int i) {
        this.value = i;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16051av
    public int getValue() {
        return this.value;
    }

    public static Gender findByValue(int i) {
        if (i == 0) {
            return MALE;
        }
        if (i == 1) {
            return FEMALE;
        }
        if (i != 2) {
            return null;
        }
        return UNKNOWN;
    }
}
