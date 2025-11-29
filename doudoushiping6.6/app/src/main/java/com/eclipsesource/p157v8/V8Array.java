package com.eclipsesource.p157v8;

/* renamed from: com.eclipsesource.v8.V8Array */
/* loaded from: classes2.dex */
public class V8Array extends V8Object {
    protected V8Array() {
    }

    public V8Array(C4580V8 v8) {
        super(v8);
        v8.checkThread();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V8Array(C4580V8 v8, Object obj) {
        super(v8, obj);
    }

    @Override // com.eclipsesource.p157v8.V8Object, com.eclipsesource.p157v8.V8Value
    protected V8Value createTwin() {
        return new V8Array(this.f13310v8);
    }

    @Override // com.eclipsesource.p157v8.V8Object, com.eclipsesource.p157v8.V8Value
    public V8Array twin() {
        return (V8Array) super.twin();
    }

    @Override // com.eclipsesource.p157v8.V8Object
    public String toString() {
        return (this.released || this.f13310v8.isReleased()) ? "[Array released]" : super.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.eclipsesource.p157v8.V8Value
    public void initialize(long j, Object obj) {
        long initNewV8Array = this.f13310v8.initNewV8Array(j);
        this.released = false;
        addObjectReference(initNewV8Array);
    }

    public int length() {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetSize(this.f13310v8.getV8RuntimePtr(), getHandle());
    }

    public int getType(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.getType(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public int getType() {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.getArrayType(this.f13310v8.getV8RuntimePtr(), getHandle());
    }

    public int getType(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.getType(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getInteger(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetInteger(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public boolean getBoolean(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetBoolean(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public byte getByte(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetByte(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public double getDouble(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetDouble(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public String getString(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetString(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
    }

    public int[] getIntegers(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetIntegers(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getIntegers(int i, int i2, int[] iArr) {
        this.f13310v8.checkThread();
        checkReleased();
        if (i2 <= iArr.length) {
            return this.f13310v8.arrayGetIntegers(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2, iArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public double[] getDoubles(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetDoubles(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getDoubles(int i, int i2, double[] dArr) {
        this.f13310v8.checkThread();
        checkReleased();
        if (i2 <= dArr.length) {
            return this.f13310v8.arrayGetDoubles(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2, dArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public boolean[] getBooleans(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetBooleans(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public byte[] getBytes(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetBytes(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getBooleans(int i, int i2, boolean[] zArr) {
        this.f13310v8.checkThread();
        checkReleased();
        if (i2 <= zArr.length) {
            return this.f13310v8.arrayGetBooleans(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2, zArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getBytes(int i, int i2, byte[] bArr) {
        this.f13310v8.checkThread();
        checkReleased();
        if (i2 <= bArr.length) {
            return this.f13310v8.arrayGetBytes(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2, bArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public String[] getStrings(int i, int i2) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGetStrings(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2);
    }

    public int getStrings(int i, int i2, String[] strArr) {
        this.f13310v8.checkThread();
        checkReleased();
        if (i2 <= strArr.length) {
            return this.f13310v8.arrayGetStrings(this.f13310v8.getV8RuntimePtr(), getHandle(), i, i2, strArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public Object get(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        return this.f13310v8.arrayGet(this.f13310v8.getV8RuntimePtr(), 6, this.objectHandle, i);
    }

    public V8Array getArray(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        Object arrayGet = this.f13310v8.arrayGet(this.f13310v8.getV8RuntimePtr(), 5, this.objectHandle, i);
        if (arrayGet == null || (arrayGet instanceof V8Array)) {
            return (V8Array) arrayGet;
        }
        throw new V8ResultUndefined();
    }

    public V8Object getObject(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        Object arrayGet = this.f13310v8.arrayGet(this.f13310v8.getV8RuntimePtr(), 6, this.objectHandle, i);
        if (arrayGet == null || (arrayGet instanceof V8Object)) {
            return (V8Object) arrayGet;
        }
        throw new V8ResultUndefined();
    }

    public V8Array push(int i) {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.addArrayIntItem(this.f13310v8.getV8RuntimePtr(), getHandle(), i);
        return this;
    }

    public V8Array push(boolean z) {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.addArrayBooleanItem(this.f13310v8.getV8RuntimePtr(), getHandle(), z);
        return this;
    }

    public V8Array push(double d) {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.addArrayDoubleItem(this.f13310v8.getV8RuntimePtr(), getHandle(), d);
        return this;
    }

    public V8Array push(String str) {
        this.f13310v8.checkThread();
        checkReleased();
        if (str == null) {
            this.f13310v8.addArrayNullItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else if (str.equals(C4580V8.getUndefined())) {
            this.f13310v8.addArrayUndefinedItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else {
            this.f13310v8.addArrayStringItem(this.f13310v8.getV8RuntimePtr(), getHandle(), str);
        }
        return this;
    }

    public V8Array push(V8Value v8Value) {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.checkRuntime(v8Value);
        if (v8Value == null) {
            this.f13310v8.addArrayNullItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else if (v8Value.equals(C4580V8.getUndefined())) {
            this.f13310v8.addArrayUndefinedItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else {
            this.f13310v8.addArrayObjectItem(this.f13310v8.getV8RuntimePtr(), getHandle(), v8Value.getHandle());
        }
        return this;
    }

    public V8Array push(Object obj) {
        this.f13310v8.checkThread();
        checkReleased();
        boolean z = obj instanceof V8Value;
        if (z) {
            this.f13310v8.checkRuntime((V8Value) obj);
        }
        if (obj == null) {
            this.f13310v8.addArrayNullItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else if (obj.equals(C4580V8.getUndefined())) {
            this.f13310v8.addArrayUndefinedItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        } else if (obj instanceof Double) {
            this.f13310v8.addArrayDoubleItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((Double) obj).doubleValue());
        } else if (obj instanceof Integer) {
            this.f13310v8.addArrayIntItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((Integer) obj).intValue());
        } else if (obj instanceof Float) {
            this.f13310v8.addArrayDoubleItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((Float) obj).doubleValue());
        } else if (obj instanceof Number) {
            this.f13310v8.addArrayDoubleItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            this.f13310v8.addArrayBooleanItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((Boolean) obj).booleanValue());
        } else if (obj instanceof String) {
            this.f13310v8.addArrayStringItem(this.f13310v8.getV8RuntimePtr(), getHandle(), (String) obj);
        } else if (z) {
            this.f13310v8.addArrayObjectItem(this.f13310v8.getV8RuntimePtr(), getHandle(), ((V8Value) obj).getHandle());
        } else {
            throw new IllegalArgumentException();
        }
        return this;
    }

    public V8Array pushNull() {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.addArrayNullItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        return this;
    }

    public V8Array pushUndefined() {
        this.f13310v8.checkThread();
        checkReleased();
        this.f13310v8.addArrayUndefinedItem(this.f13310v8.getV8RuntimePtr(), getHandle());
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.eclipsesource.v8.V8Array$Undefined */
    /* loaded from: classes2.dex */
    public static class Undefined extends V8Array {
        @Override // com.eclipsesource.p157v8.V8Value, com.eclipsesource.p157v8.Releasable, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.eclipsesource.p157v8.V8Value
        public int hashCode() {
            return 919;
        }

        @Override // com.eclipsesource.p157v8.V8Value
        public boolean isReleased() {
            return false;
        }

        @Override // com.eclipsesource.p157v8.V8Value
        public boolean isUndefined() {
            return true;
        }

        @Override // com.eclipsesource.p157v8.V8Value, com.eclipsesource.p157v8.Releasable
        @Deprecated
        public void release() {
        }

        @Override // com.eclipsesource.p157v8.V8Array, com.eclipsesource.p157v8.V8Object
        public String toString() {
            return "undefined";
        }

        @Override // com.eclipsesource.p157v8.V8Array, com.eclipsesource.p157v8.V8Object, com.eclipsesource.p157v8.V8Value
        public Undefined twin() {
            return (Undefined) V8Array.super.twin();
        }

        @Override // com.eclipsesource.p157v8.V8Value
        public boolean equals(Object obj) {
            return (obj instanceof V8Object) && ((V8Object) obj).isUndefined();
        }

        @Override // com.eclipsesource.p157v8.V8Value
        public C4580V8 getRuntime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object add(String str, boolean z) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object add(String str, double d) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object add(String str, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object add(String str, String str2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object add(String str, V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object addUndefined(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public boolean contains(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Array executeArrayFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public boolean executeBooleanFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public double executeDoubleFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public int executeIntegerFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object executeObjectFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public String executeStringFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public void executeVoidFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Array getArray(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public boolean getBoolean(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public double getDouble(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public int getInteger(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public String[] getKeys() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object getObject(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public String getString(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public int getType(String str) throws V8ResultUndefined {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object registerJavaMethod(JavaCallback javaCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object registerJavaMethod(JavaVoidCallback javaVoidCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr, boolean z) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Object
        public V8Object setPrototype(V8Object v8Object) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public Object get(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array getArray(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public boolean getBoolean(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public boolean[] getBooleans(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public byte[] getBytes(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getBytes(int i, int i2, byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public byte getByte(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getBooleans(int i, int i2, boolean[] zArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public double getDouble(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public double[] getDoubles(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getDoubles(int i, int i2, double[] dArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getInteger(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int[] getIntegers(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getIntegers(int i, int i2, int[] iArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Object getObject(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public String getString(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public String[] getStrings(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getStrings(int i, int i2, String[] strArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getType() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getType(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int getType(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public int length() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array push(boolean z) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array push(double d) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array push(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array push(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array push(V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.p157v8.V8Array
        public V8Array pushUndefined() {
            throw new UnsupportedOperationException();
        }
    }
}
