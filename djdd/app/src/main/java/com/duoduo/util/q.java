package com.duoduo.util;

import com.duoduo.util.w0.i;
import com.duoduo.util.w0.o;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;
import g.e0;
import g.f;
import g.f0;
import g.s;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HttpUtility.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4934a = "HttpUtility";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4935b = "HTTP_BANG";

    /* renamed from: c  reason: collision with root package name */
    private static HashSet<String> f4936c = new HashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUtility.java */
    /* loaded from: classes.dex */
    public static class c implements i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.c f4949a;

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ long f4950e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ long f4951f;

            a(long j2, long j3) {
                this.f4950e = j2;
                this.f4951f = j3;
            }

            /* renamed from: ًًًًًٌٌََُِِّّّْْٜٕٜٕٕٖٞٗٙٚٓ٘ٞٔٛٙٗٞٛٞٚٚٙ  reason: not valid java name and contains not printable characters */
            private static int m4047(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1103251942);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌَُُُّّّْْْٖٟٖٟٜٟٕٖٝٚٓٛٗٞ٘ٛ٘ٙٞٔٛٞٛٚٙٝٙ٘ٔ  reason: not valid java name and contains not printable characters */
            private static String m4048(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 8643));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37175));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 60318));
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
                c.this.f4949a.a((int) this.f4950e, (int) this.f4951f);
            }
        }

        c(com.duoduo.util.w0.c cVar) {
            this.f4949a = cVar;
        }

        /* renamed from: ٌٌٍٍََََُُِّْْْٕٟٕٕٕٕٖٜٜٓ٘ٝ٘ٞٚ٘ٔٞٗٛٛٔٞٝٝ  reason: not valid java name and contains not printable characters */
        private static int m4045(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1238418882);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍٍٍٍََُُِِْٟٖٕٖٟٜٜٛٛٚٔٔٓٝٓٝٔٙٝٞٝ٘ٝٞٔٝ  reason: not valid java name and contains not printable characters */
        private static String m4046(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41384));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56124));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51548));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.w0.i
        public void a(long j2, long j3, boolean z) {
            if (this.f4949a != null) {
                d.e.a.a.c.b().a(new a(j2, j3));
            }
        }
    }

    public static void a(String str, o oVar) {
        com.duoduo.util.r0.b c2 = com.duoduo.util.r0.b.c();
        String num = Integer.toString(str.hashCode());
        String intern = m4032("؇䠘丄ﾯؐ䠎丑ﾱ؈").intern();
        String f2 = !c2.e(intern, num) ? com.duoduo.util.r0.b.c().f(intern, Integer.toString(str.hashCode())) : null;
        if (k0.e(f2)) {
            b(str, oVar);
        } else if (oVar != null) {
            oVar.a(230, f2);
        }
    }

    private static void b(String str, o oVar) {
        com.duoduo.util.w0.a.a().a(str, new a(oVar));
    }

    public static void c(String str, Map<String, String> map, Map<String, File> map2, com.duoduo.util.w0.c cVar) {
        map.put(m4032("ت䠴两ﾍخ").intern(), d.e.b.c.L());
        b(str, map, map2, cVar);
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍَََُُُُِِٜٟٖٟٜٜٚ٘ٝ٘ٔٔٗٞٚ٘ٞٞٚ٘ٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4031(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2074024958;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَََُُِّْْْْٟٖٜٟٜٟٖٖٕٟٕٗٚٚٞٗٛٙٓٗٛٙٛ  reason: not valid java name and contains not printable characters */
    private static String m4032(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1615));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18508));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20048));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUtility.java */
    /* loaded from: classes.dex */
    public static class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f4937a;

        /* compiled from: HttpUtility.java */
        /* renamed from: com.duoduo.util.q$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0111a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ IOException f4938e;

            C0111a(IOException iOException) {
                this.f4938e = iOException;
            }

            /* renamed from: ًٌٌٍُُِِّّْْْٟٕٟٜٜٟٟٕٟٔٛٗٔٛٞٛ٘ٗٝٗٛٝٚ٘ٓٚٛ  reason: not valid java name and contains not printable characters */
            private static String m4035(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 52350));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37640));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 18786));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍَُُُّٟٜٟٜٖٟٖٜٝ٘ٓ٘ٝٞٙٙٔٓٙٓٛٚٚٛٙٓٗٞٗ  reason: not valid java name and contains not printable characters */
            private static int m4036(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1919092182);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                a.this.f4937a.a(this.f4938e);
            }
        }

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class b extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ e0 f4940e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ String f4941f;

            b(e0 e0Var, String str) {
                this.f4940e = e0Var;
                this.f4941f = str;
            }

            /* renamed from: ًًًٌٌٍََُُُِّّّْْْٖٖٕٜٖٟٕٝٗٝٓٝٚٓٛ٘٘ٙ٘ٓ٘ٗ  reason: not valid java name and contains not printable characters */
            private static int m4037(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 77936863;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍَََُِِِِِّّّٖٖٖٟٟٕٜٕٝٙٓٞٗٗٚٞٝ٘٘ٚٓٗٛ  reason: not valid java name and contains not printable characters */
            private static String m4038(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14038));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 42682));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49103));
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
                a.this.f4937a.a(this.f4940e.D(), this.f4941f);
            }
        }

        a(o oVar) {
            this.f4937a = oVar;
        }

        /* renamed from: ٌٌٍََُُُِِْٖٟٜٜٖٟٜٖٟٖٜٕٙٚٔٝٗٚٝٙٙٙٔٓٔٗٗٞٛ  reason: not valid java name and contains not printable characters */
        private static String m4033(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20008));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60514));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 185));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٌٌٌُِّْٜٜٖٟٟٟٖٜٖٕٕٞٛٗٞٝ٘ٓ٘ٛ٘ٙٓٞٞٝ  reason: not valid java name and contains not printable characters */
        private static int m4034(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1662561139);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            if (this.f4937a != null) {
                d.e.a.a.c.b().a(new C0111a(iOException));
            }
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) throws IOException {
            if (this.f4937a != null) {
                String str = null;
                f0 z = e0Var.z();
                if (z != null) {
                    str = z.F();
                }
                d.e.a.a.c.b().a(new b(e0Var, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUtility.java */
    /* loaded from: classes.dex */
    public static class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f4943a;

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ IOException f4944e;

            a(IOException iOException) {
                this.f4944e = iOException;
            }

            /* renamed from: ًًًٌٌٌٌٍََُُِِِِِّّٕٕٜٕٕٟٛٓٝٛٗٚٗٞٛٛٛٛٛٙٓ  reason: not valid java name and contains not printable characters */
            private static String m4041(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 8471));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 65135));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32546));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍَُُُِِِِّّّْٟٜٟ٘ٗٚٗٝ٘ٞ٘ٚٚٗٓٚٓٔٞٝ٘ٓٙٝ  reason: not valid java name and contains not printable characters */
            private static int m4042(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-720490459);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                b.this.f4943a.a(this.f4944e);
            }
        }

        /* compiled from: HttpUtility.java */
        /* renamed from: com.duoduo.util.q$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0112b extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ e0 f4946e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ String f4947f;

            C0112b(e0 e0Var, String str) {
                this.f4946e = e0Var;
                this.f4947f = str;
            }

            /* renamed from: ًٌٌٍٍٍٍَِِِّْْْٖٟٜٜٗٚٚٗ٘ٝ٘ٔٚ٘ٗٔ٘ٛٛٞٙٛٝ٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m4043(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 40365));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5993));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 16073));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٍٍٍٍََُُِّّٖٖٖٕٕٖٖٓٞ٘ٞٗٚٓٙٙٞٔٗٓٔٗٙٚ  reason: not valid java name and contains not printable characters */
            private static int m4044(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1919122970);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                b.this.f4943a.a(this.f4946e.D(), this.f4947f);
            }
        }

        b(o oVar) {
            this.f4943a = oVar;
        }

        /* renamed from: ًٌٌٌٍٍََُُُِِِّّْٖٟٟٕٕٖٖٟٚٚٝٚٞٗٔٔٞٞٙٚٔٞ٘  reason: not valid java name and contains not printable characters */
        private static String m4039(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22824));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62285));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21378));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍٍَِِّّّّْٖٕٕٕٜٜٕٟٙٛٓٔٗٙٓ٘ٛ٘ٙٔٚٞٔ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static int m4040(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1244767397);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            if (this.f4943a != null) {
                d.e.a.a.c.b().a(new a(iOException));
            }
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) throws IOException {
            if (this.f4943a != null) {
                String str = null;
                f0 z = e0Var.z();
                if (z != null) {
                    str = z.F();
                }
                d.e.a.a.c.b().a(new C0112b(e0Var, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUtility.java */
    /* loaded from: classes.dex */
    public static class d implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.c f4953a;

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ IOException f4954e;

            a(IOException iOException) {
                this.f4954e = iOException;
            }

            /* renamed from: ًًٌٍٍٍٍََََُُُِِْْْٕٕٟٜٕٕٓٝٞٛٚٓٙ٘٘ٚٓٞٗٓٗ  reason: not valid java name and contains not printable characters */
            private static String m4051(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42461));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 996));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 57476));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٍَََََُِِّّّْْٖٟٟٖٟٕٟٖٕٝٛٗٔٗٞٛٓٓ٘ٓٔٓٚٔ  reason: not valid java name and contains not printable characters */
            private static int m4052(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1576631004);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                d.this.f4953a.a(this.f4954e);
            }
        }

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class b extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ e0 f4956e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ String f4957f;

            b(e0 e0Var, String str) {
                this.f4956e = e0Var;
                this.f4957f = str;
            }

            /* renamed from: ًًٌٍٍٍَُُّّّْْٟٟٕٖٖٜٖٙٚٔ٘ٝٛٚٝٓ٘ٔٙٓٓ٘ٔٗٝٚ  reason: not valid java name and contains not printable characters */
            private static String m4053(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1669));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59778));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 38153));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٍَََُُُُِِّّّْْٟٕٜٟٜٕٖٟٕٟٖٚٗٝٗٛ٘ٝٙ٘ٛٛٛ  reason: not valid java name and contains not printable characters */
            private static int m4054(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 167809734;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                d.this.f4953a.a(this.f4956e.D(), this.f4957f);
            }
        }

        d(com.duoduo.util.w0.c cVar) {
            this.f4953a = cVar;
        }

        /* renamed from: ًٍََِِِّْٟٕٕٜٕٜٟٜٕٜٟٓٔٚٞ٘ٝٝٝٛٗٛٙ٘ٙ٘ٗٝ٘ٙٞ  reason: not valid java name and contains not printable characters */
        private static int m4049(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1339034775;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍٍَِّْْْٜٟٜٜٜٖٕٚٛٙٚٞٙٚٓٗٞٓٙٙٔٓٓٝٝٚٚٔ  reason: not valid java name and contains not printable characters */
        private static String m4050(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3209));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8704));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30134));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            if (this.f4953a != null) {
                d.e.a.a.c.b().a(new a(iOException));
            }
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) throws IOException {
            if (this.f4953a != null) {
                String str = null;
                f0 z = e0Var.z();
                if (z != null) {
                    str = z.F();
                }
                d.e.a.a.c.b().a(new b(e0Var, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUtility.java */
    /* loaded from: classes.dex */
    public static class e implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.b f4959a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4960b;

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ IOException f4961e;

            a(IOException iOException) {
                this.f4961e = iOException;
            }

            /* renamed from: ًٌٌٌٍٍٍَََُِّّّّّْْٜٕٖٟٙٙٛٗٚٝٓٓٗٝٛٙٙٔٔٔٗ  reason: not valid java name and contains not printable characters */
            private static int m4057(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 818566208;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍٍٍََََّّْْْٜٖٕٟٕٖٖٕٖٙٞ٘ٝٓٓٗٝ٘ٔٛٔٚٛٔ  reason: not valid java name and contains not printable characters */
            private static String m4058(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 65048));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 23498));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49241));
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
                e.this.f4959a.a(this.f4961e);
            }
        }

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class b extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ File f4963e;

            b(File file) {
                this.f4963e = file;
            }

            /* renamed from: ًٍََُُُُّٟٕٖٟٜٟٖٖٟٜٕٕٔٚٔ٘ٔ٘ٗٞٙٚٞٛ٘ٓٓٙٗٞٓ  reason: not valid java name and contains not printable characters */
            private static int m4059(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 826185995;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌََََُِِِِّٟٟٕٖٖٜٟٟٟٜٛٚٞٗ٘ٔٝٔٓ٘٘ٙٙٔ٘ٙٚٛ  reason: not valid java name and contains not printable characters */
            private static String m4060(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 47352));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 8418));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 11545));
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
                e.this.f4959a.a(this.f4963e);
            }
        }

        /* compiled from: HttpUtility.java */
        /* loaded from: classes.dex */
        class c extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ IOException f4965e;

            c(IOException iOException) {
                this.f4965e = iOException;
            }

            /* renamed from: ًًًٌٍَُُّّّٖٖٜٜٕٕٟٗٗٓٓٓٛٗ٘ٚٞ٘ٚٛٛٓٞٓٓ٘ٓٝ٘  reason: not valid java name and contains not printable characters */
            private static String m4061(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22408));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19773));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 33574));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٍٍٍَََِّّْْْْٕٜٖٖٕٟٜٟٚٝٛ٘ٓ٘٘٘ٞٔٞٓٚٓٝٙٔٓ  reason: not valid java name and contains not printable characters */
            private static int m4062(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1754275733);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                e.this.f4959a.a(this.f4965e);
            }
        }

        e(com.duoduo.util.w0.b bVar, String str) {
            this.f4959a = bVar;
            this.f4960b = str;
        }

        /* renamed from: ٌٍَََََُِِِِّّْْْٜٕٜٟٜٟٖٖٛٞٞٝٗٗٚٔٗٛٔٛٙٚٙ  reason: not valid java name and contains not printable characters */
        private static int m4055(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2045343856);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍٍَََُُُِِِّْْٕٜٜٟٕٝٛٚٔٙٝٛٔٓٞٝٝٞٙٚٔ  reason: not valid java name and contains not printable characters */
        private static String m4056(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30049));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1120));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2338));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            if (this.f4959a != null) {
                d.e.a.a.c.b().a(new a(iOException));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
        @Override // g.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(g.e r5, g.e0 r6) throws java.io.IOException {
            /*
                r4 = this;
                g.f0 r5 = r6.z()
                if (r5 != 0) goto L_0x0007
                return
            L_0x0007:
                r6 = 2048(0x800, float:2.87E-42)
                byte[] r6 = new byte[r6]
                r0 = 0
                java.io.InputStream r5 = r5.z()     // Catch: all -> 0x004c, IOException -> 0x0050
                java.io.File r1 = new java.io.File     // Catch: all -> 0x0045, IOException -> 0x0048
                java.lang.String r2 = r4.f4960b     // Catch: all -> 0x0045, IOException -> 0x0048
                r1.<init>(r2)     // Catch: all -> 0x0045, IOException -> 0x0048
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: all -> 0x0045, IOException -> 0x0048
                r2.<init>(r1)     // Catch: all -> 0x0045, IOException -> 0x0048
            L_0x001c:
                int r0 = r5.read(r6)     // Catch: all -> 0x0041, IOException -> 0x0043
                r3 = -1
                if (r0 == r3) goto L_0x0028
                r3 = 0
                r2.write(r6, r3, r0)     // Catch: all -> 0x0041, IOException -> 0x0043
                goto L_0x001c
            L_0x0028:
                r2.flush()     // Catch: all -> 0x0041, IOException -> 0x0043
                com.duoduo.util.w0.b r6 = r4.f4959a     // Catch: all -> 0x0041, IOException -> 0x0043
                if (r6 == 0) goto L_0x003b
                d.e.a.a.c r6 = d.e.a.a.c.b()     // Catch: all -> 0x0041, IOException -> 0x0043
                com.duoduo.util.q$e$b r0 = new com.duoduo.util.q$e$b     // Catch: all -> 0x0041, IOException -> 0x0043
                r0.<init>(r1)     // Catch: all -> 0x0041, IOException -> 0x0043
                r6.a(r0)     // Catch: all -> 0x0041, IOException -> 0x0043
            L_0x003b:
                if (r5 == 0) goto L_0x006c
                r5.close()
                goto L_0x006c
            L_0x0041:
                r6 = move-exception
                goto L_0x0072
            L_0x0043:
                r6 = move-exception
                goto L_0x004a
            L_0x0045:
                r6 = move-exception
                r2 = r0
                goto L_0x0072
            L_0x0048:
                r6 = move-exception
                r2 = r0
            L_0x004a:
                r0 = r5
                goto L_0x0052
            L_0x004c:
                r6 = move-exception
                r5 = r0
                r2 = r5
                goto L_0x0072
            L_0x0050:
                r6 = move-exception
                r2 = r0
            L_0x0052:
                r6.printStackTrace()     // Catch: all -> 0x0070
                com.duoduo.util.w0.b r5 = r4.f4959a     // Catch: all -> 0x0070
                if (r5 == 0) goto L_0x0065
                d.e.a.a.c r5 = d.e.a.a.c.b()     // Catch: all -> 0x0070
                com.duoduo.util.q$e$c r1 = new com.duoduo.util.q$e$c     // Catch: all -> 0x0070
                r1.<init>(r6)     // Catch: all -> 0x0070
                r5.a(r1)     // Catch: all -> 0x0070
            L_0x0065:
                if (r0 == 0) goto L_0x006a
                r0.close()
            L_0x006a:
                if (r2 == 0) goto L_0x006f
            L_0x006c:
                r2.close()
            L_0x006f:
                return
            L_0x0070:
                r6 = move-exception
                r5 = r0
            L_0x0072:
                if (r5 == 0) goto L_0x0077
                r5.close()
            L_0x0077:
                if (r2 == 0) goto L_0x007c
                r2.close()
            L_0x007c:
                goto L_0x007e
            L_0x007d:
                throw r6
            L_0x007e:
                goto L_0x007d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.q.e.a(g.e, g.e0):void");
        }
    }

    private static void b(String str, Map<String, String> map, Map<String, File> map2, com.duoduo.util.w0.c cVar) {
        com.duoduo.util.w0.a.a().a(str, map, map2, new d(cVar), new c(cVar));
    }

    public static void a(com.duoduo.util.w0.f fVar, o oVar) {
        String b2 = fVar.b();
        try {
            JSONObject jSONObject = new JSONObject(fVar.b());
            b2 = fVar.g() + m4032("٩䠨丱ﾋخ䡱").intern() + d.e.b.c.a(jSONObject) + m4032("٩䠩丨ﾋؽ䠭乭").intern() + fVar.e();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String str = null;
        com.duoduo.util.r0.b c2 = com.duoduo.util.r0.b.c();
        String num = Integer.toString(b2.hashCode());
        String intern = m4032("؇䠘丄ﾯؐ䠎丑ﾱ؈").intern();
        if (!c2.e(intern, num)) {
            str = com.duoduo.util.r0.b.c().f(intern, Integer.toString(b2.hashCode()));
        }
        if (k0.e(str)) {
            b(b2, oVar);
        } else if (oVar != null) {
            oVar.a(230, str);
        }
    }

    public static void a(String str, s.a aVar) {
        a(str, aVar, (o) null);
    }

    public static void a(String str, s.a aVar, o oVar) {
        aVar.a(m4032("ت䠴两ﾍخ").intern(), d.e.b.c.L());
        com.duoduo.util.w0.a.a().a(str, aVar, new b(oVar));
    }

    public static void a(String str, Map<String, String> map, Map<String, File> map2, com.duoduo.util.w0.c cVar) {
        map.put(m4032("؋䠩並ﾖج䠩丙ﾛ").intern(), h.DEVICE_ID);
        map.put(m4032("؎䠼丠ﾩت䠾丣ﾖؠ䠢").intern(), "" + com.duoduo.util.b.VERSION_CODE);
        b(str, map, map2, cVar);
    }

    public static void a(String str, String str2, com.duoduo.util.w0.b bVar) {
        if (str != null && !p.p(str2) && !f4936c.contains(str)) {
            f4936c.add(str);
            com.duoduo.util.w0.a.a().b(str, new e(bVar, str2));
        }
    }

    public static void a(String str, int i2) {
        if (k0.e(str)) {
            String b2 = k0.b(i2);
            if (b2.endsWith(m4032("ٵ").intern()) || b2.endsWith(m4032("凌").intern())) {
                b2 = b2.substring(0, b2.length() - 1);
            }
            n0.c(b2);
            return;
        }
        n0.c(str);
    }

    public static void a(String str, String str2) {
        if (k0.e(str)) {
            n0.c(str2);
        } else {
            n0.c(str);
        }
    }
}
