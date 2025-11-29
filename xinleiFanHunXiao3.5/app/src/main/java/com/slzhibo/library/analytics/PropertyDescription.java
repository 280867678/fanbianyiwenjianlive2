package com.slzhibo.library.analytics;

import com.seven.movie.commonres.utils.CommonUtils;

/* loaded from: classes6.dex */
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
        return "[PropertyDescription " + this.name + CommonUtils.COMMA_STR + this.targetClass + ", " + this.accessor + "/" + this.mMutatorName + "]";
    }
}
