package com.amazonaws.services.kms.model;

import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public enum KeyState {
    Enabled("Enabled"),
    Disabled(BucketLifecycleConfiguration.DISABLED),
    PendingDeletion("PendingDeletion"),
    PendingImport("PendingImport"),
    Unavailable("Unavailable");
    

    /* renamed from: a */
    private static final Map<String, KeyState> f8147a = new HashMap();
    private String value;

    static {
        f8147a.put("Enabled", Enabled);
        f8147a.put(BucketLifecycleConfiguration.DISABLED, Disabled);
        f8147a.put("PendingDeletion", PendingDeletion);
        f8147a.put("PendingImport", PendingImport);
        f8147a.put("Unavailable", Unavailable);
    }

    KeyState(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static KeyState fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if (f8147a.containsKey(str)) {
            return f8147a.get(str);
        } else {
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
