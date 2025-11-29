package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class NullsConstantProvider implements AbstractC4905j, Serializable {

    /* renamed from: a */
    private static final NullsConstantProvider f14589a = new NullsConstantProvider(null);

    /* renamed from: b */
    private static final NullsConstantProvider f14590b = new NullsConstantProvider(null);
    private static final long serialVersionUID = 1;
    protected final AccessPattern _access;
    protected final Object _nullValue;

    protected NullsConstantProvider(Object obj) {
        this._nullValue = obj;
        this._access = this._nullValue == null ? AccessPattern.ALWAYS_NULL : AccessPattern.CONSTANT;
    }

    public static NullsConstantProvider skipper() {
        return f14589a;
    }

    public static NullsConstantProvider nuller() {
        return f14590b;
    }

    public static NullsConstantProvider forValue(Object obj) {
        if (obj == null) {
            return f14590b;
        }
        return new NullsConstantProvider(obj);
    }

    public static boolean isSkipper(AbstractC4905j jVar) {
        return jVar == f14589a;
    }

    public static boolean isNuller(AbstractC4905j jVar) {
        return jVar == f14590b;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4905j
    public AccessPattern getNullAccessPattern() {
        return this._access;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4905j
    public Object getNullValue(DeserializationContext deserializationContext) {
        return this._nullValue;
    }
}
