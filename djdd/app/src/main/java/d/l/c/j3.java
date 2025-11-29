package d.l.c;

/* loaded from: classes.dex */
public final class j3 {

    /* loaded from: classes.dex */
    public static final class a extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10389a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10391c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10393e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10395g;

        /* renamed from: i  reason: collision with root package name */
        private boolean f10397i;

        /* renamed from: k  reason: collision with root package name */
        private boolean f10399k;
        private boolean m;
        private boolean o;
        private boolean q;
        private boolean s;
        private boolean u;

        /* renamed from: b  reason: collision with root package name */
        private int f10390b = 0;

        /* renamed from: d  reason: collision with root package name */
        private long f10392d = 0;

        /* renamed from: f  reason: collision with root package name */
        private String f10394f = "";

        /* renamed from: h  reason: collision with root package name */
        private String f10396h = "";

        /* renamed from: j  reason: collision with root package name */
        private String f10398j = "";
        private String l = "";
        private String n = "";
        private int p = 1;
        private int r = 0;
        private int t = 0;
        private String v = "";
        private int w = -1;

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.w < 0) {
                mo5800b();
            }
            return this.w;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public long mo5798a() {
            return this.f10392d;
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public a mo5798a() {
            this.f10399k = false;
            this.l = "";
            return this;
        }

        public a a(int i2) {
            this.f10389a = true;
            this.f10390b = i2;
            return this;
        }

        public a a(long j2) {
            this.f10391c = true;
            this.f10392d = j2;
            return this;
        }

        @Override // d.l.c.e3
        public a a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                switch (a2) {
                    case 0:
                        return this;
                    case 8:
                        a(b0Var.m5628b());
                        break;
                    case 16:
                        a(b0Var.m5629b());
                        break;
                    case 26:
                        a(b0Var.m5622a());
                        break;
                    case 34:
                        b(b0Var.m5622a());
                        break;
                    case 42:
                        c(b0Var.m5622a());
                        break;
                    case 50:
                        d(b0Var.m5622a());
                        break;
                    case 58:
                        e(b0Var.m5622a());
                        break;
                    case 64:
                        b(b0Var.m5628b());
                        break;
                    case 72:
                        c(b0Var.m5628b());
                        break;
                    case 80:
                        d(b0Var.m5628b());
                        break;
                    case 90:
                        f(b0Var.m5622a());
                        break;
                    default:
                        if (a(b0Var, a2)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }

        public a a(String str) {
            this.f10393e = true;
            this.f10394f = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public String mo5798a() {
            return this.f10394f;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5657a(1, c());
            }
            if (mo5800b()) {
                c1Var.m5671b(2, mo5798a());
            }
            if (m5754c()) {
                c1Var.m5661a(3, mo5798a());
            }
            if (m5756d()) {
                c1Var.m5661a(4, mo5800b());
            }
            if (m5758e()) {
                c1Var.m5661a(5, m5753c());
            }
            if (m5760f()) {
                c1Var.m5661a(6, m5755d());
            }
            if (g()) {
                c1Var.m5661a(7, m5757e());
            }
            if (h()) {
                c1Var.m5657a(8, d());
            }
            if (i()) {
                c1Var.m5657a(9, e());
            }
            if (j()) {
                c1Var.m5657a(10, f());
            }
            if (k()) {
                c1Var.m5661a(11, m5759f());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10389a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, c());
            }
            if (mo5800b()) {
                i2 += c1.b(2, mo5798a());
            }
            if (m5754c()) {
                i2 += c1.a(3, mo5798a());
            }
            if (m5756d()) {
                i2 += c1.a(4, mo5800b());
            }
            if (m5758e()) {
                i2 += c1.a(5, m5753c());
            }
            if (m5760f()) {
                i2 += c1.a(6, m5755d());
            }
            if (g()) {
                i2 += c1.a(7, m5757e());
            }
            if (h()) {
                i2 += c1.a(8, d());
            }
            if (i()) {
                i2 += c1.a(9, e());
            }
            if (j()) {
                i2 += c1.a(10, f());
            }
            if (k()) {
                i2 += c1.a(11, m5759f());
            }
            this.w = i2;
            return i2;
        }

        public a b(int i2) {
            this.o = true;
            this.p = i2;
            return this;
        }

        public a b(String str) {
            this.f10395g = true;
            this.f10396h = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10396h;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10391c;
        }

        public int c() {
            return this.f10390b;
        }

        public a c(int i2) {
            this.q = true;
            this.r = i2;
            return this;
        }

        public a c(String str) {
            this.f10397i = true;
            this.f10398j = str;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public String m5753c() {
            return this.f10398j;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5754c() {
            return this.f10393e;
        }

        public int d() {
            return this.p;
        }

        public a d(int i2) {
            this.s = true;
            this.t = i2;
            return this;
        }

        public a d(String str) {
            this.f10399k = true;
            this.l = str;
            return this;
        }

        /* renamed from: d  reason: collision with other method in class */
        public String m5755d() {
            return this.l;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m5756d() {
            return this.f10395g;
        }

        public int e() {
            return this.r;
        }

        public a e(String str) {
            this.m = true;
            this.n = str;
            return this;
        }

        /* renamed from: e  reason: collision with other method in class */
        public String m5757e() {
            return this.n;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m5758e() {
            return this.f10397i;
        }

        public int f() {
            return this.t;
        }

        public a f(String str) {
            this.u = true;
            this.v = str;
            return this;
        }

        /* renamed from: f  reason: collision with other method in class */
        public String m5759f() {
            return this.v;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m5760f() {
            return this.f10399k;
        }

        public boolean g() {
            return this.m;
        }

        public boolean h() {
            return this.o;
        }

        public boolean i() {
            return this.q;
        }

        public boolean j() {
            return this.s;
        }

        public boolean k() {
            return this.u;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10400a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10402c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10404e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10406g;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10401b = false;

        /* renamed from: d  reason: collision with root package name */
        private int f10403d = 0;

        /* renamed from: f  reason: collision with root package name */
        private int f10405f = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f10407h = 0;

        /* renamed from: i  reason: collision with root package name */
        private int f10408i = -1;

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10408i < 0) {
                mo5800b();
            }
            return this.f10408i;
        }

        public b a(int i2) {
            this.f10402c = true;
            this.f10403d = i2;
            return this;
        }

        @Override // d.l.c.e3
        public b a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 8) {
                    a(b0Var.m5625a());
                } else if (a2 == 24) {
                    a(b0Var.m5628b());
                } else if (a2 == 32) {
                    b(b0Var.m5628b());
                } else if (a2 == 40) {
                    c(b0Var.m5628b());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public b a(boolean z) {
            this.f10400a = true;
            this.f10401b = z;
            return this;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5800b()) {
                c1Var.m5662a(1, mo5798a());
            }
            if (m5763c()) {
                c1Var.m5657a(3, c());
            }
            if (m5764d()) {
                c1Var.m5657a(4, d());
            }
            if (m5765e()) {
                c1Var.m5657a(5, e());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5798a() {
            return this.f10401b;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5800b()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (m5763c()) {
                i2 += c1.a(3, c());
            }
            if (m5764d()) {
                i2 += c1.a(4, d());
            }
            if (m5765e()) {
                i2 += c1.a(5, e());
            }
            this.f10408i = i2;
            return i2;
        }

        public b b(int i2) {
            this.f10404e = true;
            this.f10405f = i2;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo5800b() {
            return this.f10400a;
        }

        public int c() {
            return this.f10403d;
        }

        public b c(int i2) {
            this.f10406g = true;
            this.f10407h = i2;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5763c() {
            return this.f10402c;
        }

        public int d() {
            return this.f10405f;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m5764d() {
            return this.f10404e;
        }

        public int e() {
            return this.f10407h;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m5765e() {
            return this.f10406g;
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10409a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10411c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10413e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10415g;

        /* renamed from: i  reason: collision with root package name */
        private boolean f10417i;

        /* renamed from: k  reason: collision with root package name */
        private boolean f10419k;

        /* renamed from: b  reason: collision with root package name */
        private String f10410b = "";

        /* renamed from: d  reason: collision with root package name */
        private String f10412d = "";

        /* renamed from: f  reason: collision with root package name */
        private String f10414f = "";

        /* renamed from: h  reason: collision with root package name */
        private String f10416h = "";

        /* renamed from: j  reason: collision with root package name */
        private String f10418j = "";
        private String l = "";
        private int m = -1;

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.m < 0) {
                mo5800b();
            }
            return this.m;
        }

        @Override // d.l.c.e3
        public c a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5622a());
                } else if (a2 == 18) {
                    b(b0Var.m5622a());
                } else if (a2 == 26) {
                    c(b0Var.m5622a());
                } else if (a2 == 34) {
                    d(b0Var.m5622a());
                } else if (a2 == 42) {
                    e(b0Var.m5622a());
                } else if (a2 == 50) {
                    f(b0Var.m5622a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public c a(String str) {
            this.f10409a = true;
            this.f10410b = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public String mo5798a() {
            return this.f10410b;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5661a(1, mo5798a());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5800b());
            }
            if (m5768c()) {
                c1Var.m5661a(3, c());
            }
            if (m5769d()) {
                c1Var.m5661a(4, d());
            }
            if (m5770e()) {
                c1Var.m5661a(5, e());
            }
            if (m5771f()) {
                c1Var.m5661a(6, f());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10409a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5800b());
            }
            if (m5768c()) {
                i2 += c1.a(3, c());
            }
            if (m5769d()) {
                i2 += c1.a(4, d());
            }
            if (m5770e()) {
                i2 += c1.a(5, e());
            }
            if (m5771f()) {
                i2 += c1.a(6, f());
            }
            this.m = i2;
            return i2;
        }

        public c b(String str) {
            this.f10411c = true;
            this.f10412d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10412d;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10411c;
        }

        public c c(String str) {
            this.f10413e = true;
            this.f10414f = str;
            return this;
        }

        public String c() {
            return this.f10414f;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5768c() {
            return this.f10413e;
        }

        public c d(String str) {
            this.f10415g = true;
            this.f10416h = str;
            return this;
        }

        public String d() {
            return this.f10416h;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m5769d() {
            return this.f10415g;
        }

        public c e(String str) {
            this.f10417i = true;
            this.f10418j = str;
            return this;
        }

        public String e() {
            return this.f10418j;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m5770e() {
            return this.f10417i;
        }

        public c f(String str) {
            this.f10419k = true;
            this.l = str;
            return this;
        }

        public String f() {
            return this.l;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m5771f() {
            return this.f10419k;
        }
    }

    /* loaded from: classes.dex */
    public static final class d extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10420a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10422c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10424e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10426g;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10421b = false;

        /* renamed from: d  reason: collision with root package name */
        private String f10423d = "";

        /* renamed from: f  reason: collision with root package name */
        private String f10425f = "";

        /* renamed from: h  reason: collision with root package name */
        private String f10427h = "";

        /* renamed from: i  reason: collision with root package name */
        private int f10428i = -1;

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10428i < 0) {
                mo5800b();
            }
            return this.f10428i;
        }

        @Override // d.l.c.e3
        public d a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 8) {
                    a(b0Var.m5625a());
                } else if (a2 == 18) {
                    a(b0Var.m5622a());
                } else if (a2 == 26) {
                    b(b0Var.m5622a());
                } else if (a2 == 34) {
                    c(b0Var.m5622a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public d a(String str) {
            this.f10422c = true;
            this.f10423d = str;
            return this;
        }

        public d a(boolean z) {
            this.f10420a = true;
            this.f10421b = z;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public String mo5798a() {
            return this.f10423d;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5800b()) {
                c1Var.m5662a(1, mo5798a());
            }
            if (m5774c()) {
                c1Var.m5661a(2, mo5798a());
            }
            if (d()) {
                c1Var.m5661a(3, mo5800b());
            }
            if (e()) {
                c1Var.m5661a(4, c());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10421b;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5800b()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (m5774c()) {
                i2 += c1.a(2, mo5798a());
            }
            if (d()) {
                i2 += c1.a(3, mo5800b());
            }
            if (e()) {
                i2 += c1.a(4, c());
            }
            this.f10428i = i2;
            return i2;
        }

        public d b(String str) {
            this.f10424e = true;
            this.f10425f = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10425f;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10420a;
        }

        public d c(String str) {
            this.f10426g = true;
            this.f10427h = str;
            return this;
        }

        public String c() {
            return this.f10427h;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5774c() {
            return this.f10422c;
        }

        public boolean d() {
            return this.f10424e;
        }

        public boolean e() {
            return this.f10426g;
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10429a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10431c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10433e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10435g;

        /* renamed from: i  reason: collision with root package name */
        private boolean f10437i;

        /* renamed from: k  reason: collision with root package name */
        private boolean f10439k;
        private boolean m;
        private boolean o;
        private boolean q;
        private boolean s;

        /* renamed from: b  reason: collision with root package name */
        private int f10430b = 0;

        /* renamed from: d  reason: collision with root package name */
        private String f10432d = "";

        /* renamed from: f  reason: collision with root package name */
        private String f10434f = "";

        /* renamed from: h  reason: collision with root package name */
        private String f10436h = "";

        /* renamed from: j  reason: collision with root package name */
        private int f10438j = 0;
        private String l = "";
        private String n = "";
        private String p = "";
        private b r = null;
        private int t = 0;
        private int u = -1;

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.u < 0) {
                mo5800b();
            }
            return this.u;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public b mo5798a() {
            return this.r;
        }

        public e a(int i2) {
            this.f10429a = true;
            this.f10430b = i2;
            return this;
        }

        @Override // d.l.c.e3
        public e a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                switch (a2) {
                    case 0:
                        return this;
                    case 8:
                        a(b0Var.c());
                        break;
                    case 18:
                        a(b0Var.m5622a());
                        break;
                    case 26:
                        b(b0Var.m5622a());
                        break;
                    case 34:
                        c(b0Var.m5622a());
                        break;
                    case 40:
                        b(b0Var.m5628b());
                        break;
                    case 50:
                        d(b0Var.m5622a());
                        break;
                    case 58:
                        e(b0Var.m5622a());
                        break;
                    case 66:
                        f(b0Var.m5622a());
                        break;
                    case 74:
                        b bVar = new b();
                        b0Var.a(bVar);
                        a(bVar);
                        break;
                    case 80:
                        c(b0Var.m5628b());
                        break;
                    default:
                        if (a(b0Var, a2)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }

        public e a(b bVar) {
            if (bVar != null) {
                this.q = true;
                this.r = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        public e a(String str) {
            this.f10431c = true;
            this.f10432d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public String mo5798a() {
            return this.f10432d;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5670b(1, c());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5798a());
            }
            if (m5779c()) {
                c1Var.m5661a(3, mo5800b());
            }
            if (m5781d()) {
                c1Var.m5661a(4, m5778c());
            }
            if (m5783e()) {
                c1Var.m5657a(5, d());
            }
            if (m5784f()) {
                c1Var.m5661a(6, m5780d());
            }
            if (g()) {
                c1Var.m5661a(7, m5782e());
            }
            if (h()) {
                c1Var.m5661a(8, f());
            }
            if (i()) {
                c1Var.m5660a(9, (e3) mo5798a());
            }
            if (j()) {
                c1Var.m5657a(10, e());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5798a() {
            return this.f10429a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.b(1, c());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5798a());
            }
            if (m5779c()) {
                i2 += c1.a(3, mo5800b());
            }
            if (m5781d()) {
                i2 += c1.a(4, m5778c());
            }
            if (m5783e()) {
                i2 += c1.a(5, d());
            }
            if (m5784f()) {
                i2 += c1.a(6, m5780d());
            }
            if (g()) {
                i2 += c1.a(7, m5782e());
            }
            if (h()) {
                i2 += c1.a(8, f());
            }
            if (i()) {
                i2 += c1.a(9, (e3) mo5798a());
            }
            if (j()) {
                i2 += c1.a(10, e());
            }
            this.u = i2;
            return i2;
        }

        public e b(int i2) {
            this.f10437i = true;
            this.f10438j = i2;
            return this;
        }

        public e b(String str) {
            this.f10433e = true;
            this.f10434f = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10434f;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10431c;
        }

        public int c() {
            return this.f10430b;
        }

        public e c(int i2) {
            this.s = true;
            this.t = i2;
            return this;
        }

        public e c(String str) {
            this.f10435g = true;
            this.f10436h = str;
            return this;
        }

        /* renamed from: c  reason: collision with other method in class */
        public String m5778c() {
            return this.f10436h;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5779c() {
            return this.f10433e;
        }

        public int d() {
            return this.f10438j;
        }

        public e d(String str) {
            this.f10439k = true;
            this.l = str;
            return this;
        }

        /* renamed from: d  reason: collision with other method in class */
        public String m5780d() {
            return this.l;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m5781d() {
            return this.f10435g;
        }

        public int e() {
            return this.t;
        }

        public e e(String str) {
            this.m = true;
            this.n = str;
            return this;
        }

        /* renamed from: e  reason: collision with other method in class */
        public String m5782e() {
            return this.n;
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m5783e() {
            return this.f10437i;
        }

        public e f(String str) {
            this.o = true;
            this.p = str;
            return this;
        }

        public String f() {
            return this.p;
        }

        /* renamed from: f  reason: collision with other method in class */
        public boolean m5784f() {
            return this.f10439k;
        }

        public boolean g() {
            return this.m;
        }

        public boolean h() {
            return this.o;
        }

        public boolean i() {
            return this.q;
        }

        public boolean j() {
            return this.s;
        }
    }

    /* loaded from: classes.dex */
    public static final class f extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10440a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10442c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10444e;

        /* renamed from: b  reason: collision with root package name */
        private String f10441b = "";

        /* renamed from: d  reason: collision with root package name */
        private String f10443d = "";

        /* renamed from: f  reason: collision with root package name */
        private b f10445f = null;

        /* renamed from: g  reason: collision with root package name */
        private int f10446g = -1;

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10446g < 0) {
                mo5800b();
            }
            return this.f10446g;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public b mo5798a() {
            return this.f10445f;
        }

        @Override // d.l.c.e3
        public f a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5622a());
                } else if (a2 == 18) {
                    b(b0Var.m5622a());
                } else if (a2 == 26) {
                    b bVar = new b();
                    b0Var.a(bVar);
                    a(bVar);
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public f a(b bVar) {
            if (bVar != null) {
                this.f10444e = true;
                this.f10445f = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        public f a(String str) {
            this.f10440a = true;
            this.f10441b = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public String mo5798a() {
            return this.f10441b;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5661a(1, mo5798a());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5800b());
            }
            if (c()) {
                c1Var.m5660a(3, (e3) mo5798a());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5798a() {
            return this.f10440a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5800b());
            }
            if (c()) {
                i2 += c1.a(3, (e3) mo5798a());
            }
            this.f10446g = i2;
            return i2;
        }

        public f b(String str) {
            this.f10442c = true;
            this.f10443d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10443d;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10442c;
        }

        public boolean c() {
            return this.f10444e;
        }
    }

    /* loaded from: classes.dex */
    public static final class g extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10447a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10449c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10451e;

        /* renamed from: b  reason: collision with root package name */
        private String f10448b = "";

        /* renamed from: d  reason: collision with root package name */
        private String f10450d = "";

        /* renamed from: f  reason: collision with root package name */
        private String f10452f = "";

        /* renamed from: g  reason: collision with root package name */
        private int f10453g = -1;

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10453g < 0) {
                mo5800b();
            }
            return this.f10453g;
        }

        @Override // d.l.c.e3
        public g a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5622a());
                } else if (a2 == 18) {
                    b(b0Var.m5622a());
                } else if (a2 == 26) {
                    c(b0Var.m5622a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public g a(String str) {
            this.f10447a = true;
            this.f10448b = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public String mo5798a() {
            return this.f10448b;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5661a(1, mo5798a());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5800b());
            }
            if (m5790c()) {
                c1Var.m5661a(3, c());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10447a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5800b());
            }
            if (m5790c()) {
                i2 += c1.a(3, c());
            }
            this.f10453g = i2;
            return i2;
        }

        public g b(String str) {
            this.f10449c = true;
            this.f10450d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public String mo5800b() {
            return this.f10450d;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public boolean mo5800b() {
            return this.f10449c;
        }

        public g c(String str) {
            this.f10451e = true;
            this.f10452f = str;
            return this;
        }

        public String c() {
            return this.f10452f;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5790c() {
            return this.f10451e;
        }
    }

    /* loaded from: classes.dex */
    public static final class h extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10454a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10456c;

        /* renamed from: b  reason: collision with root package name */
        private int f10455b = 0;

        /* renamed from: d  reason: collision with root package name */
        private String f10457d = "";

        /* renamed from: e  reason: collision with root package name */
        private int f10458e = -1;

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10458e < 0) {
                mo5800b();
            }
            return this.f10458e;
        }

        public h a(int i2) {
            this.f10454a = true;
            this.f10455b = i2;
            return this;
        }

        @Override // d.l.c.e3
        public h a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 8) {
                    a(b0Var.m5628b());
                } else if (a2 == 18) {
                    a(b0Var.m5622a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public h a(String str) {
            this.f10456c = true;
            this.f10457d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public String mo5798a() {
            return this.f10457d;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5657a(1, c());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5798a());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10454a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, c());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5798a());
            }
            this.f10458e = i2;
            return i2;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo5800b() {
            return this.f10456c;
        }

        public int c() {
            return this.f10455b;
        }
    }

    /* loaded from: classes.dex */
    public static final class i extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10459a;

        /* renamed from: b  reason: collision with root package name */
        private d.l.c.a f10460b = d.l.c.a.f10035a;

        /* renamed from: c  reason: collision with root package name */
        private int f10461c = -1;

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10461c < 0) {
                mo5800b();
            }
            return this.f10461c;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public d.l.c.a mo5798a() {
            return this.f10460b;
        }

        public i a(d.l.c.a aVar) {
            this.f10459a = true;
            this.f10460b = aVar;
            return this;
        }

        @Override // d.l.c.e3
        public i a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5621a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5659a(1, mo5798a());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10459a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            this.f10461c = i2;
            return i2;
        }
    }

    /* loaded from: classes.dex */
    public static final class j extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10462a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10464c;

        /* renamed from: b  reason: collision with root package name */
        private d.l.c.a f10463b = d.l.c.a.f10035a;

        /* renamed from: d  reason: collision with root package name */
        private b f10465d = null;

        /* renamed from: e  reason: collision with root package name */
        private int f10466e = -1;

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10466e < 0) {
                mo5800b();
            }
            return this.f10466e;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public d.l.c.a mo5798a() {
            return this.f10463b;
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public b mo5798a() {
            return this.f10465d;
        }

        public j a(d.l.c.a aVar) {
            this.f10462a = true;
            this.f10463b = aVar;
            return this;
        }

        @Override // d.l.c.e3
        public j a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5621a());
                } else if (a2 == 18) {
                    b bVar = new b();
                    b0Var.a(bVar);
                    a(bVar);
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public j a(b bVar) {
            if (bVar != null) {
                this.f10464c = true;
                this.f10465d = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5659a(1, mo5798a());
            }
            if (mo5800b()) {
                c1Var.m5660a(2, (e3) mo5798a());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5798a() {
            return this.f10462a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (mo5800b()) {
                i2 += c1.a(2, (e3) mo5798a());
            }
            this.f10466e = i2;
            return i2;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo5800b() {
            return this.f10464c;
        }
    }

    /* loaded from: classes.dex */
    public static final class k extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10467a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10469c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10471e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10473g;

        /* renamed from: i  reason: collision with root package name */
        private boolean f10475i;

        /* renamed from: k  reason: collision with root package name */
        private boolean f10477k;

        /* renamed from: b  reason: collision with root package name */
        private String f10468b = "";

        /* renamed from: d  reason: collision with root package name */
        private String f10470d = "";

        /* renamed from: f  reason: collision with root package name */
        private long f10472f = 0;

        /* renamed from: h  reason: collision with root package name */
        private long f10474h = 0;

        /* renamed from: j  reason: collision with root package name */
        private boolean f10476j = false;
        private int l = 0;
        private int m = -1;

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.m < 0) {
                mo5800b();
            }
            return this.m;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public long mo5798a() {
            return this.f10472f;
        }

        public k a(int i2) {
            this.f10477k = true;
            this.l = i2;
            return this;
        }

        public k a(long j2) {
            this.f10471e = true;
            this.f10472f = j2;
            return this;
        }

        @Override // d.l.c.e3
        public k a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 10) {
                    a(b0Var.m5622a());
                } else if (a2 == 18) {
                    b(b0Var.m5622a());
                } else if (a2 == 24) {
                    a(b0Var.m5620a());
                } else if (a2 == 32) {
                    b(b0Var.m5620a());
                } else if (a2 == 40) {
                    a(b0Var.m5625a());
                } else if (a2 == 48) {
                    a(b0Var.m5628b());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public k a(String str) {
            this.f10467a = true;
            this.f10468b = str;
            return this;
        }

        public k a(boolean z) {
            this.f10475i = true;
            this.f10476j = z;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public String mo5798a() {
            return this.f10468b;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5661a(1, mo5798a());
            }
            if (mo5800b()) {
                c1Var.m5661a(2, mo5800b());
            }
            if (m5801c()) {
                c1Var.m5658a(3, mo5798a());
            }
            if (d()) {
                c1Var.m5658a(4, mo5800b());
            }
            if (f()) {
                c1Var.m5662a(5, e());
            }
            if (g()) {
                c1Var.m5657a(6, c());
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo5798a() {
            return this.f10467a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            if (mo5798a()) {
                i2 = 0 + c1.a(1, mo5798a());
            }
            if (mo5800b()) {
                i2 += c1.a(2, mo5800b());
            }
            if (m5801c()) {
                i2 += c1.a(3, mo5798a());
            }
            if (d()) {
                i2 += c1.a(4, mo5800b());
            }
            if (f()) {
                i2 += c1.a(5, e());
            }
            if (g()) {
                i2 += c1.a(6, c());
            }
            this.m = i2;
            return i2;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public long mo5800b() {
            return this.f10474h;
        }

        public k b(long j2) {
            this.f10473g = true;
            this.f10474h = j2;
            return this;
        }

        public k b(String str) {
            this.f10469c = true;
            this.f10470d = str;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public String mo5800b() {
            return this.f10470d;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo5800b() {
            return this.f10469c;
        }

        public int c() {
            return this.l;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5801c() {
            return this.f10471e;
        }

        public boolean d() {
            return this.f10473g;
        }

        public boolean e() {
            return this.f10476j;
        }

        public boolean f() {
            return this.f10475i;
        }

        public boolean g() {
            return this.f10477k;
        }
    }
}
