package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public enum zzgkd {
    DOUBLE(0, 1, zzgkz.DOUBLE),
    FLOAT(1, 1, zzgkz.FLOAT),
    INT64(2, 1, zzgkz.LONG),
    UINT64(3, 1, zzgkz.LONG),
    INT32(4, 1, zzgkz.INT),
    FIXED64(5, 1, zzgkz.LONG),
    FIXED32(6, 1, zzgkz.INT),
    BOOL(7, 1, zzgkz.BOOLEAN),
    STRING(8, 1, zzgkz.STRING),
    MESSAGE(9, 1, zzgkz.MESSAGE),
    BYTES(10, 1, zzgkz.BYTE_STRING),
    UINT32(11, 1, zzgkz.INT),
    ENUM(12, 1, zzgkz.ENUM),
    SFIXED32(13, 1, zzgkz.INT),
    SFIXED64(14, 1, zzgkz.LONG),
    SINT32(15, 1, zzgkz.INT),
    SINT64(16, 1, zzgkz.LONG),
    GROUP(17, 1, zzgkz.MESSAGE),
    DOUBLE_LIST(18, 2, zzgkz.DOUBLE),
    FLOAT_LIST(19, 2, zzgkz.FLOAT),
    INT64_LIST(20, 2, zzgkz.LONG),
    UINT64_LIST(21, 2, zzgkz.LONG),
    INT32_LIST(22, 2, zzgkz.INT),
    FIXED64_LIST(23, 2, zzgkz.LONG),
    FIXED32_LIST(24, 2, zzgkz.INT),
    BOOL_LIST(25, 2, zzgkz.BOOLEAN),
    STRING_LIST(26, 2, zzgkz.STRING),
    MESSAGE_LIST(27, 2, zzgkz.MESSAGE),
    BYTES_LIST(28, 2, zzgkz.BYTE_STRING),
    UINT32_LIST(29, 2, zzgkz.INT),
    ENUM_LIST(30, 2, zzgkz.ENUM),
    SFIXED32_LIST(31, 2, zzgkz.INT),
    SFIXED64_LIST(32, 2, zzgkz.LONG),
    SINT32_LIST(33, 2, zzgkz.INT),
    SINT64_LIST(34, 2, zzgkz.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzgkz.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzgkz.FLOAT),
    INT64_LIST_PACKED(37, 3, zzgkz.LONG),
    UINT64_LIST_PACKED(38, 3, zzgkz.LONG),
    INT32_LIST_PACKED(39, 3, zzgkz.INT),
    FIXED64_LIST_PACKED(40, 3, zzgkz.LONG),
    FIXED32_LIST_PACKED(41, 3, zzgkz.INT),
    BOOL_LIST_PACKED(42, 3, zzgkz.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzgkz.INT),
    ENUM_LIST_PACKED(44, 3, zzgkz.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzgkz.INT),
    SFIXED64_LIST_PACKED(46, 3, zzgkz.LONG),
    SINT32_LIST_PACKED(47, 3, zzgkz.INT),
    SINT64_LIST_PACKED(48, 3, zzgkz.LONG),
    GROUP_LIST(49, 2, zzgkz.MESSAGE),
    MAP(50, 4, zzgkz.VOID);
    
    public static final zzgkd[] zzZ;
    public final zzgkz zzab;
    public final int zzac;
    public final Class<?> zzad;

    static {
        zzgkd[] values = values();
        zzZ = new zzgkd[values.length];
        for (zzgkd zzgkdVar : values) {
            zzZ[zzgkdVar.zzac] = zzgkdVar;
        }
    }

    zzgkd(int i, int i2, zzgkz zzgkzVar) {
        this.zzac = i;
        this.zzab = zzgkzVar;
        zzgkz zzgkzVar2 = zzgkz.VOID;
        int i3 = i2 - 1;
        if (i3 == 1) {
            this.zzad = zzgkzVar.zza();
        } else if (i3 != 3) {
            this.zzad = null;
        } else {
            this.zzad = zzgkzVar.zza();
        }
        if (i2 == 1) {
            zzgkzVar.ordinal();
        }
    }

    public final int zza() {
        return this.zzac;
    }
}
