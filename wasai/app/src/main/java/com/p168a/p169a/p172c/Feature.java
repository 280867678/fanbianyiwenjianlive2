package com.p168a.p169a.p172c;

/* renamed from: com.a.a.c.b */
/* loaded from: classes.dex */
public enum Feature {
    AutoCloseSource,
    AllowComment,
    AllowUnQuotedFieldNames,
    AllowSingleQuotes,
    InternFieldNames,
    AllowISO8601DateFormat,
    AllowArbitraryCommas,
    UseBigDecimal,
    IgnoreNotMatch,
    SortFeidFastMatch,
    DisableASM,
    DisableCircularReferenceDetect,
    InitStringFieldAsEmpty,
    SupportArrayToBean,
    OrderedField,
    DisableSpecialKeyDetect,
    UseObjectArray,
    SupportNonPublicField,
    IgnoreAutoType,
    DisableFieldSmartMatch;
    

    /* renamed from: u */
    public final int f7555u = 1 << ordinal();

    Feature() {
    }

    /* renamed from: a */
    public final int m17233a() {
        return this.f7555u;
    }

    /* renamed from: a */
    public static int m17232a(Feature[] bVarArr) {
        if (bVarArr == null) {
            return 0;
        }
        int i = 0;
        for (Feature bVar : bVarArr) {
            i |= bVar.f7555u;
        }
        return i;
    }
}
