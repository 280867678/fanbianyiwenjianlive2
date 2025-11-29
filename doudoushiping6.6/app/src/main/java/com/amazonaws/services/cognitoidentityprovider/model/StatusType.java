package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum StatusType {
    Enabled("Enabled"),
    Disabled(BucketLifecycleConfiguration.DISABLED);
    

    /* renamed from: a */
    private static final Map<String, StatusType> f7897a = new HashMap();
    private String value;

    static {
        f7897a.put("Enabled", Enabled);
        f7897a.put(BucketLifecycleConfiguration.DISABLED, Disabled);
    }

    StatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static StatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f7897a.containsKey(str)) {
            return f7897a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
