package com.eclipsesource.v8;

public class V8Array extends V8Object {

    static class Undefined extends V8Array {
        public void close() {
        }

        public int hashCode() {
            return 919;
        }

        public boolean isReleased() {
            return false;
        }

        public boolean isUndefined() {
            return true;
        }

        @Deprecated
        public void release() {
        }

        public String toString() {
            return "undefined";
        }

        public Undefined twin() {
            return (Undefined) super.twin();
        }

        public boolean equals(Object obj) {
            return (!(obj instanceof V8Object) || ((V8Object) obj).isUndefined() == null) ? null : true;
        }

        public V8 getRuntime() {
            throw new UnsupportedOperationException();
        }

        public V8Object add(String str, boolean z) {
            throw new UnsupportedOperationException();
        }

        public V8Object add(String str, double d) {
            throw new UnsupportedOperationException();
        }

        public V8Object add(String str, int i) {
            throw new UnsupportedOperationException();
        }

        public V8Object add(String str, String str2) {
            throw new UnsupportedOperationException();
        }

        public V8Object add(String str, V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        public V8Object addUndefined(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean contains(String str) {
            throw new UnsupportedOperationException();
        }

        public V8Array executeArrayFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public boolean executeBooleanFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public double executeDoubleFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public int executeIntegerFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public V8Object executeObjectFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public String executeStringFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public void executeVoidFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        public V8Array getArray(String str) {
            throw new UnsupportedOperationException();
        }

        public boolean getBoolean(String str) {
            throw new UnsupportedOperationException();
        }

        public double getDouble(String str) {
            throw new UnsupportedOperationException();
        }

        public int getInteger(String str) {
            throw new UnsupportedOperationException();
        }

        public String[] getKeys() {
            throw new UnsupportedOperationException();
        }

        public V8Object getObject(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        public String getString(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        public int getType(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        public V8Object registerJavaMethod(JavaCallback javaCallback, String str) {
            throw new UnsupportedOperationException();
        }

        public V8Object registerJavaMethod(JavaVoidCallback javaVoidCallback, String str) {
            throw new UnsupportedOperationException();
        }

        public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr, boolean z) {
            throw new UnsupportedOperationException();
        }

        public V8Object setPrototype(V8Object v8Object) {
            throw new UnsupportedOperationException();
        }

        public Object get(int i) {
            throw new UnsupportedOperationException();
        }

        public V8Array getArray(int i) {
            throw new UnsupportedOperationException();
        }

        public boolean getBoolean(int i) {
            throw new UnsupportedOperationException();
        }

        public boolean[] getBooleans(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public byte[] getBytes(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public int getBytes(int i, int i2, byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        public byte getByte(int i) {
            throw new UnsupportedOperationException();
        }

        public int getBooleans(int i, int i2, boolean[] zArr) {
            throw new UnsupportedOperationException();
        }

        public double getDouble(int i) {
            throw new UnsupportedOperationException();
        }

        public double[] getDoubles(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public int getDoubles(int i, int i2, double[] dArr) {
            throw new UnsupportedOperationException();
        }

        public int getInteger(int i) {
            throw new UnsupportedOperationException();
        }

        public int[] getIntegers(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public int getIntegers(int i, int i2, int[] iArr) {
            throw new UnsupportedOperationException();
        }

        public V8Object getObject(int i) {
            throw new UnsupportedOperationException();
        }

        public String getString(int i) {
            throw new UnsupportedOperationException();
        }

        public String[] getStrings(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public int getStrings(int i, int i2, String[] strArr) {
            throw new UnsupportedOperationException();
        }

        public int getType() {
            throw new UnsupportedOperationException();
        }

        public int getType(int i) {
            throw new UnsupportedOperationException();
        }

        public int getType(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        public int length() {
            throw new UnsupportedOperationException();
        }

        public V8Array push(boolean z) {
            throw new UnsupportedOperationException();
        }

        public V8Array push(double d) {
            throw new UnsupportedOperationException();
        }

        public V8Array push(int i) {
            throw new UnsupportedOperationException();
        }

        public V8Array push(String str) {
            throw new UnsupportedOperationException();
        }

        public V8Array push(V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        public V8Array pushUndefined() {
            throw new UnsupportedOperationException();
        }
    }

    protected V8Array() {
    }

    public V8Array(V8 v8) {
        super(v8);
        v8.checkThread();
    }

    protected V8Array(V8 v8, Object obj) {
        super(v8, obj);
    }

    protected V8Value createTwin() {
        return new V8Array(this.v8);
    }

    public V8Array twin() {
        return (V8Array) super.twin();
    }

    public String toString() {
        if (!this.released) {
            if (!this.v8.isReleased()) {
                return super.toString();
            }
        }
        return "[Array released]";
    }

    protected void initialize(long j, Object obj) {
        j = this.v8.initNewV8Array(j);
        this.released = null;
        addObjectReference(j);
    }

    public int length() {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetSize(v8.getV8RuntimePtr(), getHandle());
    }

    public int getType(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.getType(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public int getType() {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.getArrayType(v8.getV8RuntimePtr(), getHandle());
    }

    public int getType(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.getType(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getInteger(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetInteger(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public boolean getBoolean(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetBoolean(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public byte getByte(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetByte(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public double getDouble(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetDouble(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public String getString(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetString(v8.getV8RuntimePtr(), getHandle(), i);
    }

    public int[] getIntegers(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetIntegers(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getIntegers(int i, int i2, int[] iArr) {
        this.v8.checkThread();
        checkReleased();
        if (i2 <= iArr.length) {
            V8 v8 = this.v8;
            return v8.arrayGetIntegers(v8.getV8RuntimePtr(), getHandle(), i, i2, iArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public double[] getDoubles(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetDoubles(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getDoubles(int i, int i2, double[] dArr) {
        this.v8.checkThread();
        checkReleased();
        if (i2 <= dArr.length) {
            V8 v8 = this.v8;
            return v8.arrayGetDoubles(v8.getV8RuntimePtr(), getHandle(), i, i2, dArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public boolean[] getBooleans(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetBooleans(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public byte[] getBytes(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetBytes(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getBooleans(int i, int i2, boolean[] zArr) {
        this.v8.checkThread();
        checkReleased();
        if (i2 <= zArr.length) {
            V8 v8 = this.v8;
            return v8.arrayGetBooleans(v8.getV8RuntimePtr(), getHandle(), i, i2, zArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getBytes(int i, int i2, byte[] bArr) {
        this.v8.checkThread();
        checkReleased();
        if (i2 <= bArr.length) {
            V8 v8 = this.v8;
            return v8.arrayGetBytes(v8.getV8RuntimePtr(), getHandle(), i, i2, bArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public String[] getStrings(int i, int i2) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGetStrings(v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getStrings(int i, int i2, String[] strArr) {
        this.v8.checkThread();
        checkReleased();
        if (i2 <= strArr.length) {
            V8 v8 = this.v8;
            return v8.arrayGetStrings(v8.getV8RuntimePtr(), getHandle(), i, i2, strArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public Object get(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        return v8.arrayGet(v8.getV8RuntimePtr(), 6, this.objectHandle, i);
    }

    public V8Array getArray(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        i = v8.arrayGet(v8.getV8RuntimePtr(), 5, this.objectHandle, i);
        if (i != 0) {
            if (!(i instanceof V8Array)) {
                throw new V8ResultUndefined();
            }
        }
        return (V8Array) i;
    }

    public V8Object getObject(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        i = v8.arrayGet(v8.getV8RuntimePtr(), 6, this.objectHandle, i);
        if (i != 0) {
            if (!(i instanceof V8Object)) {
                throw new V8ResultUndefined();
            }
        }
        return (V8Object) i;
    }

    public V8Array push(int i) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        v8.addArrayIntItem(v8.getV8RuntimePtr(), getHandle(), i);
        return this;
    }

    public V8Array push(boolean z) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        v8.addArrayBooleanItem(v8.getV8RuntimePtr(), getHandle(), z);
        return this;
    }

    public V8Array push(double d) {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        v8.addArrayDoubleItem(v8.getV8RuntimePtr(), getHandle(), d);
        return this;
    }

    public V8Array push(String str) {
        this.v8.checkThread();
        checkReleased();
        if (str == null) {
            str = this.v8;
            str.addArrayNullItem(str.getV8RuntimePtr(), getHandle());
        } else if (str.equals(V8.getUndefined())) {
            str = this.v8;
            str.addArrayUndefinedItem(str.getV8RuntimePtr(), getHandle());
        } else {
            V8 v8 = this.v8;
            v8.addArrayStringItem(v8.getV8RuntimePtr(), getHandle(), str);
        }
        return this;
    }

    public V8Array push(V8Value v8Value) {
        this.v8.checkThread();
        checkReleased();
        this.v8.checkRuntime(v8Value);
        if (v8Value == null) {
            v8Value = this.v8;
            v8Value.addArrayNullItem(v8Value.getV8RuntimePtr(), getHandle());
        } else if (v8Value.equals(V8.getUndefined())) {
            v8Value = this.v8;
            v8Value.addArrayUndefinedItem(v8Value.getV8RuntimePtr(), getHandle());
        } else {
            V8 v8 = this.v8;
            v8.addArrayObjectItem(v8.getV8RuntimePtr(), getHandle(), v8Value.getHandle());
        }
        return this;
    }

    public V8Array push(Object obj) {
        Object obj2 = obj;
        this.v8.checkThread();
        checkReleased();
        boolean z = obj2 instanceof V8Value;
        if (z) {
            r0.v8.checkRuntime((V8Value) obj2);
        }
        V8 v8;
        if (obj2 == null) {
            v8 = r0.v8;
            v8.addArrayNullItem(v8.getV8RuntimePtr(), getHandle());
        } else if (obj2.equals(V8.getUndefined())) {
            v8 = r0.v8;
            v8.addArrayUndefinedItem(v8.getV8RuntimePtr(), getHandle());
        } else if (obj2 instanceof Double) {
            r4 = r0.v8;
            r4.addArrayDoubleItem(r4.getV8RuntimePtr(), getHandle(), ((Double) obj2).doubleValue());
        } else if (obj2 instanceof Integer) {
            r4 = r0.v8;
            r4.addArrayIntItem(r4.getV8RuntimePtr(), getHandle(), ((Integer) obj2).intValue());
        } else if (obj2 instanceof Float) {
            r4 = r0.v8;
            r4.addArrayDoubleItem(r4.getV8RuntimePtr(), getHandle(), ((Float) obj2).doubleValue());
        } else if (obj2 instanceof Number) {
            r4 = r0.v8;
            r4.addArrayDoubleItem(r4.getV8RuntimePtr(), getHandle(), ((Number) obj2).doubleValue());
        } else if (obj2 instanceof Boolean) {
            r4 = r0.v8;
            r4.addArrayBooleanItem(r4.getV8RuntimePtr(), getHandle(), ((Boolean) obj2).booleanValue());
        } else if (obj2 instanceof String) {
            r4 = r0.v8;
            r4.addArrayStringItem(r4.getV8RuntimePtr(), getHandle(), (String) obj2);
        } else if (z) {
            V8 v82 = r0.v8;
            v82.addArrayObjectItem(v82.getV8RuntimePtr(), getHandle(), ((V8Value) obj2).getHandle());
        } else {
            throw new IllegalArgumentException();
        }
        return r0;
    }

    public V8Array pushNull() {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        v8.addArrayNullItem(v8.getV8RuntimePtr(), getHandle());
        return this;
    }

    public V8Array pushUndefined() {
        this.v8.checkThread();
        checkReleased();
        V8 v8 = this.v8;
        v8.addArrayUndefinedItem(v8.getV8RuntimePtr(), getHandle());
        return this;
    }
}
