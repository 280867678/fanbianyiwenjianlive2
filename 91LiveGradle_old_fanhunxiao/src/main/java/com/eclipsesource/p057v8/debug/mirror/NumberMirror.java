package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.NumberMirror */
public class NumberMirror extends ValueMirror {
    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public boolean isNumber() {
        return true;
    }

    NumberMirror(V8Object v8Object) {
        super(v8Object);
    }

    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public String toString() {
        return this.v8Object.executeStringFunction("toText", null);
    }
}
