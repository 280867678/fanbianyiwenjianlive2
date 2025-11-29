package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0963c;
import p006b.p021e.p024b.C0973i;
import p006b.p021e.p024b.p025k.p026n.C1006i;
import p006b.p021e.p024b.p025k.p026n.C1014o;

/* renamed from: b.e.b.k.d */
/* loaded from: classes.dex */
public class C0979d {

    /* renamed from: b */
    private int f5113b;

    /* renamed from: c */
    private boolean f5114c;

    /* renamed from: d */
    public final C0982e f5115d;

    /* renamed from: e */
    public final EnumC0981b f5116e;

    /* renamed from: f */
    public C0979d f5117f;

    /* renamed from: i */
    C0973i f5120i;

    /* renamed from: a */
    private HashSet<C0979d> f5112a = null;

    /* renamed from: g */
    public int f5118g = 0;

    /* renamed from: h */
    int f5119h = -1;

    /* renamed from: b.e.b.k.d$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0980a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5121a;

        static {
            int[] iArr = new int[EnumC0981b.values().length];
            f5121a = iArr;
            try {
                iArr[EnumC0981b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5121a[EnumC0981b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5121a[EnumC0981b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5121a[EnumC0981b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5121a[EnumC0981b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5121a[EnumC0981b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5121a[EnumC0981b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5121a[EnumC0981b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5121a[EnumC0981b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b.e.b.k.d$b */
    /* loaded from: classes.dex */
    public enum EnumC0981b {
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

    public C0979d(C0982e c0982e, EnumC0981b enumC0981b) {
        this.f5115d = c0982e;
        this.f5116e = enumC0981b;
    }

    /* renamed from: a */
    public boolean m23401a(C0979d c0979d, int i) {
        return m23400b(c0979d, i, -1, false);
    }

    /* renamed from: b */
    public boolean m23400b(C0979d c0979d, int i, int i2, boolean z) {
        if (c0979d == null) {
            m23385q();
            return true;
        } else if (!z && !m23386p(c0979d)) {
            return false;
        } else {
            this.f5117f = c0979d;
            if (c0979d.f5112a == null) {
                c0979d.f5112a = new HashSet<>();
            }
            HashSet<C0979d> hashSet = this.f5117f.f5112a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            if (i > 0) {
                this.f5118g = i;
            } else {
                this.f5118g = 0;
            }
            this.f5119h = i2;
            return true;
        }
    }

    /* renamed from: c */
    public void m23399c(int i, ArrayList<C1014o> arrayList, C1014o c1014o) {
        HashSet<C0979d> hashSet = this.f5112a;
        if (hashSet != null) {
            Iterator<C0979d> it = hashSet.iterator();
            while (it.hasNext()) {
                C1006i.m23110a(it.next().f5115d, i, arrayList, c1014o);
            }
        }
    }

    /* renamed from: d */
    public HashSet<C0979d> m23398d() {
        return this.f5112a;
    }

    /* renamed from: e */
    public int m23397e() {
        if (!this.f5114c) {
            return 0;
        }
        return this.f5113b;
    }

    /* renamed from: f */
    public int m23396f() {
        C0979d c0979d;
        if (this.f5115d.m23342T() == 8) {
            return 0;
        }
        return (this.f5119h <= -1 || (c0979d = this.f5117f) == null || c0979d.f5115d.m23342T() != 8) ? this.f5118g : this.f5119h;
    }

    /* renamed from: g */
    public final C0979d m23395g() {
        switch (C0980a.f5121a[this.f5116e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f5115d.f5147M;
            case 3:
                return this.f5115d.f5143K;
            case 4:
                return this.f5115d.f5149N;
            case 5:
                return this.f5115d.f5145L;
            default:
                throw new AssertionError(this.f5116e.name());
        }
    }

    /* renamed from: h */
    public C0982e m23394h() {
        return this.f5115d;
    }

    /* renamed from: i */
    public C0973i m23393i() {
        return this.f5120i;
    }

    /* renamed from: j */
    public C0979d m23392j() {
        return this.f5117f;
    }

    /* renamed from: k */
    public EnumC0981b m23391k() {
        return this.f5116e;
    }

    /* renamed from: l */
    public boolean m23390l() {
        HashSet<C0979d> hashSet = this.f5112a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C0979d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m23395g().m23387o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m23389m() {
        HashSet<C0979d> hashSet = this.f5112a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean m23388n() {
        return this.f5114c;
    }

    /* renamed from: o */
    public boolean m23387o() {
        return this.f5117f != null;
    }

    /* renamed from: p */
    public boolean m23386p(C0979d c0979d) {
        boolean z = false;
        if (c0979d == null) {
            return false;
        }
        EnumC0981b m23391k = c0979d.m23391k();
        EnumC0981b enumC0981b = this.f5116e;
        if (m23391k == enumC0981b) {
            return enumC0981b != EnumC0981b.BASELINE || (c0979d.m23394h().m23334X() && m23394h().m23334X());
        }
        switch (C0980a.f5121a[enumC0981b.ordinal()]) {
            case 1:
                return (m23391k == EnumC0981b.BASELINE || m23391k == EnumC0981b.CENTER_X || m23391k == EnumC0981b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z2 = m23391k == EnumC0981b.LEFT || m23391k == EnumC0981b.RIGHT;
                if (!(c0979d.m23394h() instanceof C0988h)) {
                    return z2;
                }
                if (z2 || m23391k == EnumC0981b.CENTER_X) {
                    z = true;
                }
                return z;
            case 4:
            case 5:
                boolean z3 = m23391k == EnumC0981b.TOP || m23391k == EnumC0981b.BOTTOM;
                if (!(c0979d.m23394h() instanceof C0988h)) {
                    return z3;
                }
                if (z3 || m23391k == EnumC0981b.CENTER_Y) {
                    z = true;
                }
                return z;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f5116e.name());
        }
    }

    /* renamed from: q */
    public void m23385q() {
        HashSet<C0979d> hashSet;
        C0979d c0979d = this.f5117f;
        if (c0979d != null && (hashSet = c0979d.f5112a) != null) {
            hashSet.remove(this);
            if (this.f5117f.f5112a.size() == 0) {
                this.f5117f.f5112a = null;
            }
        }
        this.f5112a = null;
        this.f5117f = null;
        this.f5118g = 0;
        this.f5119h = -1;
        this.f5114c = false;
        this.f5113b = 0;
    }

    /* renamed from: r */
    public void m23384r() {
        this.f5114c = false;
        this.f5113b = 0;
    }

    /* renamed from: s */
    public void m23383s(C0963c c0963c) {
        C0973i c0973i = this.f5120i;
        if (c0973i == null) {
            this.f5120i = new C0973i(C0973i.EnumC0974a.UNRESTRICTED, null);
        } else {
            c0973i.m23437d();
        }
    }

    /* renamed from: t */
    public void m23382t(int i) {
        this.f5113b = i;
        this.f5114c = true;
    }

    public String toString() {
        return this.f5115d.m23297u() + ":" + this.f5116e.toString();
    }

    /* renamed from: u */
    public void m23381u(int i) {
        if (m23387o()) {
            this.f5119h = i;
        }
    }
}
