package com.eclipsesource.v8.debug.mirror;

import com.amazonaws.services.s3.internal.Constants;
import com.eclipsesource.v8.V8Object;

/* loaded from: classes7.dex */
public class NullMirror extends ValueMirror {
    @Override // com.eclipsesource.v8.debug.mirror.Mirror
    public boolean isNull() {
        return true;
    }

    @Override // com.eclipsesource.v8.debug.mirror.Mirror
    public String toString() {
        return Constants.NULL_VERSION_ID;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NullMirror(V8Object v8Object) {
        super(v8Object);
    }
}
