package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.NullMirror */
public class NullMirror extends ValueMirror {
    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public boolean isNull() {
        return true;
    }

    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public String toString() {
        return "null";
    }

    NullMirror(V8Object v8Object) {
        super(v8Object);
    }
}
