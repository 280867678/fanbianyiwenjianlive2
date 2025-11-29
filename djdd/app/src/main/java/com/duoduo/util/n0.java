package com.duoduo.util;

import android.content.Context;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;

/* compiled from: ToastUtil.java */
/* loaded from: classes.dex */
public class n0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f4873a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4874b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f4875c;

        a(e eVar, String str, int i2) {
            this.f4873a = eVar;
            this.f4874b = str;
            this.f4875c = i2;
        }

        /* renamed from: ًًًٌٌٍٍٍٍََُِِِِِّْْٕٖٜٖٟٕٖٖٛٙٙٙٙٞٞٝٓٚٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3975(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 701554202;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍََُُُِِّّّْْْٕٖٜٟٖٕٖٖٕٞٙٛٞٝٙٞٙٗٚٓٔٗ  reason: not valid java name and contains not printable characters */
        private static String m3976(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13106));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13757));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 895));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            n0.b(this.f4873a, this.f4874b, this.f4875c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    public static class b extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ e f4876e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f4877f;

        b(e eVar, String str) {
            this.f4876e = eVar;
            this.f4877f = str;
        }

        /* renamed from: ٌٌٌٍٍٍََُُِِِِِّٜٟٕٕٟٕٟٖٚٗٝٔٓٚٗٚٞٛٓٗٓٙٛٝ  reason: not valid java name and contains not printable characters */
        private static int m3977(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1894153318;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍٍََُُِِّْٜٕٟٜٖٟٝٝٓ٘ٛٗٔٗٞٙٗٗٔٗٚٙٝٞٞٛ  reason: not valid java name and contains not printable characters */
        private static String m3978(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25101));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 239));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6828));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            n0.c(this.f4876e, this.f4877f, 1);
        }
    }

    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    static class c extends c.d {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ e f4878e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f4879f;

        c(e eVar, String str) {
            this.f4878e = eVar;
            this.f4879f = str;
        }

        /* renamed from: ٌٌََََّٖٕٕٕٟٟٜٜٜٖٜٖٗٙٓٙٛٚٚٞ٘ٓٗٔٔٙٔٚٝٓٚ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m3979(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1610));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59593));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36267));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍَُِِّْْٖٕٖٖٜٕٜٖٟٟٙٓٓٓٔ٘ٛ٘ٗٝٗٝٙٙٞ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m3980(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1655103764);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            n0.c(this.f4878e, this.f4879f, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4880a = new int[e.values().length];

        static {
            try {
                f4880a[e.Success.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4880a[e.Info.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4880a[e.Warning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4880a[e.Error.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4880a[e.Normal.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }

        /* renamed from: ًًًٌٌٌٌٍٍَِِِِّّّّّٖٟٟٖٕٕٟٙ٘ٓٝ٘ٓٗٚٗ٘ٛٙٝ٘  reason: not valid java name and contains not printable characters */
        private static String m3981(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52324));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26210));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61498));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍَُُُُِْْْْٕٜٜٜٖٟٜ٘ٚ٘ٗ٘٘ٞٗٛٔٞ٘ٙٗٙ  reason: not valid java name and contains not printable characters */
        private static int m3982(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 895458502;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: ToastUtil.java */
    /* loaded from: classes.dex */
    public enum e {
        Success,
        Info,
        Warning,
        Error,
        Normal;

        /* renamed from: ًٍََُُّّّْْٖٕٟٕٛٛٙٚٙٓٝٚٓٛٞٚ٘ٙٙٙٛٗٓٞٙٓ٘ٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3983(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1480563165);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍٍِِْْٕٕٖٜٕٖٕٕٕٛٙٗٝٛٚٚٔٔٞٓٙٞ٘ٚٝٚ٘٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m3984(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4088));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23265));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33223));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private n0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.content.Context, com.duoduo.dj.App] */
    public static void b(e eVar, String str, int i2) {
        int i3 = d.f4880a[eVar.ordinal()];
        if (i3 == 1) {
            com.duoduo.util.x0.a.d(App.d(), str, i2).show();
        } else if (i3 == 2) {
            com.duoduo.util.x0.a.b(App.d(), str, i2).show();
        } else if (i3 == 3) {
            com.duoduo.util.x0.a.e(App.d(), str, i2).show();
        } else if (i3 != 4) {
            com.duoduo.util.x0.a.c(App.d(), str, i2).show();
        } else {
            com.duoduo.util.x0.a.a((Context) App.d(), str, i2).show();
        }
    }

    public static void c(e eVar, String str, int i2) {
        try {
            if (m3973("솶持\u2438ﾑ").intern().equals(Thread.currentThread().getName())) {
                b(eVar, str, i2);
            } else {
                App.f().post(new a(eVar, str, i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void d(String str) {
        c(e.Normal, str, 0);
    }

    /* renamed from: ٌٌٍََُُِِّّّْٟٕٕٟٜٖٜٖ٘ٚٝٓٚٙٚٙٝٗٞٛٓٙٛٗٞٔ٘  reason: not valid java name and contains not printable characters */
    private static String m3973(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49627));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25440));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9297));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََُُُُُِِِِّّْْٜٕٟٕٟٚٛٓٗٓٚٛٝ٘ٙٗٛٚٓ٘  reason: not valid java name and contains not printable characters */
    private static int m3974(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-977368750);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(String str, int i2) {
        c(e.Normal, str, i2);
    }

    public static void a(e eVar, String str) {
        d.e.a.a.c.b().b(new c(eVar, str));
    }

    public static void a(String str) {
        d(str);
    }

    public static void c(String str) {
        b(e.Normal, str);
    }

    public static void b(e eVar, String str) {
        d.e.a.a.c.b().b(new b(eVar, str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str) {
        a(str);
    }
}
