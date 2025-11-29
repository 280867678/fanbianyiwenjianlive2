package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ArnCondition extends Condition {

    /* loaded from: classes2.dex */
    public enum ArnComparisonType {
        ArnEquals,
        ArnLike,
        ArnNotEquals,
        ArnNotLike
    }

    public ArnCondition(ArnComparisonType arnComparisonType, String str, String str2) {
        this.f6095a = arnComparisonType.toString();
        this.f6096b = str;
        this.f6097c = Arrays.asList(str2);
    }
}
