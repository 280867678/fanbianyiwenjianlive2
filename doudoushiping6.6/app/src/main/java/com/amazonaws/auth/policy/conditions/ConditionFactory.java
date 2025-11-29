package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.conditions.ArnCondition;
import com.amazonaws.auth.policy.conditions.StringCondition;

/* loaded from: classes2.dex */
public final class ConditionFactory {

    /* renamed from: a */
    public static final String f6122a = "aws:CurrentTime";

    /* renamed from: b */
    public static final String f6123b = "aws:SecureTransport";

    /* renamed from: c */
    public static final String f6124c = "aws:SourceIp";

    /* renamed from: d */
    public static final String f6125d = "aws:UserAgent";

    /* renamed from: e */
    public static final String f6126e = "aws:EpochTime";

    /* renamed from: f */
    public static final String f6127f = "aws:Referer";

    /* renamed from: g */
    public static final String f6128g = "aws:SourceArn";

    private ConditionFactory() {
    }

    /* renamed from: a */
    public static Condition m66095a(String str) {
        return new ArnCondition(ArnCondition.ArnComparisonType.ArnLike, f6128g, str);
    }

    /* renamed from: a */
    public static Condition m66097a() {
        return new BooleanCondition(f6123b, true);
    }

    /* renamed from: a */
    public static Condition m66096a(StringCondition.StringComparisonType stringComparisonType, String str) {
        return new StringCondition(stringComparisonType, f6125d, str);
    }

    /* renamed from: b */
    public static Condition m66094b(StringCondition.StringComparisonType stringComparisonType, String str) {
        return new StringCondition(stringComparisonType, f6127f, str);
    }
}
