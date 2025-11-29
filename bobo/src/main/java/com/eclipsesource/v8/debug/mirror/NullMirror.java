package com.eclipsesource.v8.debug.mirror;

import com.amazonaws.services.s3.internal.Constants;
import com.eclipsesource.v8.V8Object;

public class NullMirror extends ValueMirror {
    @Override // com.eclipsesource.v8.debug.mirror.Mirror
    public boolean isNull() {
        return true;
    }

    @Override // com.eclipsesource.v8.debug.mirror.Mirror
    public String toString() {
        return Constants.NULL_VERSION_ID;
    }

    NullMirror(V8Object v8Object) {
        super(v8Object);
    }
}
