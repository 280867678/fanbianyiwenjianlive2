package com.eclipsesource.v8;

public class V8TypedArray extends V8Array {
    public V8TypedArray(V8 v8, V8ArrayBuffer v8ArrayBuffer, int i, int i2, int i3) {
        super(v8, new V8TypedArray$V8ArrayData(v8ArrayBuffer, i2, i3, i));
    }

    private V8TypedArray(V8 v8) {
        super(v8);
    }

    protected V8Value createTwin() {
        this.v8.checkThread();
        checkReleased();
        return new V8TypedArray(this.v8);
    }

    public Object get(int i) {
        this.v8.checkThread();
        checkReleased();
        int type = getType();
        if (type == 1) {
            return super.get(i);
        }
        if (type == 2) {
            return super.get(i);
        }
        if (type == 9) {
            return Byte.valueOf(((Number) super.get(i)).byteValue());
        }
        switch (type) {
            case 11:
                return Short.valueOf((short) (((Number) super.get(i)).shortValue() & 255));
            case 12:
                return Short.valueOf((short) (((Number) super.get(i)).byteValue() & 255));
            case 13:
                return Short.valueOf(((Number) super.get(i)).shortValue());
            case 14:
                return Integer.valueOf(((Integer) super.get(i)).intValue() & 65535);
            case 15:
                return Long.valueOf(-1 & ((Number) super.get(i)).longValue());
            case 16:
                return Float.valueOf(((Number) super.get(i)).floatValue());
            default:
                return 0;
        }
    }

    public V8ArrayBuffer getBuffer() {
        return (V8ArrayBuffer) get("buffer");
    }

    protected void initialize(long j, Object obj) {
        this.v8.checkThread();
        if (obj == null) {
            super.initialize(j, obj);
            return;
        }
        V8TypedArray$V8ArrayData v8TypedArray$V8ArrayData = (V8TypedArray$V8ArrayData) obj;
        checkArrayProperties(v8TypedArray$V8ArrayData);
        j = createTypedArray(j, v8TypedArray$V8ArrayData);
        this.released = null;
        addObjectReference(j);
    }

    private long createTypedArray(long j, V8TypedArray$V8ArrayData v8TypedArray$V8ArrayData) {
        int access$000 = V8TypedArray$V8ArrayData.access$000(v8TypedArray$V8ArrayData);
        if (access$000 == 1) {
            return this.v8.initNewV8Int32Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
        } else if (access$000 == 2) {
            return this.v8.initNewV8Float64Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
        } else if (access$000 != 9) {
            switch (access$000) {
                case 11:
                    return this.v8.initNewV8UInt8Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                case 12:
                    return this.v8.initNewV8UInt8ClampedArray(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                case 13:
                    return this.v8.initNewV8Int16Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                case 14:
                    return this.v8.initNewV8UInt16Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                case 15:
                    return this.v8.initNewV8UInt32Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                case 16:
                    return this.v8.initNewV8Float32Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
                default:
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cannot create a typed array of type ");
                    stringBuilder.append(V8Value.getStringRepresentation(V8TypedArray$V8ArrayData.access$000(v8TypedArray$V8ArrayData)));
                    throw new IllegalArgumentException(stringBuilder.toString());
            }
        } else {
            return this.v8.initNewV8Int8Array(j, V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).objectHandle, V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData), V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData));
        }
    }

    public static int getStructureSize(int i) {
        if (i != 1) {
            if (i == 2) {
                return 8;
            }
            if (i != 9) {
                switch (i) {
                    case 11:
                    case 12:
                        break;
                    case 13:
                    case 14:
                        return 2;
                    case 15:
                    case 16:
                        break;
                    default:
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Cannot create a typed array of type ");
                        stringBuilder.append(V8Value.getStringRepresentation(i));
                        throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            return 1;
        }
        return 4;
    }

    private void checkArrayProperties(V8TypedArray$V8ArrayData v8TypedArray$V8ArrayData) {
        checkOffset(v8TypedArray$V8ArrayData);
        checkSize(v8TypedArray$V8ArrayData);
    }

    private void checkSize(V8TypedArray$V8ArrayData v8TypedArray$V8ArrayData) {
        String str = "RangeError: Invalid typed array length";
        if (V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData) < 0) {
            throw new IllegalStateException(str);
        } else if ((V8TypedArray$V8ArrayData.access$300(v8TypedArray$V8ArrayData) * getStructureSize(V8TypedArray$V8ArrayData.access$000(v8TypedArray$V8ArrayData))) + V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData) > V8TypedArray$V8ArrayData.access$100(v8TypedArray$V8ArrayData).limit()) {
            throw new IllegalStateException(str);
        }
    }

    private void checkOffset(V8TypedArray$V8ArrayData v8TypedArray$V8ArrayData) {
        if (V8TypedArray$V8ArrayData.access$200(v8TypedArray$V8ArrayData) % getStructureSize(V8TypedArray$V8ArrayData.access$000(v8TypedArray$V8ArrayData)) != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RangeError: Start offset of Int32Array must be a multiple of ");
            stringBuilder.append(getStructureSize(V8TypedArray$V8ArrayData.access$000(v8TypedArray$V8ArrayData)));
            throw new IllegalStateException(stringBuilder.toString());
        }
    }
}
