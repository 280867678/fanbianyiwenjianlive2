package com.duoduo.util.w0;

import android.os.Handler;
import com.duoduo.dj.App;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.w;
import com.duoduo.util.w0.d;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.a.a.c;
import d.e.b.i.b;
import g.e0;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: KwHttpRequest.java */
/* loaded from: classes.dex */
public class e<T, V extends d.e.b.i.b<T>> {

    /* renamed from: j  reason: collision with root package name */
    private static String f5045j = "KwHttpRequest";

    /* renamed from: a  reason: collision with root package name */
    private com.duoduo.util.w0.f f5046a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5047b;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5049d;

    /* renamed from: e  reason: collision with root package name */
    private d.a<T> f5050e;

    /* renamed from: f  reason: collision with root package name */
    private d.c<T> f5051f;

    /* renamed from: g  reason: collision with root package name */
    private d.b f5052g;

    /* renamed from: h  reason: collision with root package name */
    private d.e.b.i.b<T> f5053h;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5048c = false;

    /* renamed from: i  reason: collision with root package name */
    private Handler f5054i = App.f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* loaded from: classes.dex */
    public class b extends c.d {

        /* compiled from: KwHttpRequest.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            /* renamed from: ًٌٌٍٍَُِِِْٕٟٟٖٕٜٕٖٕٜٜٔٙٙٝٗٗٚٙ٘ٝٛٚ٘ٛ٘ٛٙٝ  reason: not valid java name and contains not printable characters */
            private static int m4157(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 484447896;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍُُِْْْٟٖٖٕٕٕٖٖٜٖٖٖٗٗٞٚٛٚٗٙٚٞٗ٘ٛٔٗٓ  reason: not valid java name and contains not printable characters */
            private static String m4158(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 32294));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 24773));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4198));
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
                e.this.f();
            }
        }

        b() {
        }

        /* renamed from: ًًًٌٍٍََََََُُِّْْٕٟٖٕٟٖٚ٘ٝٙٚٝٓٞٝٓٝٛٝٚٝ٘  reason: not valid java name and contains not printable characters */
        private static String m4155(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60510));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19138));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33501));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌََََُُُِّْٟٜٜٖٖٜٖٟٗٔٗٝٗٔٓٞٙٗٔٗٚٛٚ  reason: not valid java name and contains not printable characters */
        private static int m4156(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-103797535);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            if (!e.this.e()) {
                e.this.c();
                d.e.a.a.c.b().a(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f5060a;

        d(Object obj) {
            this.f5060a = obj;
        }

        /* renamed from: ًًًََََُِِِِْْْْْٜٟٟٜٚٔٛ٘ٗٓٔٝٗٗٝٓٓٝ٘ٓٞٛٔ  reason: not valid java name and contains not printable characters */
        private static int m4161(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1491175621;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍٍٍَََُُّّّْْٕٕٖٖٖٖٟٖٕٜٜ٘ٞٚٞٚٚٓٗٔٝٞٓٗ  reason: not valid java name and contains not printable characters */
        private static String m4162(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61632));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16689));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16224));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            e.this.f5050e.a(this.f5060a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* renamed from: com.duoduo.util.w0.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0116e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f5062a;

        RunnableC0116e(Object obj) {
            this.f5062a = obj;
        }

        /* renamed from: ٌٌَُُُِِِّْٖٜٕٖٕٜٕٕٙٞٝٓ٘ٚٞٙٔٔٓٚٗٚ٘ٔٝٛ٘ٓٗ  reason: not valid java name and contains not printable characters */
        private static String m4163(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42859));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45277));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6148));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍُِّّّّْْْٜٜٖٖٜٗٔٔٓٛٙٛٞٚٞٝٝٔٛٙٗٚٝٙٚ  reason: not valid java name and contains not printable characters */
        private static int m4164(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-322625895);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            e.this.f5051f.a(this.f5062a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        f() {
        }

        /* renamed from: ًًٌٌٍََُُّْٕٖٜٜٟٖٟٜٕٞٓٓٝٓٙ٘ٞٗٞٚٗٗ٘ٛٚٓٔٛٙ  reason: not valid java name and contains not printable characters */
        private static int m4165(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 538845380;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍٍُُِِّّّْْْٕٟٜٟٕٕٖٜٕٗٞٔٓٗ٘ٚٛٚٔٚٔٛٝٗٝ  reason: not valid java name and contains not printable characters */
        private static String m4166(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35745));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25705));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36606));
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
            e.this.f5052g.onError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(V v) {
        this.f5053h = v;
    }

    /* renamed from: ًًًًٌٌٍََُّّّْْْٕٟٟٜٙٗٚٔٚ٘ٔ٘ٙٚٛٙٗٓٝٚٞٔٝٛ  reason: not valid java name and contains not printable characters */
    private static int m4151(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-601816678);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍَِّّْٖٖٕٜٟٕٝٛٙٓٗٗٙٗٚٛٚٔٞٞٗٚٛٓٙٞٝٗ٘ٞٙ  reason: not valid java name and contains not printable characters */
    private static String m4152(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59866));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24662));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63456));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* loaded from: classes.dex */
    public class a implements g.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f5055a;

        a(com.duoduo.util.w0.f fVar) {
            this.f5055a = fVar;
        }

        /* renamed from: ًٌٌٌٌٍٍٍٍَُُُِّْٕٕٖٖٖٟٖٔٗٞٚٙٔٝٙٔٞٓٙٓٚٞٝٙ  reason: not valid java name and contains not printable characters */
        private static String m4153(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59934));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34368));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2909));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍَُُِِّّْْْٜٖٖٟٖٜٜٖٛٗٝٝٔٞٓٓٝٗٔٔٞٓٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4154(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-253231357);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            String str = e.f5045j;
            com.duoduo.util.v0.a.b(str, this.f5055a.g() + m4153("\uea13虊").intern() + iOException.getMessage());
            e.this.d();
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) throws IOException {
            T t;
            String intern = m4153("댯\u0b65\uf447").intern();
            if (e0Var == null || e0Var.z() == null) {
                String str = e.f5045j;
                com.duoduo.util.v0.a.b(str, intern + e.this.f5046a.g());
                e.this.d();
                return;
            }
            d.e.b.i.f<T> b2 = e.this.f5053h.b(e0Var.z().A());
            if (b2 == null || (t = b2.f8095a) == null) {
                String str2 = e.f5045j;
                com.duoduo.util.v0.a.b(str2, intern + e.this.f5046a.g());
                e.this.d();
            } else if (b2.f8097c == 304) {
                e.this.b((e) t);
            } else {
                e.this.b((e) t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.f5052g != null) {
            this.f5054i.post(new f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        T a2;
        if (this.f5049d || this.f5050e == null) {
            return false;
        }
        com.duoduo.util.r0.b c2 = com.duoduo.util.r0.b.c();
        String a3 = this.f5046a.a();
        String intern = m4152("\ue992怂\uf7b4ﾯ\ue985怒\uf7a1ﾻ\ue99b").intern();
        byte[] g2 = c2.g(intern, a3);
        if (g2 == null || (a2 = this.f5053h.a(g2)) == null) {
            return false;
        }
        a((e<T, V>) a2);
        boolean e2 = com.duoduo.util.r0.b.c().e(intern, this.f5046a.a());
        if (!this.f5047b || e2) {
            return false;
        }
        com.duoduo.util.v0.a.b(m4152("\ue99b怒\uf7a6").intern(), m4152("\ue999怗\uf7a3ﾷ\ue99f怉\uf7b2ﾺ\ue98e怃\uf7b2ﾱ").intern());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str = f5045j;
        com.duoduo.util.v0.a.c(str, m4152("\ue9bd怳\uf794\uffdf\ue9e0").intern() + this.f5046a.g());
        com.duoduo.util.w0.a.a().a(this.f5046a.g(), new c());
        String str2 = f5045j;
        com.duoduo.util.v0.a.c(str2, m4152("\ue9a8怳\uf794ﾊ\ue9a8怸\uf7da").intern() + this.f5046a.g());
    }

    public void c(com.duoduo.util.w0.f fVar, d.c<T> cVar, d.b bVar) {
        this.f5046a = fVar;
        this.f5051f = cVar;
        this.f5052g = bVar;
        a(true, fVar);
    }

    public void a() {
        this.f5048c = true;
    }

    public void b(com.duoduo.util.w0.f fVar, d.c<T> cVar, d.b bVar) {
        this.f5046a = fVar;
        this.f5051f = cVar;
        this.f5052g = bVar;
        a(false, fVar);
    }

    public void a(com.duoduo.util.w0.f fVar, d.c<T> cVar, d.b bVar) {
        a(fVar, null, false, cVar, bVar);
    }

    public void a(com.duoduo.util.w0.f fVar, d.a<T> aVar, d.c<T> cVar, d.b bVar) {
        a(fVar, aVar, false, cVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        JSONObject jSONObject;
        if (this.f5046a.h()) {
            String b2 = n.b(this.f5046a.a());
            String str = null;
            boolean e2 = k0.e(b2);
            String intern = m4152("\ue9fc怳\uf798ﾋ\ue9a8怷\uf7dd").intern();
            String intern2 = m4152("\ue9fc怲\uf781ﾋ\ue9bb恫").intern();
            if (!e2) {
                try {
                    new JSONObject(this.f5046a.b()).put(m4152("\ue989怿\uf787ﾑ").intern(), b2);
                    str = this.f5046a.g() + intern2 + d.e.b.c.a(jSONObject) + intern + this.f5046a.e();
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(this.f5046a.b());
                    str = this.f5046a.g() + intern2 + d.e.b.c.a(jSONObject2) + intern + this.f5046a.e();
                } catch (JSONException e4) {
                    e4.printStackTrace();
                }
            }
            this.f5046a.d(str);
            return;
        }
        String g2 = this.f5046a.g();
        String b3 = n.b(this.f5046a.a());
        if (!k0.e(b3)) {
            g2 = g2 + m4152("\ue9fc急\uf789ﾘ\ue9b4恫").intern() + b3;
        }
        this.f5046a.d(g2);
    }

    public void a(com.duoduo.util.w0.f fVar, d.a<T> aVar, boolean z, d.c<T> cVar, d.b bVar) {
        this.f5046a = fVar;
        this.f5050e = aVar;
        this.f5051f = cVar;
        this.f5052g = bVar;
        this.f5047b = z;
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(T t) {
        if (this.f5051f != null) {
            this.f5054i.post(new RunnableC0116e(t));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KwHttpRequest.java */
    /* loaded from: classes.dex */
    public class c implements g.f {
        c() {
        }

        /* renamed from: ًًًٌٌٌٌَُُُُِِْْْٟٟٟٖٓٙٛٞٔٗٔ٘ٝٝٛٝٝٙٗٞٔٝٗ  reason: not valid java name and contains not printable characters */
        private static String m4159(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54256));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46295));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37893));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍََُُِّّّْْْٟٟٖٖٖٙٙٗٗٝٛٞٞٛٙٙٙٞٓ٘ٝٞ  reason: not valid java name and contains not printable characters */
        private static int m4160(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1155789831);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            String str = e.f5045j;
            com.duoduo.util.v0.a.b(str, e.this.f5046a.g() + m4159("폽득").intern() + iOException.getMessage());
            e.this.d();
            String intern = NetworkStateUtil.l() ? m4159("펾뒲鑱ﾰ펛").intern() : m4159("펾뒸鑋ﾚ펄").intern();
            o0.d(m4159("편뒣鑱ﾏ펽뒸鑫ﾖ펄뒸鑷").intern(), m4159("펶뒶鑬ﾓ펕뒳鐨").intern() + intern);
            o0.c(m4159("편뒣鑱ﾏ펷뒲鑱ﾺ펂뒥鑪ﾍ").intern(), m4159("펽뒲鑶ﾌ펑뒰鑠ￂ").intern() + iOException.getMessage() + m4159("폜듷鑐ﾍ펜듪").intern() + e.this.f5046a.g() + m4159("폜듷鑋ﾚ펄뒑鑩ﾞ펗듪").intern() + intern);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m4159("펶뒻鑤ﾘ").intern(), m4159("편뒣鑱ﾏ펷뒲鑱ﾹ펑뒾鑩ﾚ펔").intern());
                jSONObject.put(m4159("펾뒲鑱ﾹ펜뒶鑢").intern(), intern);
                jSONObject.put(m4159("펽뒲鑶ﾌ펑뒰鑠").intern(), iOException.getMessage());
                jSONObject.put(m4159("펥뒥鑩").intern(), e.this.f5046a.g());
                p0.a(m4159("펕뒥鑷ﾐ펂").intern(), jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) throws IOException {
            String str;
            T t;
            String intern = m4159("편뒣鑱ﾏ펷뒲鑱ﾺ펂뒥鑪ﾍ펴뒶鑱ﾞ").intern();
            String intern2 = m4159("편뒣鑱ﾏ펷뒲鑱ﾱ펅뒻鑩ﾻ펑뒣鑤").intern();
            if (!e.this.f5048c) {
                String intern3 = m4159("펕뒥鑷ﾐ펂").intern();
                String intern4 = m4159("펢뒲鑶ﾏ펟뒹鑶ﾚ펲뒸鑡ﾆ").intern();
                String intern5 = m4159("펥뒥鑩").intern();
                String intern6 = m4159("폜듷鑐ﾍ펜듪").intern();
                String intern7 = m4159("펣뒣鑤ﾋ펅뒤鑆ﾐ펔뒲鐸").intern();
                String intern8 = m4159("펶뒻鑤ﾘ").intern();
                String intern9 = m4159("諁㧲欟").intern();
                String intern10 = m4159("편뒣鑱ﾏ펽뒸鑫ﾖ펄뒸鑷").intern();
                if (e0Var == null || e0Var.z() == null) {
                    String str2 = e.f5045j;
                    com.duoduo.util.v0.a.b(str2, intern9 + e.this.f5046a.g());
                    JSONObject jSONObject = new JSONObject();
                    String intern11 = m4159("펞뒢鑩ﾓ").intern();
                    if (e0Var != null) {
                        intern11 = e0Var.I();
                        str = String.valueOf(e0Var.D());
                    } else {
                        str = intern11;
                    }
                    try {
                        jSONObject.put(intern8, intern2);
                        jSONObject.put(intern5, e.this.f5046a.g());
                        jSONObject.put(intern4, intern11);
                        p0.a(intern3, jSONObject);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    o0.c(intern2, intern7 + str + intern6 + e.this.f5046a.g() + m4159("폜듷鑗ﾚ펃뒧鑪ﾑ펃뒲鑇ﾐ펔뒮鐸ﾑ펅뒻鑩").intern());
                    StringBuilder sb = new StringBuilder();
                    sb.append(m4159("펶뒶鑬ﾓ펕뒳鐨ﾱ펅뒻鑩ﾻ펑뒣鑤ￒ").intern());
                    sb.append(str);
                    o0.d(intern10, sb.toString());
                    e.this.d();
                    return;
                }
                byte[] A = e0Var.z().A();
                d.e.b.i.f<T> b2 = e.this.f5053h.b(A);
                if (b2 == null || (t = b2.f8095a) == null) {
                    String str3 = e.f5045j;
                    com.duoduo.util.v0.a.b(str3, intern9 + e.this.f5046a.g());
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(intern8, intern);
                        jSONObject2.put(intern5, e.this.f5046a.g());
                        jSONObject2.put(intern4, new String(A));
                        p0.a(intern3, jSONObject2);
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                    int D = e0Var.D();
                    o0.c(intern, intern7 + D + intern6 + e.this.f5046a.g() + m4159("폜듷鑗ﾚ펃뒧鑪ﾑ펃뒲鑇ﾐ펔뒮鐸").intern() + new String(A));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m4159("펶뒶鑬ﾓ펕뒳鐨ﾺ펂뒥鑁ﾞ펄뒶鐨").intern());
                    sb2.append(D);
                    o0.d(intern10, sb2.toString());
                    e.this.d();
                } else if (b2.f8097c == 304) {
                    o0.d(intern10, m4159("펣뒢鑦ﾜ펕뒤鑶ￒ폃듧鐱").intern());
                    e.this.b((e) b2.f8095a);
                } else {
                    e.this.b((e) t);
                    if (b2.f8097c == 200 && A != null && A.length > 64) {
                        com.duoduo.util.r0.b.c().a(m4159("편뒃鑑ﾯ펯뒓鑄ﾻ펱").intern(), e.this.f5046a.c(), e.this.f5046a.d(), e.this.f5046a.a(), A);
                        if (!k0.e(b2.f8096b)) {
                            n.a(e.this.f5046a.a(), b2.f8096b);
                        }
                    }
                    o0.d(intern10, m4159("펣뒢鑦ﾜ펕뒤鑶").intern());
                }
            }
        }
    }

    public void a(com.duoduo.util.w0.f fVar, d.a<T> aVar, boolean z, boolean z2, d.c<T> cVar, d.b bVar) {
        this.f5046a = fVar;
        this.f5050e = aVar;
        this.f5051f = cVar;
        this.f5052g = bVar;
        this.f5047b = z;
        a(z2);
    }

    public void a(com.duoduo.util.w0.f fVar, d.a<T> aVar, boolean z, d.c<T> cVar, d.b bVar, boolean z2) {
        this.f5046a = fVar;
        this.f5050e = aVar;
        this.f5051f = cVar;
        this.f5052g = bVar;
        this.f5047b = z;
        this.f5049d = z2;
        a(false);
    }

    private void a(boolean z, com.duoduo.util.w0.f fVar) {
        String str = f5045j;
        com.duoduo.util.v0.a.c(str, m4152("\ue9bd怳\uf794\uffdf\ue9e0").intern() + fVar.g());
        com.duoduo.util.w0.a.a().a(fVar.g(), fVar.f(), new a(fVar));
        String str2 = f5045j;
        com.duoduo.util.v0.a.c(str2, m4152("\ue9a8怳\uf794ﾊ\ue9a8怸\uf7da").intern() + this.f5046a.g());
    }

    private void a(boolean z) {
        if (z) {
            w.a(w.b.NET, new b());
        } else if (!e()) {
            c();
            f();
        }
    }

    private boolean a(T t) {
        if (this.f5050e == null) {
            return false;
        }
        this.f5054i.post(new d(t));
        return true;
    }
}
