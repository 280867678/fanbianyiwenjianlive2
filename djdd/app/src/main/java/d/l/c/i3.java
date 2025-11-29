package d.l.c;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i3 {

    /* loaded from: classes.dex */
    public static final class a extends e3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f10333a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10335c;

        /* renamed from: e  reason: collision with root package name */
        private boolean f10337e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10339g;

        /* renamed from: b  reason: collision with root package name */
        private int f10334b = 0;

        /* renamed from: d  reason: collision with root package name */
        private boolean f10336d = false;

        /* renamed from: f  reason: collision with root package name */
        private int f10338f = 0;

        /* renamed from: h  reason: collision with root package name */
        private boolean f10340h = false;

        /* renamed from: i  reason: collision with root package name */
        private List<String> f10341i = Collections.emptyList();

        /* renamed from: j  reason: collision with root package name */
        private int f10342j = -1;

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b0 b0Var) {
            return new a().a(b0Var);
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public int mo5798a() {
            if (this.f10342j < 0) {
                mo5800b();
            }
            return this.f10342j;
        }

        public a a(int i2) {
            this.f10333a = true;
            this.f10334b = i2;
            return this;
        }

        @Override // d.l.c.e3
        public a a(b0 b0Var) {
            while (true) {
                int a2 = b0Var.m5619a();
                if (a2 == 0) {
                    return this;
                }
                if (a2 == 8) {
                    a(b0Var.c());
                } else if (a2 == 16) {
                    a(b0Var.m5625a());
                } else if (a2 == 24) {
                    b(b0Var.m5628b());
                } else if (a2 == 32) {
                    b(b0Var.m5625a());
                } else if (a2 == 42) {
                    a(b0Var.m5622a());
                } else if (!a(b0Var, a2)) {
                    return this;
                }
            }
        }

        public a a(String str) {
            if (str != null) {
                if (this.f10341i.isEmpty()) {
                    this.f10341i = new ArrayList();
                }
                this.f10341i.add(str);
                return this;
            }
            throw new NullPointerException();
        }

        public a a(boolean z) {
            this.f10335c = true;
            this.f10336d = z;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: a  reason: collision with other method in class */
        public List<String> mo5798a() {
            return this.f10341i;
        }

        @Override // d.l.c.e3
        public void a(c1 c1Var) {
            if (mo5798a()) {
                c1Var.m5670b(1, c());
            }
            if (m5737c()) {
                c1Var.m5662a(2, mo5800b());
            }
            if (m5738d()) {
                c1Var.m5657a(3, d());
            }
            if (f()) {
                c1Var.m5662a(4, m5739e());
            }
            for (String str : mo5798a()) {
                c1Var.m5661a(5, str);
            }
        }

        @Override // d.l.c.e3
        /* renamed from: a */
        public boolean mo5798a() {
            return this.f10333a;
        }

        @Override // d.l.c.e3
        /* renamed from: b */
        public int mo5800b() {
            int i2 = 0;
            int b2 = mo5798a() ? c1.b(1, c()) + 0 : 0;
            if (m5737c()) {
                b2 += c1.a(2, mo5800b());
            }
            if (m5738d()) {
                b2 += c1.a(3, d());
            }
            if (f()) {
                b2 += c1.a(4, m5739e());
            }
            for (String str : mo5798a()) {
                i2 += c1.a(str);
            }
            int size = b2 + i2 + (mo5798a().size() * 1);
            this.f10342j = size;
            return size;
        }

        public a b(int i2) {
            this.f10337e = true;
            this.f10338f = i2;
            return this;
        }

        public a b(boolean z) {
            this.f10339g = true;
            this.f10340h = z;
            return this;
        }

        @Override // d.l.c.e3
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo5800b() {
            return this.f10336d;
        }

        public int c() {
            return this.f10334b;
        }

        /* renamed from: c  reason: collision with other method in class */
        public boolean m5737c() {
            return this.f10335c;
        }

        public int d() {
            return this.f10338f;
        }

        /* renamed from: d  reason: collision with other method in class */
        public boolean m5738d() {
            return this.f10337e;
        }

        public int e() {
            return this.f10341i.size();
        }

        /* renamed from: e  reason: collision with other method in class */
        public boolean m5739e() {
            return this.f10340h;
        }

        public boolean f() {
            return this.f10339g;
        }
    }
}
