package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.UndefinedMirror */
public class UndefinedMirror extends ValueMirror {
    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public boolean isUndefined() {
        return true;
    }

    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public String toString() {
        return "undefined";
    }

    UndefinedMirror(V8Object v8Object) {
        super(v8Object);
    }
}
