package com.google.firebase.crashlytics.internal.proto;

/* loaded from: classes2.dex */
public final class WireFormat {

    /* renamed from: a */
    public static final int f27343a = m15737a(1, 3);

    /* renamed from: b */
    public static final int f27344b = m15737a(1, 4);

    /* renamed from: c */
    public static final int f27345c = m15737a(2, 0);

    /* renamed from: d */
    public static final int f27346d = m15737a(3, 2);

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
        STRING(JavaType.STRING, 2) { // from class: com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.1
        },
        GROUP(JavaType.MESSAGE, 3) { // from class: com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.2
        },
        MESSAGE(JavaType.MESSAGE, 2) { // from class: com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.3
        },
        BYTES(JavaType.BYTE_STRING, 2) { // from class: com.google.firebase.crashlytics.internal.proto.WireFormat.FieldType.4
        },
        UINT32(JavaType.INT, 0),
        ENUM(JavaType.ENUM, 0),
        SFIXED32(JavaType.INT, 5),
        SFIXED64(JavaType.LONG, 1),
        SINT32(JavaType.INT, 0),
        SINT64(JavaType.LONG, 0);
        

        /* renamed from: t */
        public final JavaType f27366t;

        /* renamed from: u */
        public final int f27367u;

        FieldType(JavaType javaType, int i) {
            this.f27366t = javaType;
            this.f27367u = i;
        }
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
        BYTE_STRING(ByteString.f27329a),
        ENUM(null),
        MESSAGE(null);
        

        /* renamed from: k */
        public final Object f27378k;

        JavaType(Object obj) {
            this.f27378k = obj;
        }
    }

    /* renamed from: a */
    public static int m15737a(int i, int i2) {
        return (i << 3) | i2;
    }
}
