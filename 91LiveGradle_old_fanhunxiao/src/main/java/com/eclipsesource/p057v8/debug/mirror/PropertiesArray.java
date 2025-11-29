package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.Releasable;
import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.PropertiesArray */
public class PropertiesArray implements Releasable {
    private V8Array v8Array;

    PropertiesArray(V8Array v8Array2) {
        this.v8Array = v8Array2.twin();
    }

    public PropertyMirror getProperty(int i) {
        V8Object object = this.v8Array.getObject(i);
        try {
            return new PropertyMirror(object);
        } finally {
            object.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.eclipsesource.p057v8.Releasable
    public void close() {
        if (!this.v8Array.isReleased()) {
            this.v8Array.close();
        }
    }

    @Override // com.eclipsesource.p057v8.Releasable
    @Deprecated
    public void release() {
        close();
    }

    public int length() {
        return this.v8Array.length();
    }
}
