package com.crashlytics.android.core;

/* loaded from: classes2.dex */
final class WireFormat {

    /* renamed from: a */
    public static final int f12241a = 0;

    /* renamed from: b */
    public static final int f12242b = 1;

    /* renamed from: c */
    public static final int f12243c = 2;

    /* renamed from: d */
    public static final int f12244d = 3;

    /* renamed from: e */
    public static final int f12245e = 4;

    /* renamed from: f */
    public static final int f12246f = 5;

    /* renamed from: g */
    static final int f12247g = 3;

    /* renamed from: h */
    static final int f12248h = 7;

    /* renamed from: i */
    static final int f12249i = 1;

    /* renamed from: j */
    static final int f12250j = 2;

    /* renamed from: k */
    static final int f12251k = 3;

    /* renamed from: l */
    static final int f12252l = m56599a(1, 3);

    /* renamed from: m */
    static final int f12253m = m56599a(1, 4);

    /* renamed from: n */
    static final int f12254n = m56599a(2, 0);

    /* renamed from: o */
    static final int f12255o = m56599a(3, 2);

    /* renamed from: a */
    static int m56600a(int i) {
        return i & 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m56599a(int i, int i2) {
        return (i << 3) | i2;
    }

    /* renamed from: b */
    public static int m56598b(int i) {
        return i >>> 3;
    }

    private WireFormat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(false),
        STRING(""),
        BYTE_STRING(C4227e.f12363a),
        ENUM(null),
        MESSAGE(null);
        
        private final Object defaultDefault;

        JavaType(Object obj) {
            this.defaultDefault = obj;
        }

        Object getDefaultDefault() {
            return this.defaultDefault;
        }
    }

    /* loaded from: classes2.dex */
    enum FieldType {
        DOUBLE(JavaType.DOUBLE, 1),
        FLOAT(JavaType.FLOAT, 5),
        INT64(JavaType.LONG, 0),
        UINT64(JavaType.LONG, 0),
        INT32(JavaType.INT, 0),
        FIXED64(JavaType.LONG, 1),
        FIXED32(JavaType.INT, 5),
        BOOL(JavaType.BOOLEAN, 0),
        STRING(JavaType.STRING, 2) { // from class: com.crashlytics.android.core.WireFormat.FieldType.1
            @Override // com.crashlytics.android.core.WireFormat.FieldType
            public boolean isPackable() {
                return false;
            }
        },
        GROUP(JavaType.MESSAGE, 3) { // from class: com.crashlytics.android.core.WireFormat.FieldType.2
            @Override // com.crashlytics.android.core.WireFormat.FieldType
            public boolean isPackable() {
                return false;
            }
        },
        MESSAGE(JavaType.MESSAGE, 2) { // from class: com.crashlytics.android.core.WireFormat.FieldType.3
            @Override // com.crashlytics.android.core.WireFormat.FieldType
            public boolean isPackable() {
                return false;
            }
        },
        BYTES(JavaType.BYTE_STRING, 2) { // from class: com.crashlytics.android.core.WireFormat.FieldType.4
            @Override // com.crashlytics.android.core.WireFormat.FieldType
            public boolean isPackable() {
                return false;
            }
        },
        UINT32(JavaType.INT, 0),
        ENUM(JavaType.ENUM, 0),
        SFIXED32(JavaType.INT, 5),
        SFIXED64(JavaType.LONG, 1),
        SINT32(JavaType.INT, 0),
        SINT64(JavaType.LONG, 0);
        
        private final JavaType javaType;
        private final int wireType;

        public boolean isPackable() {
            return true;
        }

        FieldType(JavaType javaType, int i) {
            this.javaType = javaType;
            this.wireType = i;
        }

        public JavaType getJavaType() {
            return this.javaType;
        }

        public int getWireType() {
            return this.wireType;
        }
    }
}
