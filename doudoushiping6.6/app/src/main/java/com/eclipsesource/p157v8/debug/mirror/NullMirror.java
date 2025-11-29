package com.eclipsesource.p157v8.debug.mirror;

import com.amazonaws.services.p092s3.internal.Constants;
import com.eclipsesource.p157v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.NullMirror */
/* loaded from: classes2.dex */
public class NullMirror extends ValueMirror {
    @Override // com.eclipsesource.p157v8.debug.mirror.Mirror
    public boolean isNull() {
        return true;
    }

    @Override // com.eclipsesource.p157v8.debug.mirror.Mirror
    public String toString() {
        return Constants.f8361n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NullMirror(V8Object v8Object) {
        super(v8Object);
    }
}
