package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.ArrayMirror */
public class ArrayMirror extends ObjectMirror {
    private static final String LENGTH = "length";

    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
    public boolean isArray() {
        return true;
    }

    ArrayMirror(V8Object v8Object) {
        super(v8Object);
    }

    public int length() {
        return this.v8Object.executeIntegerFunction(LENGTH, null);
    }
}
