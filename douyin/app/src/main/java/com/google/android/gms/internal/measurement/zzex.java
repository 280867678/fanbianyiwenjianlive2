package com.google.android.gms.internal.measurement;

import java.lang.reflect.Type;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public enum zzex {
    DOUBLE(0, y3.SCALAR, zzfq.DOUBLE),
    FLOAT(1, y3.SCALAR, zzfq.FLOAT),
    INT64(2, y3.SCALAR, zzfq.LONG),
    UINT64(3, y3.SCALAR, zzfq.LONG),
    INT32(4, y3.SCALAR, zzfq.INT),
    FIXED64(5, y3.SCALAR, zzfq.LONG),
    FIXED32(6, y3.SCALAR, zzfq.INT),
    BOOL(7, y3.SCALAR, zzfq.BOOLEAN),
    STRING(8, y3.SCALAR, zzfq.STRING),
    MESSAGE(9, y3.SCALAR, zzfq.MESSAGE),
    BYTES(10, y3.SCALAR, zzfq.BYTE_STRING),
    UINT32(11, y3.SCALAR, zzfq.INT),
    ENUM(12, y3.SCALAR, zzfq.ENUM),
    SFIXED32(13, y3.SCALAR, zzfq.INT),
    SFIXED64(14, y3.SCALAR, zzfq.LONG),
    SINT32(15, y3.SCALAR, zzfq.INT),
    SINT64(16, y3.SCALAR, zzfq.LONG),
    GROUP(17, y3.SCALAR, zzfq.MESSAGE),
    DOUBLE_LIST(18, y3.VECTOR, zzfq.DOUBLE),
    FLOAT_LIST(19, y3.VECTOR, zzfq.FLOAT),
    INT64_LIST(20, y3.VECTOR, zzfq.LONG),
    UINT64_LIST(21, y3.VECTOR, zzfq.LONG),
    INT32_LIST(22, y3.VECTOR, zzfq.INT),
    FIXED64_LIST(23, y3.VECTOR, zzfq.LONG),
    FIXED32_LIST(24, y3.VECTOR, zzfq.INT),
    BOOL_LIST(25, y3.VECTOR, zzfq.BOOLEAN),
    STRING_LIST(26, y3.VECTOR, zzfq.STRING),
    MESSAGE_LIST(27, y3.VECTOR, zzfq.MESSAGE),
    BYTES_LIST(28, y3.VECTOR, zzfq.BYTE_STRING),
    UINT32_LIST(29, y3.VECTOR, zzfq.INT),
    ENUM_LIST(30, y3.VECTOR, zzfq.ENUM),
    SFIXED32_LIST(31, y3.VECTOR, zzfq.INT),
    SFIXED64_LIST(32, y3.VECTOR, zzfq.LONG),
    SINT32_LIST(33, y3.VECTOR, zzfq.INT),
    SINT64_LIST(34, y3.VECTOR, zzfq.LONG),
    DOUBLE_LIST_PACKED(35, y3.PACKED_VECTOR, zzfq.DOUBLE),
    FLOAT_LIST_PACKED(36, y3.PACKED_VECTOR, zzfq.FLOAT),
    INT64_LIST_PACKED(37, y3.PACKED_VECTOR, zzfq.LONG),
    UINT64_LIST_PACKED(38, y3.PACKED_VECTOR, zzfq.LONG),
    INT32_LIST_PACKED(39, y3.PACKED_VECTOR, zzfq.INT),
    FIXED64_LIST_PACKED(40, y3.PACKED_VECTOR, zzfq.LONG),
    FIXED32_LIST_PACKED(41, y3.PACKED_VECTOR, zzfq.INT),
    BOOL_LIST_PACKED(42, y3.PACKED_VECTOR, zzfq.BOOLEAN),
    UINT32_LIST_PACKED(43, y3.PACKED_VECTOR, zzfq.INT),
    ENUM_LIST_PACKED(44, y3.PACKED_VECTOR, zzfq.ENUM),
    SFIXED32_LIST_PACKED(45, y3.PACKED_VECTOR, zzfq.INT),
    SFIXED64_LIST_PACKED(46, y3.PACKED_VECTOR, zzfq.LONG),
    SINT32_LIST_PACKED(47, y3.PACKED_VECTOR, zzfq.INT),
    SINT64_LIST_PACKED(48, y3.PACKED_VECTOR, zzfq.LONG),
    GROUP_LIST(49, y3.VECTOR, zzfq.MESSAGE),
    MAP(50, y3.MAP, zzfq.VOID);
    
    private static final zzex[] l1;
    private static final Type[] m1 = new Type[0];
    private final zzfq zzaz;
    private final int zzba;
    private final y3 zzbb;
    private final Class<?> zzbc;
    private final boolean zzbd;

    static {
        zzex[] values = values();
        l1 = new zzex[values.length];
        for (zzex zzexVar : values) {
            l1[zzexVar.zzba] = zzexVar;
        }
    }

    zzex(int i, y3 y3Var, zzfq zzfqVar) {
        int i2;
        this.zzba = i;
        this.zzbb = y3Var;
        this.zzaz = zzfqVar;
        int i3 = a4.f6168a[y3Var.ordinal()];
        if (i3 == 1) {
            this.zzbc = zzfqVar.zza();
        } else if (i3 != 2) {
            this.zzbc = null;
        } else {
            this.zzbc = zzfqVar.zza();
        }
        boolean z = false;
        if (!(y3Var != y3.SCALAR || (i2 = a4.f6169b[zzfqVar.ordinal()]) == 1 || i2 == 2 || i2 == 3)) {
            z = true;
        }
        this.zzbd = z;
    }

    public final int zza() {
        return this.zzba;
    }
}
