package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0937c;
import p006b.p021e.p024b.C0947i;
import p006b.p021e.p024b.p025k.p026n.C0980i;
import p006b.p021e.p024b.p025k.p026n.C0988o;

/* renamed from: b.e.b.k.d */
/* loaded from: classes.dex */
public class C0953d {

    /* renamed from: b */
    private int f5122b;

    /* renamed from: c */
    private boolean f5123c;

    /* renamed from: d */
    public final C0956e f5124d;

    /* renamed from: e */
    public final EnumC0955b f5125e;

    /* renamed from: f */
    public C0953d f5126f;

    /* renamed from: i */
    C0947i f5129i;

    /* renamed from: a */
    private HashSet<C0953d> f5121a = null;

    /* renamed from: g */
    public int f5127g = 0;

    /* renamed from: h */
    int f5128h = -1;

    /* renamed from: b.e.b.k.d$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0954a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5130a;

        static {
            int[] iArr = new int[EnumC0955b.values().length];
            f5130a = iArr;
            try {
                iArr[EnumC0955b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5130a[EnumC0955b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5130a[EnumC0955b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5130a[EnumC0955b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5130a[EnumC0955b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5130a[EnumC0955b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5130a[EnumC0955b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5130a[EnumC0955b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5130a[EnumC0955b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b.e.b.k.d$b */
    /* loaded from: classes.dex */
    public enum EnumC0955b {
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

    public C0953d(C0956e c0956e, EnumC0955b enumC0955b) {
        this.f5124d = c0956e;
        this.f5125e = enumC0955b;
    }

    /* renamed from: a */
    public boolean mo5553a(C0953d c0953d, int i) {
        return mo5554b(c0953d, i, -1, false);
    }

    /* renamed from: b */
    public boolean mo5554b(C0953d c0953d, int i, int i2, boolean z) {
        if (c0953d == null) {
            mo5569q();
            return true;
        } else if (!z && !mo5568p(c0953d)) {
            return false;
        } else {
            this.f5126f = c0953d;
            if (c0953d.f5121a == null) {
                c0953d.f5121a = new HashSet<>();
            }
            HashSet<C0953d> hashSet = this.f5126f.f5121a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            if (i > 0) {
                this.f5127g = i;
            } else {
                this.f5127g = 0;
            }
            this.f5128h = i2;
            return true;
        }
    }

    /* renamed from: c */
    public void mo5555c(int i, ArrayList<C0988o> arrayList, C0988o c0988o) {
        HashSet<C0953d> hashSet = this.f5121a;
        if (hashSet != null) {
            Iterator<C0953d> it = hashSet.iterator();
            while (it.hasNext()) {
                C0980i.m5700a(it.next().f5124d, i, arrayList, c0988o);
            }
        }
    }

    /* renamed from: d */
    public HashSet<C0953d> mo5556d() {
        return this.f5121a;
    }

    /* renamed from: e */
    public int mo5557e() {
        if (!this.f5123c) {
            return 0;
        }
        return this.f5122b;
    }

    /* renamed from: f */
    public int mo5558f() {
        C0953d c0953d;
        if (this.f5124d.mo5613T() == 8) {
            return 0;
        }
        return (this.f5128h <= -1 || (c0953d = this.f5126f) == null || c0953d.f5124d.mo5613T() != 8) ? this.f5127g : this.f5128h;
    }

    /* renamed from: g */
    public final C0953d mo5559g() {
        switch (C0954a.f5130a[this.f5125e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f5124d.f5156M;
            case 3:
                return this.f5124d.f5152K;
            case 4:
                return this.f5124d.f5158N;
            case 5:
                return this.f5124d.f5154L;
            default:
                throw new AssertionError(this.f5125e.name());
        }
    }

    /* renamed from: h */
    public C0956e mo5560h() {
        return this.f5124d;
    }

    /* renamed from: i */
    public C0947i mo5561i() {
        return this.f5129i;
    }

    /* renamed from: j */
    public C0953d mo5562j() {
        return this.f5126f;
    }

    /* renamed from: k */
    public EnumC0955b mo5563k() {
        return this.f5125e;
    }

    /* renamed from: l */
    public boolean mo5564l() {
        HashSet<C0953d> hashSet = this.f5121a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C0953d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().mo5559g().mo5567o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean mo5565m() {
        HashSet<C0953d> hashSet = this.f5121a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean mo5566n() {
        return this.f5123c;
    }

    /* renamed from: o */
    public boolean mo5567o() {
        return this.f5126f != null;
    }

    /* renamed from: p */
    public boolean mo5568p(C0953d c0953d) {
        boolean z = false;
        if (c0953d == null) {
            return false;
        }
        EnumC0955b mo5563k = c0953d.mo5563k();
        EnumC0955b enumC0955b = this.f5125e;
        if (mo5563k == enumC0955b) {
            return enumC0955b != EnumC0955b.BASELINE || (c0953d.mo5560h().mo5621X() && mo5560h().mo5621X());
        }
        switch (C0954a.f5130a[enumC0955b.ordinal()]) {
            case 1:
                return (mo5563k == EnumC0955b.BASELINE || mo5563k == EnumC0955b.CENTER_X || mo5563k == EnumC0955b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z2 = mo5563k == EnumC0955b.LEFT || mo5563k == EnumC0955b.RIGHT;
                if (!(c0953d.mo5560h() instanceof C0962h)) {
                    return z2;
                }
                if (z2 || mo5563k == EnumC0955b.CENTER_X) {
                    z = true;
                }
                return z;
            case 4:
            case 5:
                boolean z3 = mo5563k == EnumC0955b.TOP || mo5563k == EnumC0955b.BOTTOM;
                if (!(c0953d.mo5560h() instanceof C0962h)) {
                    return z3;
                }
                if (z3 || mo5563k == EnumC0955b.CENTER_Y) {
                    z = true;
                }
                return z;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f5125e.name());
        }
    }

    /* renamed from: q */
    public void mo5569q() {
        HashSet<C0953d> hashSet;
        C0953d c0953d = this.f5126f;
        if (c0953d != null && (hashSet = c0953d.f5121a) != null) {
            hashSet.remove(this);
            if (this.f5126f.f5121a.size() == 0) {
                this.f5126f.f5121a = null;
            }
        }
        this.f5121a = null;
        this.f5126f = null;
        this.f5127g = 0;
        this.f5128h = -1;
        this.f5123c = false;
        this.f5122b = 0;
    }

    /* renamed from: r */
    public void mo5570r() {
        this.f5123c = false;
        this.f5122b = 0;
    }

    /* renamed from: s */
    public void mo5571s(C0937c c0937c) {
        C0947i c0947i = this.f5129i;
        if (c0947i == null) {
            this.f5129i = new C0947i(C0947i.EnumC0948a.UNRESTRICTED, null);
        } else {
            c0947i.mo5530d();
        }
    }

    /* renamed from: t */
    public void mo5572t(int i) {
        this.f5122b = i;
        this.f5123c = true;
    }

    public String toString() {
        return this.f5124d.mo5660u() + ":" + this.f5125e.toString();
    }

    /* renamed from: u */
    public void mo5574u(int i) {
        if (mo5567o()) {
            this.f5128h = i;
        }
    }
}
