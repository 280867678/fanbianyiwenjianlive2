package com.amazonaws.auth.policy.conditions;

import com.amazonaws.auth.policy.Condition;
import com.amazonaws.auth.policy.conditions.StringCondition;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;

/* loaded from: classes2.dex */
public final class S3ConditionFactory {

    /* renamed from: a */
    public static final String f6132a = "s3:x-amz-acl";

    /* renamed from: b */
    public static final String f6133b = "s3:LocationConstraint";

    /* renamed from: c */
    public static final String f6134c = "s3:prefix";

    /* renamed from: d */
    public static final String f6135d = "s3:delimiter";

    /* renamed from: e */
    public static final String f6136e = "s3:max-keys";

    /* renamed from: f */
    public static final String f6137f = "s3:x-amz-copy-source";

    /* renamed from: g */
    public static final String f6138g = "s3:x-amz-metadata-directive";

    /* renamed from: h */
    public static final String f6139h = "s3:VersionId";

    private S3ConditionFactory() {
    }

    /* renamed from: a */
    public static Condition m66093a(CannedAccessControlList cannedAccessControlList) {
        return new StringCondition(StringCondition.StringComparisonType.StringEquals, f6132a, cannedAccessControlList.toString());
    }
}
