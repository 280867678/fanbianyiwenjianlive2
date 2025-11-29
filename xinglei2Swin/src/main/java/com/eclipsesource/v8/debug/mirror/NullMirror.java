package com.eclipsesource.v8.debug.mirror;

import com.amazonaws.services.s3.internal.Constants;
import com.eclipsesource.v8.V8Object;

public class NullMirror extends ValueMirror {
    public boolean isNull() {
        return true;
    }

    public String toString() {
        return Constants.NULL_VERSION_ID;
    }

    NullMirror(V8Object v8Object) {
        super(v8Object);
    }
}
