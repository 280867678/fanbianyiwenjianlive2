package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import com.amazonaws.util.DateUtils;
import java.util.Arrays;
import java.util.Date;

/* loaded from: classes2.dex */
public class DateCondition extends Condition {

    /* loaded from: classes2.dex */
    public enum DateComparisonType {
        DateEquals,
        DateGreaterThan,
        DateGreaterThanEquals,
        DateLessThan,
        DateLessThanEquals,
        DateNotEquals
    }

    public DateCondition(DateComparisonType dateComparisonType, Date date) {
        this.f6095a = dateComparisonType.toString();
        this.f6096b = ConditionFactory.f6122a;
        this.f6097c = Arrays.asList(DateUtils.m61953a(date));
    }
}
