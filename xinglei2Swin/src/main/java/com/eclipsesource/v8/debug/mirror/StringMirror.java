package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Object;

public class StringMirror extends ValueMirror {
    public boolean isString() {
        return true;
    }

    StringMirror(V8Object v8Object) {
        super(v8Object);
    }

    public String toString() {
        return this.v8Object.executeStringFunction("toText", null);
    }
}
