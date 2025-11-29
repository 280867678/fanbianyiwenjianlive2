package com.sensorsdata.analytics.android.sdk;

import com.xiaomi.mipush.sdk.C16737c;

/* loaded from: classes4.dex */
class PropertyDescription {
    public final Caller accessor;
    private final String mMutatorName;
    public final String name;
    public final Class<?> targetClass;

    public PropertyDescription(String str, Class<?> cls, Caller caller, String str2) {
        this.name = str;
        this.targetClass = cls;
        this.accessor = caller;
        this.mMutatorName = str2;
    }

    public String toString() {
        return "[PropertyDescription " + this.name + C16737c.f52602r + this.targetClass + ", " + this.accessor + "/" + this.mMutatorName + "]";
    }
}
