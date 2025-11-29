package com.android.p331dx.rop.code;

import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.code.Exceptions */
/* loaded from: classes.dex */
public final class Exceptions {

    /* renamed from: a */
    public static final Type f10488a = Type.m33727a("Ljava/lang/ArithmeticException;");

    /* renamed from: b */
    public static final Type f10489b = Type.m33727a("Ljava/lang/ArrayIndexOutOfBoundsException;");

    /* renamed from: c */
    public static final Type f10490c = Type.m33727a("Ljava/lang/ArrayStoreException;");

    /* renamed from: d */
    public static final Type f10491d = Type.m33727a("Ljava/lang/ClassCastException;");

    /* renamed from: e */
    public static final Type f10492e = Type.m33727a("Ljava/lang/Error;");

    /* renamed from: f */
    public static final Type f10493f = Type.m33727a("Ljava/lang/IllegalMonitorStateException;");

    /* renamed from: g */
    public static final Type f10494g = Type.m33727a("Ljava/lang/NegativeArraySizeException;");

    /* renamed from: h */
    public static final Type f10495h = Type.m33727a("Ljava/lang/NullPointerException;");

    /* renamed from: i */
    public static final StdTypeList f10496i = StdTypeList.m33735b(f10492e);

    /* renamed from: j */
    public static final StdTypeList f10497j = StdTypeList.m33740a(f10492e, f10488a);

    /* renamed from: k */
    public static final StdTypeList f10498k = StdTypeList.m33740a(f10492e, f10491d);

    /* renamed from: l */
    public static final StdTypeList f10499l = StdTypeList.m33740a(f10492e, f10494g);

    /* renamed from: m */
    public static final StdTypeList f10500m = StdTypeList.m33740a(f10492e, f10495h);

    /* renamed from: n */
    public static final StdTypeList f10501n = StdTypeList.m33739a(f10492e, f10495h, f10489b);

    /* renamed from: o */
    public static final StdTypeList f10502o = StdTypeList.m33738a(f10492e, f10495h, f10489b, f10490c);

    /* renamed from: p */
    public static final StdTypeList f10503p = StdTypeList.m33739a(f10492e, f10495h, f10493f);
}
