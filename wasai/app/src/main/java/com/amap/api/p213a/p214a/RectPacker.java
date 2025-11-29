package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.et */
/* loaded from: classes.dex */
public class RectPacker {

    /* renamed from: a */
    C2053b f9478a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RectPacker.java */
    /* renamed from: com.amap.api.a.a.et$a */
    /* loaded from: classes.dex */
    public enum EnumC2052a {
        FAIL,
        PERFECT,
        FIT
    }

    public RectPacker(int i, int i2) {
        this.f9478a = new C2053b(new C2054c(0, 0, i, i2));
    }

    /* renamed from: a */
    public C2054c m15304a(int i, int i2, String str) {
        C2053b a = this.f9478a.m15299a(i, i2, str);
        if (a != null) {
            return new C2054c(a.f9486b.f9490a, a.f9486b.f9491b, a.f9486b.f9492c, a.f9486b.f9493d);
        }
        return null;
    }

    /* renamed from: a */
    public boolean m15303a(String str) {
        return this.f9478a.m15298a(str);
    }

    /* renamed from: a */
    public int m15305a() {
        return this.f9478a.f9486b.f9492c;
    }

    /* renamed from: b */
    public int m15302b() {
        return this.f9478a.f9486b.f9493d;
    }

    /* compiled from: RectPacker.java */
    /* renamed from: com.amap.api.a.a.et$b */
    /* loaded from: classes.dex */
    class C2053b {

        /* renamed from: e */
        static final /* synthetic */ boolean f9484e = !RectPacker.class.desiredAssertionStatus();

        /* renamed from: a */
        String f9485a;

        /* renamed from: b */
        C2054c f9486b;

        /* renamed from: c */
        C2053b f9487c = null;

        /* renamed from: d */
        C2053b f9488d = null;

        C2053b(C2054c cVar) {
            this.f9486b = cVar;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        C2053b m15299a(int i, int i2, String str) {
            if (!m15301a()) {
                C2053b a = this.f9487c.m15299a(i, i2, str);
                return a == null ? this.f9488d.m15299a(i, i2, str) : a;
            } else if (this.f9485a != null) {
                return null;
            } else {
                switch (m15296b(i, i2)) {
                    case FAIL:
                        return null;
                    case PERFECT:
                        this.f9485a = str;
                        return this;
                    case FIT:
                        m15300a(i, i2);
                        break;
                }
                return this.f9487c.m15299a(i, i2, str);
            }
        }

        /* renamed from: a */
        boolean m15301a() {
            return this.f9487c == null;
        }

        /* renamed from: b */
        boolean m15297b() {
            return this.f9485a != null || !m15301a();
        }

        /* renamed from: a */
        boolean m15298a(String str) {
            if (!m15301a()) {
                boolean a = this.f9487c.m15298a(str);
                if (!a) {
                    a = this.f9488d.m15298a(str);
                }
                if (a && !this.f9487c.m15297b() && !this.f9488d.m15297b()) {
                    this.f9487c = null;
                    this.f9488d = null;
                }
                return a;
            } else if (!str.equals(this.f9485a)) {
                return false;
            } else {
                this.f9485a = null;
                return true;
            }
        }

        /* renamed from: a */
        void m15300a(int i, int i2) {
            C2054c cVar;
            C2054c cVar2;
            int i3 = this.f9486b.f9492c - i;
            int i4 = this.f9486b.f9493d - i2;
            if (!f9484e && i3 < 0) {
                throw new AssertionError();
            } else if (f9484e || i4 >= 0) {
                if (i3 > i4) {
                    C2054c cVar3 = new C2054c(this.f9486b.f9490a, this.f9486b.f9491b, i, this.f9486b.f9493d);
                    cVar2 = new C2054c(cVar3.f9490a + i, this.f9486b.f9491b, this.f9486b.f9492c - i, this.f9486b.f9493d);
                    cVar = cVar3;
                } else {
                    cVar = new C2054c(this.f9486b.f9490a, this.f9486b.f9491b, this.f9486b.f9492c, i2);
                    cVar2 = new C2054c(this.f9486b.f9490a, cVar.f9491b + i2, this.f9486b.f9492c, this.f9486b.f9493d - i2);
                }
                this.f9487c = new C2053b(cVar);
                this.f9488d = new C2053b(cVar2);
            } else {
                throw new AssertionError();
            }
        }

        /* renamed from: b */
        EnumC2052a m15296b(int i, int i2) {
            if (i > this.f9486b.f9492c || i2 > this.f9486b.f9493d) {
                return EnumC2052a.FAIL;
            }
            if (i == this.f9486b.f9492c && i2 == this.f9486b.f9493d) {
                return EnumC2052a.PERFECT;
            }
            return EnumC2052a.FIT;
        }
    }

    /* compiled from: RectPacker.java */
    /* renamed from: com.amap.api.a.a.et$c */
    /* loaded from: classes.dex */
    public static class C2054c {

        /* renamed from: a */
        public int f9490a;

        /* renamed from: b */
        public int f9491b;

        /* renamed from: c */
        public int f9492c;

        /* renamed from: d */
        public int f9493d;

        C2054c(int i, int i2, int i3, int i4) {
            this.f9490a = i;
            this.f9491b = i2;
            this.f9492c = i3;
            this.f9493d = i4;
        }

        public String toString() {
            return "[ x: " + this.f9490a + ", y: " + this.f9491b + ", w: " + this.f9492c + ", h: " + this.f9493d + " ]";
        }
    }
}
