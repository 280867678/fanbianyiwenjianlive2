package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.ValueMirror */
public class ValueMirror extends Mirror {
    private static final String VALUE = "value";

    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public boolean isValue() {
        return true;
    }

    ValueMirror(V8Object v8Object) {
        super(v8Object);
    }

    public Object getValue() {
        return this.v8Object.executeFunction(VALUE, null);
    }
}
