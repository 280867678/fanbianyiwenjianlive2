package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Object;

/* loaded from: classes7.dex */
public class ArrayMirror extends ObjectMirror {
    private static final String LENGTH = "length";

    @Override // com.eclipsesource.v8.debug.mirror.Mirror
    public boolean isArray() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayMirror(V8Object v8Object) {
        super(v8Object);
    }

    public int length() {
        return this.v8Object.executeIntegerFunction(LENGTH, null);
    }
}
