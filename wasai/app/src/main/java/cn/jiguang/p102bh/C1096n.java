package cn.jiguang.p102bh;

/* renamed from: cn.jiguang.bh.n */
/* loaded from: classes.dex */
public final class C1096n {

    /* renamed from: a */
    private static C1087f f5800a = new C1087f("Message Section", 3);

    /* renamed from: b */
    private static String[] f5801b = new String[4];

    /* renamed from: c */
    private static String[] f5802c = new String[4];

    static {
        f5800a.m20087a(3);
        f5800a.m20084a(true);
        f5800a.m20086a(0, "qd");
        f5800a.m20086a(1, "an");
        f5800a.m20086a(2, "au");
        f5800a.m20086a(3, "ad");
        String[] strArr = f5801b;
        strArr[0] = "QUESTIONS";
        strArr[1] = "ANSWERS";
        strArr[2] = "AUTHORITY RECORDS";
        strArr[3] = "ADDITIONAL RECORDS";
        String[] strArr2 = f5802c;
        strArr2[0] = "ZONE";
        strArr2[1] = "PREREQUISITES";
        strArr2[2] = "UPDATE RECORDS";
        strArr2[3] = "ADDITIONAL RECORDS";
    }

    /* renamed from: a */
    public static String m20005a(int i) {
        return f5800a.m20081d(i);
    }
}
