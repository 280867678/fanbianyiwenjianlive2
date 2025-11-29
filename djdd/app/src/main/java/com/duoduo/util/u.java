package com.duoduo.util;

import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: KwDebug.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4994a = "KwDebug";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwDebug.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        /* renamed from: ًٍٍََُُُِّّّٜٕٟٖٜٕٕٜٜٕٜٚٔٚٚٚٞٞٗٛٙٝٞٔٝٙٓٙ  reason: not valid java name and contains not printable characters */
        private static int m4097(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 690870390;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍََََُُِِّٟٕٜٕٕٟٕٜٜٓٛٞٔٝٝٙٓٔٞٞٞ٘ٗٚ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m4098(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60076));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35455));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33606));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: KwDebug.java */
    /* loaded from: classes.dex */
    public static final class b extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private static final long f4995a = 1;

        private b() {
        }

        /* renamed from: ًًٌٌٌٍٍٍٍََََُُّّّّْٖٖٜٜٕٟٕٟٜٜٖٟٛٗٞٓٞٓٓٚ  reason: not valid java name and contains not printable characters */
        private static int m4099(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 748986857;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍُُِِِّْْْْٖٖٜٖٖٕٟٕٟٗٙٓٓٚٞٔٞٛٓٛٛٛٝٞٙٗٞ  reason: not valid java name and contains not printable characters */
        private static String m4100(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54913));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43306));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1247));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private u() {
    }

    public static void a(boolean z) {
        a(z, (String) null);
    }

    public static void b() {
        if (Thread.currentThread().getId() != App.g()) {
            a(false, m4095("鸽\ufbc7烝뇄뽇ᦷ様珼듐").intern());
        }
    }

    public static void c() {
        if (Thread.currentThread().getId() == App.g()) {
            a(false, m4095("롹\u08de烝뇄뽇ᦷ様珼듐").intern());
        }
    }

    /* renamed from: ٌٍٍٍَِِِّّْٖٕٕٜٖٜٜٕٜٜٖٞٛٓٝٙٝٞٞٗٞٓٔٛٗٓٝٗٙ  reason: not valid java name and contains not printable characters */
    private static String m4095(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49656));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25532));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10229));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍٍََُُِِّٖٟٖٟٚٗٞٚٚٞٙٞٗٝ٘ٚٔٞٔٔٔٗٗٓٚٝ٘  reason: not valid java name and contains not printable characters */
    private static int m4096(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2122620341);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(boolean z, String str) {
        if (!z) {
            if (str != null) {
                com.duoduo.util.v0.a.b(m4095("솳揋➱ﾚ솚揉➒").intern(), str);
                v.a(str);
            }
            if (com.duoduo.util.b.IS_DEBUG) {
                PrintStream printStream = System.out;
                printStream.print(String.valueOf(new byte[536870912]) + (1 / 0));
            } else if (!com.duoduo.util.b.IS_FORMAL) {
                v.a(a(), null);
                v.b(true);
            }
        }
    }

    public static void a(boolean z, Throwable th) {
        a(z, a(th));
    }

    public static void a(Object obj) {
        a(obj != null);
    }

    public static void a(Class<?> cls, Object obj) {
        if (!cls.isInstance(obj)) {
            a(false, obj.toString() + m4095("鸽\ufbc7䇚").intern() + cls.toString() + m4095("라㣬宎").intern());
        }
    }

    public static String a(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Throwable unused) {
            return m4095("솶揓⟕ﾲ솝揑➚ﾍ솁掐⟕ﾋ손揎➚ﾈ솙揞➙ﾚ쇊揯➁ﾍ솑插➒\uffdf솞揝➜ﾓ솝揘").intern();
        }
    }

    public static String a() {
        try {
            throw new b(null);
        } catch (Exception e2) {
            return a((Throwable) e2);
        }
    }
}
