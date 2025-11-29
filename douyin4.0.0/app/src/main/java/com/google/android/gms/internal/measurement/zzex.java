package com.google.android.gms.internal.measurement;

import java.lang.reflect.Type;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public enum zzex {
    DOUBLE(0, EnumC3544dy.SCALAR, zzfq.DOUBLE),
    FLOAT(1, EnumC3544dy.SCALAR, zzfq.FLOAT),
    INT64(2, EnumC3544dy.SCALAR, zzfq.LONG),
    UINT64(3, EnumC3544dy.SCALAR, zzfq.LONG),
    INT32(4, EnumC3544dy.SCALAR, zzfq.INT),
    FIXED64(5, EnumC3544dy.SCALAR, zzfq.LONG),
    FIXED32(6, EnumC3544dy.SCALAR, zzfq.INT),
    BOOL(7, EnumC3544dy.SCALAR, zzfq.BOOLEAN),
    STRING(8, EnumC3544dy.SCALAR, zzfq.STRING),
    MESSAGE(9, EnumC3544dy.SCALAR, zzfq.MESSAGE),
    BYTES(10, EnumC3544dy.SCALAR, zzfq.BYTE_STRING),
    UINT32(11, EnumC3544dy.SCALAR, zzfq.INT),
    ENUM(12, EnumC3544dy.SCALAR, zzfq.ENUM),
    SFIXED32(13, EnumC3544dy.SCALAR, zzfq.INT),
    SFIXED64(14, EnumC3544dy.SCALAR, zzfq.LONG),
    SINT32(15, EnumC3544dy.SCALAR, zzfq.INT),
    SINT64(16, EnumC3544dy.SCALAR, zzfq.LONG),
    GROUP(17, EnumC3544dy.SCALAR, zzfq.MESSAGE),
    DOUBLE_LIST(18, EnumC3544dy.VECTOR, zzfq.DOUBLE),
    FLOAT_LIST(19, EnumC3544dy.VECTOR, zzfq.FLOAT),
    INT64_LIST(20, EnumC3544dy.VECTOR, zzfq.LONG),
    UINT64_LIST(21, EnumC3544dy.VECTOR, zzfq.LONG),
    INT32_LIST(22, EnumC3544dy.VECTOR, zzfq.INT),
    FIXED64_LIST(23, EnumC3544dy.VECTOR, zzfq.LONG),
    FIXED32_LIST(24, EnumC3544dy.VECTOR, zzfq.INT),
    BOOL_LIST(25, EnumC3544dy.VECTOR, zzfq.BOOLEAN),
    STRING_LIST(26, EnumC3544dy.VECTOR, zzfq.STRING),
    MESSAGE_LIST(27, EnumC3544dy.VECTOR, zzfq.MESSAGE),
    BYTES_LIST(28, EnumC3544dy.VECTOR, zzfq.BYTE_STRING),
    UINT32_LIST(29, EnumC3544dy.VECTOR, zzfq.INT),
    ENUM_LIST(30, EnumC3544dy.VECTOR, zzfq.ENUM),
    SFIXED32_LIST(31, EnumC3544dy.VECTOR, zzfq.INT),
    SFIXED64_LIST(32, EnumC3544dy.VECTOR, zzfq.LONG),
    SINT32_LIST(33, EnumC3544dy.VECTOR, zzfq.INT),
    SINT64_LIST(34, EnumC3544dy.VECTOR, zzfq.LONG),
    DOUBLE_LIST_PACKED(35, EnumC3544dy.PACKED_VECTOR, zzfq.DOUBLE),
    FLOAT_LIST_PACKED(36, EnumC3544dy.PACKED_VECTOR, zzfq.FLOAT),
    INT64_LIST_PACKED(37, EnumC3544dy.PACKED_VECTOR, zzfq.LONG),
    UINT64_LIST_PACKED(38, EnumC3544dy.PACKED_VECTOR, zzfq.LONG),
    INT32_LIST_PACKED(39, EnumC3544dy.PACKED_VECTOR, zzfq.INT),
    FIXED64_LIST_PACKED(40, EnumC3544dy.PACKED_VECTOR, zzfq.LONG),
    FIXED32_LIST_PACKED(41, EnumC3544dy.PACKED_VECTOR, zzfq.INT),
    BOOL_LIST_PACKED(42, EnumC3544dy.PACKED_VECTOR, zzfq.BOOLEAN),
    UINT32_LIST_PACKED(43, EnumC3544dy.PACKED_VECTOR, zzfq.INT),
    ENUM_LIST_PACKED(44, EnumC3544dy.PACKED_VECTOR, zzfq.ENUM),
    SFIXED32_LIST_PACKED(45, EnumC3544dy.PACKED_VECTOR, zzfq.INT),
    SFIXED64_LIST_PACKED(46, EnumC3544dy.PACKED_VECTOR, zzfq.LONG),
    SINT32_LIST_PACKED(47, EnumC3544dy.PACKED_VECTOR, zzfq.INT),
    SINT64_LIST_PACKED(48, EnumC3544dy.PACKED_VECTOR, zzfq.LONG),
    GROUP_LIST(49, EnumC3544dy.VECTOR, zzfq.MESSAGE),
    MAP(50, EnumC3544dy.MAP, zzfq.VOID);
    

    /* renamed from: X */
    private static final zzex[] f22591X;

    /* renamed from: Y */
    private static final Type[] f22592Y = new Type[0];
    private final zzfq zzaz;
    private final int zzba;
    private final EnumC3544dy zzbb;
    private final Class<?> zzbc;
    private final boolean zzbd;

    zzex(int i, EnumC3544dy dyVar, zzfq zzfqVar) {
        this.zzba = i;
        this.zzbb = dyVar;
        this.zzaz = zzfqVar;
        switch (dyVar) {
            case MAP:
                this.zzbc = zzfqVar.zza();
                break;
            case VECTOR:
                this.zzbc = zzfqVar.zza();
                break;
            default:
                this.zzbc = null;
                break;
        }
        boolean z = false;
        if (dyVar == EnumC3544dy.SCALAR) {
            switch (zzfqVar) {
                case BYTE_STRING:
                case MESSAGE:
                case STRING:
                    break;
                default:
                    z = true;
                    break;
            }
        }
        this.zzbd = z;
    }

    public final int zza() {
        return this.zzba;
    }

    static {
        zzex[] values = values();
        f22591X = new zzex[values.length];
        for (zzex zzexVar : values) {
            f22591X[zzexVar.zzba] = zzexVar;
        }
    }
}
