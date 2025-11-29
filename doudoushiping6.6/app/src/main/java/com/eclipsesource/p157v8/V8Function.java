package com.eclipsesource.p157v8;

/* renamed from: com.eclipsesource.v8.V8Function */
/* loaded from: classes2.dex */
public class V8Function extends V8Object {
    public V8Function(C4580V8 v8, JavaCallback javaCallback) {
        super(v8, javaCallback);
    }

    protected V8Function(C4580V8 v8) {
        this(v8, null);
    }

    @Override // com.eclipsesource.p157v8.V8Object, com.eclipsesource.p157v8.V8Value
    protected V8Value createTwin() {
        return new V8Function(this.f13310v8);
    }

    @Override // com.eclipsesource.p157v8.V8Object
    public String toString() {
        return (this.released || this.f13310v8.isReleased()) ? "[Function released]" : super.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.eclipsesource.p157v8.V8Value
    public void initialize(long j, Object obj) {
        if (obj == null) {
            super.initialize(j, null);
            return;
        }
        long[] initNewV8Function = this.f13310v8.initNewV8Function(j);
        this.f13310v8.createAndRegisterMethodDescriptor((JavaCallback) obj, initNewV8Function[1]);
        this.released = false;
        addObjectReference(initNewV8Function[0]);
    }

    @Override // com.eclipsesource.p157v8.V8Object, com.eclipsesource.p157v8.V8Value
    public V8Function twin() {
        return (V8Function) super.twin();
    }

    public Object call(V8Object v8Object, V8Array v8Array) {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.checkRuntime(v8Object);
        this.f13310v8.checkRuntime(v8Array);
        if (v8Object == null) {
            v8Object = this.f13310v8;
        }
        return this.f13310v8.executeFunction(this.f13310v8.getV8RuntimePtr(), v8Object.isUndefined() ? this.f13310v8.getHandle() : v8Object.getHandle(), this.objectHandle, v8Array == null ? 0L : v8Array.getHandle());
    }
}
