package com.eclipsesource.p029v8;

import java.lang.reflect.Method;

/* renamed from: com.eclipsesource.v8.V8Object */
/* loaded from: classes7.dex */
public class V8Object extends V8Value {
    public V8Object(C1746V8 v8) {
        this(v8, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V8Object(C1746V8 v8, Object obj) {
        super(v8);
        if (v8 != null) {
            this.f1063v8.checkThread();
            initialize(this.f1063v8.getV8RuntimePtr(), obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V8Object() {
    }

    @Override // com.eclipsesource.p029v8.V8Value
    protected V8Value createTwin() {
        return new V8Object(this.f1063v8);
    }

    @Override // com.eclipsesource.p029v8.V8Value
    public V8Object twin() {
        return (V8Object) super.twin();
    }

    public boolean contains(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.contains(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public String[] getKeys() {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        return v8.getKeys(v8.getV8RuntimePtr(), this.objectHandle);
    }

    public int getType(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.getType(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public Object get(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.get(v8.getV8RuntimePtr(), 6, this.objectHandle, str);
    }

    public int getInteger(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.getInteger(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public boolean getBoolean(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.getBoolean(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public double getDouble(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.getDouble(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public String getString(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        return v8.getString(v8.getV8RuntimePtr(), this.objectHandle, str);
    }

    public V8Array getArray(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        Object obj = v8.get(v8.getV8RuntimePtr(), 5, this.objectHandle, str);
        if (obj == null || (obj instanceof V8Array)) {
            return (V8Array) obj;
        }
        throw new V8ResultUndefined();
    }

    public V8Object getObject(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        checkKey(str);
        C1746V8 v8 = this.f1063v8;
        Object obj = v8.get(v8.getV8RuntimePtr(), 6, this.objectHandle, str);
        if (obj == null || (obj instanceof V8Object)) {
            return (V8Object) obj;
        }
        throw new V8ResultUndefined();
    }

    public int executeIntegerFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        return v8.executeIntegerFunction(v8.getV8RuntimePtr(), getHandle(), str, handle);
    }

    public double executeDoubleFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        return v8.executeDoubleFunction(v8.getV8RuntimePtr(), getHandle(), str, handle);
    }

    public String executeStringFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        return v8.executeStringFunction(v8.getV8RuntimePtr(), getHandle(), str, handle);
    }

    public boolean executeBooleanFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        return v8.executeBooleanFunction(v8.getV8RuntimePtr(), getHandle(), str, handle);
    }

    public V8Array executeArrayFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        Object executeFunction = v8.executeFunction(v8.getV8RuntimePtr(), 5, this.objectHandle, str, handle);
        if (executeFunction instanceof V8Array) {
            return (V8Array) executeFunction;
        }
        throw new V8ResultUndefined();
    }

    public V8Object executeObjectFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        Object executeFunction = v8.executeFunction(v8.getV8RuntimePtr(), 6, this.objectHandle, str, handle);
        if (executeFunction instanceof V8Object) {
            return (V8Object) executeFunction;
        }
        throw new V8ResultUndefined();
    }

    public Object executeFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        return v8.executeFunction(v8.getV8RuntimePtr(), 0, this.objectHandle, str, handle);
    }

    public Object executeJSFunction(String str) {
        return executeFunction(str, null);
    }

    public Object executeJSFunction(String str, Object... objArr) {
        if (objArr == null) {
            return executeFunction(str, null);
        }
        V8Array v8Array = new V8Array(this.f1063v8.getRuntime());
        try {
            for (Object obj : objArr) {
                if (obj == null) {
                    v8Array.pushNull();
                } else if (obj instanceof V8Value) {
                    v8Array.push((V8Value) obj);
                } else if (obj instanceof Integer) {
                    v8Array.push(obj);
                } else if (obj instanceof Double) {
                    v8Array.push(obj);
                } else if (obj instanceof Long) {
                    v8Array.push(((Long) obj).doubleValue());
                } else if (obj instanceof Float) {
                    v8Array.push(((Float) obj).floatValue());
                } else if (obj instanceof Boolean) {
                    v8Array.push(obj);
                } else if (obj instanceof String) {
                    v8Array.push((String) obj);
                } else {
                    throw new IllegalArgumentException("Unsupported Object of type: " + obj.getClass());
                }
            }
            return executeFunction(str, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void executeVoidFunction(String str, V8Array v8Array) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Array);
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        C1746V8 v8 = this.f1063v8;
        v8.executeVoidFunction(v8.getV8RuntimePtr(), this.objectHandle, str, handle);
    }

    public V8Object add(String str, int i) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.add(v8.getV8RuntimePtr(), this.objectHandle, str, i);
        return this;
    }

    public V8Object add(String str, boolean z) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.add(v8.getV8RuntimePtr(), this.objectHandle, str, z);
        return this;
    }

    public V8Object add(String str, double d) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.add(v8.getV8RuntimePtr(), this.objectHandle, str, d);
        return this;
    }

    public V8Object add(String str, String str2) {
        this.f1063v8.checkThread();
        checkReleased();
        if (str2 == null) {
            C1746V8 v8 = this.f1063v8;
            v8.addNull(v8.getV8RuntimePtr(), this.objectHandle, str);
        } else if (str2.equals(C1746V8.getUndefined())) {
            C1746V8 v82 = this.f1063v8;
            v82.addUndefined(v82.getV8RuntimePtr(), this.objectHandle, str);
        } else {
            C1746V8 v83 = this.f1063v8;
            v83.add(v83.getV8RuntimePtr(), this.objectHandle, str, str2);
        }
        return this;
    }

    public V8Object add(String str, V8Value v8Value) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.checkRuntime(v8Value);
        if (v8Value == null) {
            C1746V8 v8 = this.f1063v8;
            v8.addNull(v8.getV8RuntimePtr(), this.objectHandle, str);
        } else if (v8Value.equals(C1746V8.getUndefined())) {
            C1746V8 v82 = this.f1063v8;
            v82.addUndefined(v82.getV8RuntimePtr(), this.objectHandle, str);
        } else {
            C1746V8 v83 = this.f1063v8;
            v83.addObject(v83.getV8RuntimePtr(), this.objectHandle, str, v8Value.getHandle());
        }
        return this;
    }

    public V8Object addUndefined(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.addUndefined(v8.getV8RuntimePtr(), this.objectHandle, str);
        return this;
    }

    public V8Object addNull(String str) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.addNull(v8.getV8RuntimePtr(), this.objectHandle, str);
        return this;
    }

    public V8Object setPrototype(V8Object v8Object) {
        this.f1063v8.checkThread();
        checkReleased();
        C1746V8 v8 = this.f1063v8;
        v8.setPrototype(v8.getV8RuntimePtr(), this.objectHandle, v8Object.getHandle());
        return this;
    }

    public V8Object registerJavaMethod(JavaCallback javaCallback, String str) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.registerCallback(javaCallback, getHandle(), str);
        return this;
    }

    public V8Object registerJavaMethod(JavaVoidCallback javaVoidCallback, String str) {
        this.f1063v8.checkThread();
        checkReleased();
        this.f1063v8.registerVoidCallback(javaVoidCallback, getHandle(), str);
        return this;
    }

    public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr) {
        return registerJavaMethod(obj, str, str2, clsArr, false);
    }

    public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr, boolean z) {
        this.f1063v8.checkThread();
        checkReleased();
        try {
            Method method = obj.getClass().getMethod(str, clsArr);
            method.setAccessible(true);
            this.f1063v8.registerCallback(obj, method, getHandle(), str2, z);
            return this;
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e);
        } catch (SecurityException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public String toString() {
        if (isReleased() || this.f1063v8.isReleased()) {
            return "[Object released]";
        }
        this.f1063v8.checkThread();
        C1746V8 v8 = this.f1063v8;
        return v8.toString(v8.getV8RuntimePtr(), getHandle());
    }

    private void checkKey(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.eclipsesource.v8.V8Object$Undefined */
    /* loaded from: classes7.dex */
    public static class Undefined extends V8Object {
        @Override // com.eclipsesource.p029v8.V8Value, com.eclipsesource.p029v8.Releasable, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.eclipsesource.p029v8.V8Value
        public int hashCode() {
            return 919;
        }

        @Override // com.eclipsesource.p029v8.V8Value
        public boolean isReleased() {
            return false;
        }

        @Override // com.eclipsesource.p029v8.V8Value
        public boolean isUndefined() {
            return true;
        }

        @Override // com.eclipsesource.p029v8.V8Value, com.eclipsesource.p029v8.Releasable
        @Deprecated
        public void release() {
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public String toString() {
            return "undefined";
        }

        @Override // com.eclipsesource.p029v8.V8Object, com.eclipsesource.p029v8.V8Value
        public Undefined twin() {
            return (Undefined) V8Object.super.twin();
        }

        @Override // com.eclipsesource.p029v8.V8Value
        public boolean equals(Object obj) {
            return (obj instanceof V8Object) && ((V8Object) obj).isUndefined();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object add(String str, boolean z) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Value
        public C1746V8 getRuntime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object add(String str, double d) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object add(String str, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public Object executeJSFunction(String str, Object... objArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public Object executeFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object add(String str, String str2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object add(String str, V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object addUndefined(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public boolean contains(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Array executeArrayFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public boolean executeBooleanFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public double executeDoubleFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public int executeIntegerFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object executeObjectFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public String executeStringFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public void executeVoidFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Array getArray(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public boolean getBoolean(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public double getDouble(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public int getInteger(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public String[] getKeys() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object getObject(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public String getString(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public int getType(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object registerJavaMethod(JavaCallback javaCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object registerJavaMethod(JavaVoidCallback javaVoidCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr, boolean z) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p029v8.V8Object
        public V8Object setPrototype(V8Object v8Object) {
            throw new UnsupportedOperationException();
        }
    }
}
