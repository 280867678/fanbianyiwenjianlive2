package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0955c;
import p006b.p021e.p024b.C0965i;
import p006b.p021e.p024b.p025k.p026n.C0998i;
import p006b.p021e.p024b.p025k.p026n.C1006o;

/* renamed from: b.e.b.k.d */
/* loaded from: classes.dex */
public class C0971d {

    /* renamed from: b */
    private int f5128b;

    /* renamed from: c */
    private boolean f5129c;

    /* renamed from: d */
    public final C0974e f5130d;

    /* renamed from: e */
    public final EnumC0973b f5131e;

    /* renamed from: f */
    public C0971d f5132f;

    /* renamed from: i */
    C0965i f5135i;

    /* renamed from: a */
    private HashSet<C0971d> f5127a = null;

    /* renamed from: g */
    public int f5133g = 0;

    /* renamed from: h */
    int f5134h = -1;

    /* renamed from: b.e.b.k.d$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0972a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5136a;

        static {
            int[] iArr = new int[EnumC0973b.values().length];
            f5136a = iArr;
            try {
                iArr[EnumC0973b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5136a[EnumC0973b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5136a[EnumC0973b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5136a[EnumC0973b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5136a[EnumC0973b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5136a[EnumC0973b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5136a[EnumC0973b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5136a[EnumC0973b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5136a[EnumC0973b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b.e.b.k.d$b */
    /* loaded from: classes.dex */
    public enum EnumC0973b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C0971d(C0974e c0974e, EnumC0973b enumC0973b) {
        this.f5130d = c0974e;
        this.f5131e = enumC0973b;
    }

    /* renamed from: a */
    public boolean m22356a(C0971d c0971d, int i) {
        return m22355b(c0971d, i, -1, false);
    }

    /* renamed from: b */
    public boolean m22355b(C0971d c0971d, int i, int i2, boolean z) {
        if (c0971d == null) {
            m22340q();
            return true;
        } else if (!z && !m22341p(c0971d)) {
            return false;
        } else {
            this.f5132f = c0971d;
            if (c0971d.f5127a == null) {
                c0971d.f5127a = new HashSet<>();
            }
            HashSet<C0971d> hashSet = this.f5132f.f5127a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            if (i > 0) {
                this.f5133g = i;
            } else {
                this.f5133g = 0;
            }
            this.f5134h = i2;
            return true;
        }
    }

    /* renamed from: c */
    public void m22354c(int i, ArrayList<C1006o> arrayList, C1006o c1006o) {
        HashSet<C0971d> hashSet = this.f5127a;
        if (hashSet != null) {
            Iterator<C0971d> it = hashSet.iterator();
            while (it.hasNext()) {
                C0998i.m22065a(it.next().f5130d, i, arrayList, c1006o);
            }
        }
    }

    /* renamed from: d */
    public HashSet<C0971d> m22353d() {
        return this.f5127a;
    }

    /* renamed from: e */
    public int m22352e() {
        if (!this.f5129c) {
            return 0;
        }
        return this.f5128b;
    }

    /* renamed from: f */
    public int m22351f() {
        C0971d c0971d;
        if (this.f5130d.m22297T() == 8) {
            return 0;
        }
        return (this.f5134h <= -1 || (c0971d = this.f5132f) == null || c0971d.f5130d.m22297T() != 8) ? this.f5133g : this.f5134h;
    }

    /* renamed from: g */
    public final C0971d m22350g() {
        switch (C0972a.f5136a[this.f5131e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f5130d.f5162M;
            case 3:
                return this.f5130d.f5158K;
            case 4:
                return this.f5130d.f5164N;
            case 5:
                return this.f5130d.f5160L;
            default:
                throw new AssertionError(this.f5131e.name());
        }
    }

    /* renamed from: h */
    public C0974e m22349h() {
        return this.f5130d;
    }

    /* renamed from: i */
    public C0965i m22348i() {
        return this.f5135i;
    }

    /* renamed from: j */
    public C0971d m22347j() {
        return this.f5132f;
    }

    /* renamed from: k */
    public EnumC0973b m22346k() {
        return this.f5131e;
    }

    /* renamed from: l */
    public boolean m22345l() {
        HashSet<C0971d> hashSet = this.f5127a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C0971d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m22350g().m22342o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m22344m() {
        HashSet<C0971d> hashSet = this.f5127a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean m22343n() {
        return this.f5129c;
    }

    /* renamed from: o */
    public boolean m22342o() {
        return this.f5132f != null;
    }

    /* renamed from: p */
    public boolean m22341p(C0971d c0971d) {
        boolean z = false;
        if (c0971d == null) {
            return false;
        }
        EnumC0973b m22346k = c0971d.m22346k();
        EnumC0973b enumC0973b = this.f5131e;
        if (m22346k == enumC0973b) {
            return enumC0973b != EnumC0973b.BASELINE || (c0971d.m22349h().m22289X() && m22349h().m22289X());
        }
        switch (C0972a.f5136a[enumC0973b.ordinal()]) {
            case 1:
                return (m22346k == EnumC0973b.BASELINE || m22346k == EnumC0973b.CENTER_X || m22346k == EnumC0973b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z2 = m22346k == EnumC0973b.LEFT || m22346k == EnumC0973b.RIGHT;
                if (!(c0971d.m22349h() instanceof C0980h)) {
                    return z2;
                }
                if (z2 || m22346k == EnumC0973b.CENTER_X) {
                    z = true;
                }
                return z;
            case 4:
            case 5:
                boolean z3 = m22346k == EnumC0973b.TOP || m22346k == EnumC0973b.BOTTOM;
                if (!(c0971d.m22349h() instanceof C0980h)) {
                    return z3;
                }
                if (z3 || m22346k == EnumC0973b.CENTER_Y) {
                    z = true;
                }
                return z;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f5131e.name());
        }
    }

    /* renamed from: q */
    public void m22340q() {
        HashSet<C0971d> hashSet;
        C0971d c0971d = this.f5132f;
        if (c0971d != null && (hashSet = c0971d.f5127a) != null) {
            hashSet.remove(this);
            if (this.f5132f.f5127a.size() == 0) {
                this.f5132f.f5127a = null;
            }
        }
        this.f5127a = null;
        this.f5132f = null;
        this.f5133g = 0;
        this.f5134h = -1;
        this.f5129c = false;
        this.f5128b = 0;
    }

    /* renamed from: r */
    public void m22339r() {
        this.f5129c = false;
        this.f5128b = 0;
    }

    /* renamed from: s */
    public void m22338s(C0955c c0955c) {
        C0965i c0965i = this.f5135i;
        if (c0965i == null) {
            this.f5135i = new C0965i(C0965i.EnumC0966a.UNRESTRICTED, null);
        } else {
            c0965i.m22392d();
        }
    }

    /* renamed from: t */
    public void m22337t(int i) {
        this.f5128b = i;
        this.f5129c = true;
    }

    public String toString() {
        return this.f5130d.m22252u() + ":" + this.f5131e.toString();
    }

    /* renamed from: u */
    public void m22336u(int i) {
        if (m22342o()) {
            this.f5134h = i;
        }
    }
}
