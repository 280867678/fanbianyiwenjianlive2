package com.p168a.p169a.p174d;

/* renamed from: com.a.a.d.bb */
/* loaded from: classes.dex */
public enum SerializerFeature {
    QuoteFieldNames,
    UseSingleQuotes,
    WriteMapNullValue,
    WriteEnumUsingToString,
    WriteEnumUsingName,
    UseISO8601DateFormat,
    WriteNullListAsEmpty,
    WriteNullStringAsEmpty,
    WriteNullNumberAsZero,
    WriteNullBooleanAsFalse,
    SkipTransientField,
    SortField,
    WriteTabAsSpecial,
    PrettyFormat,
    WriteClassName,
    DisableCircularReferenceDetect,
    WriteSlashAsSpecial,
    BrowserCompatible,
    WriteDateUseDateFormat,
    NotWriteRootClassName,
    DisableCheckSpecialChar,
    BeanToArray,
    WriteNonStringKeyAsString,
    NotWriteDefaultValue,
    BrowserSecure,
    IgnoreNonFieldGetter,
    WriteNonStringValueAsString,
    IgnoreErrorGetter,
    WriteBigDecimalAsPlain,
    MapSortField;
    

    /* renamed from: F */
    public static final SerializerFeature[] f7711F = new SerializerFeature[0];

    /* renamed from: E */
    public final int f7740E = 1 << ordinal();

    /* renamed from: G */
    public static final int f7712G = (((WriteMapNullValue.m16998a() | WriteNullBooleanAsFalse.m16998a()) | WriteNullListAsEmpty.m16998a()) | WriteNullNumberAsZero.m16998a()) | WriteNullStringAsEmpty.m16998a();

    SerializerFeature() {
    }

    /* renamed from: a */
    public final int m16998a() {
        return this.f7740E;
    }

    /* renamed from: a */
    public static int m16997a(SerializerFeature[] bbVarArr) {
        if (bbVarArr == null) {
            return 0;
        }
        int i = 0;
        for (SerializerFeature bbVar : bbVarArr) {
            i |= bbVar.f7740E;
        }
        return i;
    }
}
