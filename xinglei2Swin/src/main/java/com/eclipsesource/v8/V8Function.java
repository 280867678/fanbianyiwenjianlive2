package com.eclipsesource.v8;

public class V8Function extends V8Object {
    public V8Function(V8 v8, JavaCallback javaCallback) {
        super(v8, javaCallback);
    }

    protected V8Function(V8 v8) {
        this(v8, null);
    }

    protected V8Value createTwin() {
        return new V8Function(this.v8);
    }

    public String toString() {
        if (!this.released) {
            if (!this.v8.isReleased()) {
                return super.toString();
            }
        }
        return "[Function released]";
    }

    protected void initialize(long j, Object obj) {
        if (obj == null) {
            super.initialize(j, null);
            return;
        }
        JavaCallback javaCallback = (JavaCallback) obj;
        j = this.v8.initNewV8Function(j);
        this.v8.createAndRegisterMethodDescriptor(javaCallback, j[1]);
        this.released = false;
        addObjectReference(j[0]);
    }

    public V8Function twin() {
        return (V8Function) super.twin();
    }

    public Object call(V8Object v8Object, V8Array v8Array) {
        long j;
        this.v8.checkThread();
        checkReleased();
        this.v8.checkRuntime(v8Object);
        this.v8.checkRuntime(v8Array);
        if (v8Object == null) {
            v8Object = this.v8;
        }
        if (v8Array == null) {
            j = 0;
        } else {
            j = v8Array.getHandle();
        }
        long j2 = j;
        if (v8Object.isUndefined() != null) {
            v8Object = this.v8;
        }
        long handle = v8Object.getHandle();
        V8 v8 = this.v8;
        return v8.executeFunction(v8.getV8RuntimePtr(), handle, this.objectHandle, j2);
    }
}
