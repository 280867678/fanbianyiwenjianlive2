package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.Cache;
import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.p013a.ConstraintAnchor;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;

/* renamed from: android.support.constraint.a.a.f */
/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: R */
    public static float f307R = 0.5f;

    /* renamed from: P */
    protected int f323P;

    /* renamed from: Q */
    protected int f324Q;

    /* renamed from: S */
    float f325S;

    /* renamed from: T */
    float f326T;

    /* renamed from: U */
    boolean f327U;

    /* renamed from: V */
    boolean f328V;

    /* renamed from: ab */
    boolean f335ab;

    /* renamed from: ac */
    boolean f336ac;

    /* renamed from: ao */
    private int f348ao;

    /* renamed from: ap */
    private int f349ap;

    /* renamed from: aq */
    private Object f350aq;

    /* renamed from: c */
    ResolutionDimension f356c;

    /* renamed from: d */
    ResolutionDimension f357d;

    /* renamed from: n */
    boolean f367n;

    /* renamed from: o */
    boolean f368o;

    /* renamed from: a */
    public int f333a = -1;

    /* renamed from: b */
    public int f355b = -1;

    /* renamed from: e */
    int f358e = 0;

    /* renamed from: f */
    int f359f = 0;

    /* renamed from: g */
    int[] f360g = new int[2];

    /* renamed from: h */
    int f361h = 0;

    /* renamed from: i */
    int f362i = 0;

    /* renamed from: j */
    float f363j = 1.0f;

    /* renamed from: k */
    int f364k = 0;

    /* renamed from: l */
    int f365l = 0;

    /* renamed from: m */
    float f366m = 1.0f;

    /* renamed from: p */
    int f369p = -1;

    /* renamed from: q */
    float f370q = 1.0f;

    /* renamed from: r */
    ConstraintWidgetGroup f371r = null;

    /* renamed from: ai */
    private int[] f342ai = {Filter.MAX, Filter.MAX};

    /* renamed from: aj */
    private float f343aj = 0.0f;

    /* renamed from: s */
    ConstraintAnchor f372s = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.LEFT);

    /* renamed from: t */
    ConstraintAnchor f373t = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.TOP);

    /* renamed from: u */
    ConstraintAnchor f374u = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.RIGHT);

    /* renamed from: v */
    ConstraintAnchor f375v = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.BOTTOM);

    /* renamed from: w */
    ConstraintAnchor f376w = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.BASELINE);

    /* renamed from: x */
    ConstraintAnchor f377x = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.CENTER_X);

    /* renamed from: y */
    ConstraintAnchor f378y = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.CENTER_Y);

    /* renamed from: z */
    ConstraintAnchor f379z = new ConstraintAnchor(this, ConstraintAnchor.EnumC0048c.CENTER);

    /* renamed from: A */
    protected ConstraintAnchor[] f308A = {this.f372s, this.f374u, this.f373t, this.f375v, this.f376w, this.f379z};

    /* renamed from: B */
    protected ArrayList<ConstraintAnchor> f309B = new ArrayList<>();

    /* renamed from: C */
    protected EnumC0050a[] f310C = {EnumC0050a.FIXED, EnumC0050a.FIXED};

    /* renamed from: D */
    ConstraintWidget f311D = null;

    /* renamed from: E */
    int f312E = 0;

    /* renamed from: F */
    int f313F = 0;

    /* renamed from: G */
    protected float f314G = 0.0f;

    /* renamed from: H */
    protected int f315H = -1;

    /* renamed from: I */
    protected int f316I = 0;

    /* renamed from: J */
    protected int f317J = 0;

    /* renamed from: K */
    int f318K = 0;

    /* renamed from: L */
    int f319L = 0;

    /* renamed from: ak */
    private int f344ak = 0;

    /* renamed from: al */
    private int f345al = 0;

    /* renamed from: am */
    private int f346am = 0;

    /* renamed from: an */
    private int f347an = 0;

    /* renamed from: M */
    protected int f320M = 0;

    /* renamed from: N */
    protected int f321N = 0;

    /* renamed from: O */
    int f322O = 0;

    /* renamed from: ar */
    private int f351ar = 0;

    /* renamed from: as */
    private int f352as = 0;

    /* renamed from: at */
    private String f353at = null;

    /* renamed from: au */
    private String f354au = null;

    /* renamed from: W */
    boolean f329W = false;

    /* renamed from: X */
    boolean f330X = false;

    /* renamed from: Y */
    boolean f331Y = false;

    /* renamed from: Z */
    int f332Z = 0;

    /* renamed from: aa */
    int f334aa = 0;

    /* renamed from: ad */
    float[] f337ad = {-1.0f, -1.0f};

    /* renamed from: ae */
    protected ConstraintWidget[] f338ae = {null, null};

    /* renamed from: af */
    protected ConstraintWidget[] f339af = {null, null};

    /* renamed from: ag */
    ConstraintWidget f340ag = null;

    /* renamed from: ah */
    ConstraintWidget f341ah = null;

    /* compiled from: ConstraintWidget.java */
    /* renamed from: android.support.constraint.a.a.f$a */
    /* loaded from: classes.dex */
    public enum EnumC0050a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: c */
    public void mo26036c() {
    }

    /* renamed from: c */
    public void m26034c(int i) {
        this.f342ai[0] = i;
    }

    /* renamed from: d */
    public void m26029d(int i) {
        this.f342ai[1] = i;
    }

    /* renamed from: d */
    public boolean m26031d() {
        return this.f358e == 0 && this.f314G == 0.0f && this.f361h == 0 && this.f362i == 0 && this.f310C[0] == EnumC0050a.MATCH_CONSTRAINT;
    }

    /* renamed from: e */
    public boolean m26027e() {
        return this.f359f == 0 && this.f314G == 0.0f && this.f364k == 0 && this.f365l == 0 && this.f310C[1] == EnumC0050a.MATCH_CONSTRAINT;
    }

    /* renamed from: f */
    public void mo25913f() {
        this.f372s.m26067i();
        this.f373t.m26067i();
        this.f374u.m26067i();
        this.f375v.m26067i();
        this.f376w.m26067i();
        this.f377x.m26067i();
        this.f378y.m26067i();
        this.f379z.m26067i();
        this.f311D = null;
        this.f343aj = 0.0f;
        this.f312E = 0;
        this.f313F = 0;
        this.f314G = 0.0f;
        this.f315H = -1;
        this.f316I = 0;
        this.f317J = 0;
        this.f344ak = 0;
        this.f345al = 0;
        this.f346am = 0;
        this.f347an = 0;
        this.f320M = 0;
        this.f321N = 0;
        this.f322O = 0;
        this.f323P = 0;
        this.f324Q = 0;
        this.f348ao = 0;
        this.f349ap = 0;
        float f = f307R;
        this.f325S = f;
        this.f326T = f;
        this.f310C[0] = EnumC0050a.FIXED;
        this.f310C[1] = EnumC0050a.FIXED;
        this.f350aq = null;
        this.f351ar = 0;
        this.f352as = 0;
        this.f354au = null;
        this.f327U = false;
        this.f328V = false;
        this.f332Z = 0;
        this.f334aa = 0;
        this.f335ab = false;
        this.f336ac = false;
        float[] fArr = this.f337ad;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f333a = -1;
        this.f355b = -1;
        int[] iArr = this.f342ai;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f358e = 0;
        this.f359f = 0;
        this.f363j = 1.0f;
        this.f366m = 1.0f;
        this.f362i = Filter.MAX;
        this.f365l = Filter.MAX;
        this.f361h = 0;
        this.f364k = 0;
        this.f369p = -1;
        this.f370q = 1.0f;
        ResolutionDimension nVar = this.f356c;
        if (nVar != null) {
            nVar.mo25929b();
        }
        ResolutionDimension nVar2 = this.f357d;
        if (nVar2 != null) {
            nVar2.mo25929b();
        }
        this.f371r = null;
        this.f329W = false;
        this.f330X = false;
        this.f331Y = false;
    }

    /* renamed from: b */
    public void mo26043b() {
        for (int i = 0; i < 6; i++) {
            this.f308A[i].m26079a().mo25929b();
        }
    }

    /* renamed from: g */
    public void m26023g() {
        for (int i = 0; i < 6; i++) {
            this.f308A[i].m26079a().m25935c();
        }
    }

    /* renamed from: b */
    public void mo25956b(int i) {
        Optimizer.m25949a(i, this);
    }

    /* renamed from: h */
    public boolean m26021h() {
        return this.f372s.m26079a().f448i == 1 && this.f374u.m26079a().f448i == 1 && this.f373t.m26079a().f448i == 1 && this.f375v.m26079a().f448i == 1;
    }

    /* renamed from: i */
    public ResolutionDimension m26019i() {
        if (this.f356c == null) {
            this.f356c = new ResolutionDimension();
        }
        return this.f356c;
    }

    /* renamed from: j */
    public ResolutionDimension m26017j() {
        if (this.f357d == null) {
            this.f357d = new ResolutionDimension();
        }
        return this.f357d;
    }

    public ConstraintWidget() {
        float f = f307R;
        this.f325S = f;
        this.f326T = f;
        m26058J();
    }

    /* renamed from: a */
    public void mo25917a(Cache cVar) {
        this.f372s.m26075a(cVar);
        this.f373t.m26075a(cVar);
        this.f374u.m26075a(cVar);
        this.f375v.m26075a(cVar);
        this.f376w.m26075a(cVar);
        this.f379z.m26075a(cVar);
        this.f377x.m26075a(cVar);
        this.f378y.m26075a(cVar);
    }

    /* renamed from: J */
    private void m26058J() {
        this.f309B.add(this.f372s);
        this.f309B.add(this.f373t);
        this.f309B.add(this.f374u);
        this.f309B.add(this.f375v);
        this.f309B.add(this.f377x);
        this.f309B.add(this.f378y);
        this.f309B.add(this.f379z);
        this.f309B.add(this.f376w);
    }

    /* renamed from: k */
    public ConstraintWidget m26015k() {
        return this.f311D;
    }

    /* renamed from: a */
    public void m26049a(ConstraintWidget fVar) {
        this.f311D = fVar;
    }

    /* renamed from: b */
    public void m26037b(boolean z) {
        this.f367n = z;
    }

    /* renamed from: c */
    public void m26032c(boolean z) {
        this.f368o = z;
    }

    /* renamed from: a */
    public void m26048a(ConstraintWidget fVar, float f, int i) {
        m26051a(ConstraintAnchor.EnumC0048c.CENTER, fVar, ConstraintAnchor.EnumC0048c.CENTER, i, 0);
        this.f343aj = f;
    }

    /* renamed from: e */
    public void m26026e(int i) {
        this.f352as = i;
    }

    /* renamed from: l */
    public int m26013l() {
        return this.f352as;
    }

    /* renamed from: m */
    public String m26011m() {
        return this.f353at;
    }

    /* renamed from: a */
    public void m26045a(String str) {
        this.f353at = str;
    }

    /* renamed from: b */
    public void m26039b(LinearSystem eVar) {
        eVar.m25876a(this.f372s);
        eVar.m25876a(this.f373t);
        eVar.m25876a(this.f374u);
        eVar.m25876a(this.f375v);
        if (this.f322O > 0) {
            eVar.m25876a(this.f376w);
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.f354au != null) {
            str = "type: " + this.f354au + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f353at != null) {
            str2 = "id: " + this.f353at + " ";
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f316I);
        sb.append(", ");
        sb.append(this.f317J);
        sb.append(") - (");
        sb.append(this.f312E);
        sb.append(" x ");
        sb.append(this.f313F);
        sb.append(") wrap: (");
        sb.append(this.f348ao);
        sb.append(" x ");
        sb.append(this.f349ap);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: n */
    public int m26009n() {
        return this.f316I;
    }

    /* renamed from: o */
    public int m26007o() {
        return this.f317J;
    }

    /* renamed from: p */
    public int m26005p() {
        if (this.f352as == 8) {
            return 0;
        }
        return this.f312E;
    }

    /* renamed from: q */
    public int m26003q() {
        return this.f348ao;
    }

    /* renamed from: r */
    public int m26001r() {
        if (this.f352as == 8) {
            return 0;
        }
        return this.f313F;
    }

    /* renamed from: s */
    public int m25999s() {
        return this.f349ap;
    }

    /* renamed from: f */
    public int m26024f(int i) {
        if (i == 0) {
            return m26005p();
        }
        if (i == 1) {
            return m26001r();
        }
        return 0;
    }

    /* renamed from: t */
    public int m25997t() {
        return this.f344ak + this.f320M;
    }

    /* renamed from: u */
    public int m25995u() {
        return this.f345al + this.f321N;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public int m25994v() {
        return this.f316I + this.f320M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public int m25993w() {
        return this.f317J + this.f321N;
    }

    /* renamed from: x */
    public int m25992x() {
        return m26009n() + this.f312E;
    }

    /* renamed from: y */
    public int m25991y() {
        return m26007o() + this.f313F;
    }

    /* renamed from: g */
    public float m26022g(int i) {
        if (i == 0) {
            return this.f325S;
        }
        if (i == 1) {
            return this.f326T;
        }
        return -1.0f;
    }

    /* renamed from: z */
    public boolean m25990z() {
        return this.f322O > 0;
    }

    /* renamed from: A */
    public int m26065A() {
        return this.f322O;
    }

    /* renamed from: B */
    public Object m26064B() {
        return this.f350aq;
    }

    /* renamed from: C */
    public ArrayList<ConstraintAnchor> mo25962C() {
        return this.f309B;
    }

    /* renamed from: h */
    public void m26020h(int i) {
        this.f316I = i;
    }

    /* renamed from: i */
    public void m26018i(int i) {
        this.f317J = i;
    }

    /* renamed from: a */
    public void m26055a(int i, int i2) {
        this.f316I = i;
        this.f317J = i2;
    }

    /* renamed from: b */
    public void mo25916b(int i, int i2) {
        this.f320M = i;
        this.f321N = i2;
    }

    /* renamed from: D */
    public void mo25921D() {
        int i = this.f316I;
        int i2 = this.f317J;
        this.f344ak = i;
        this.f345al = i2;
        this.f346am = (this.f312E + i) - i;
        this.f347an = (this.f313F + i2) - i2;
    }

    /* renamed from: j */
    public void m26016j(int i) {
        this.f312E = i;
        int i2 = this.f312E;
        int i3 = this.f323P;
        if (i2 < i3) {
            this.f312E = i3;
        }
    }

    /* renamed from: k */
    public void m26014k(int i) {
        this.f313F = i;
        int i2 = this.f313F;
        int i3 = this.f324Q;
        if (i2 < i3) {
            this.f313F = i3;
        }
    }

    /* renamed from: a */
    public void m26053a(int i, int i2, int i3, float f) {
        this.f358e = i;
        this.f361h = i2;
        this.f362i = i3;
        this.f363j = f;
        if (f < 1.0f && this.f358e == 0) {
            this.f358e = 2;
        }
    }

    /* renamed from: b */
    public void m26041b(int i, int i2, int i3, float f) {
        this.f359f = i;
        this.f364k = i2;
        this.f365l = i3;
        this.f366m = f;
        if (f < 1.0f && this.f359f == 0) {
            this.f359f = 2;
        }
    }

    /* renamed from: b */
    public void m26038b(String str) {
        float f;
        if (str == null || str.length() == 0) {
            this.f314G = 0.0f;
            return;
        }
        int i = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i2 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase("W")) {
                i = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i = 1;
            }
            i2 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i2);
            if (substring2.length() > 0) {
                try {
                    f = Float.parseFloat(substring2);
                } catch (NumberFormatException unused) {
                }
            }
            f = 0.0f;
        } else {
            String substring3 = str.substring(i2, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                try {
                    float parseFloat = Float.parseFloat(substring3);
                    float parseFloat2 = Float.parseFloat(substring4);
                    if (parseFloat <= 0.0f || parseFloat2 <= 0.0f) {
                        f = 0.0f;
                    } else if (i == 1) {
                        f = Math.abs(parseFloat2 / parseFloat);
                    } else {
                        f = Math.abs(parseFloat / parseFloat2);
                    }
                } catch (NumberFormatException unused2) {
                }
            }
            f = 0.0f;
        }
        if (f > 0.0f) {
            this.f314G = f;
            this.f315H = i;
        }
    }

    /* renamed from: a */
    public void m26057a(float f) {
        this.f325S = f;
    }

    /* renamed from: b */
    public void m26042b(float f) {
        this.f326T = f;
    }

    /* renamed from: l */
    public void m26012l(int i) {
        if (i < 0) {
            this.f323P = 0;
        } else {
            this.f323P = i;
        }
    }

    /* renamed from: m */
    public void m26010m(int i) {
        if (i < 0) {
            this.f324Q = 0;
        } else {
            this.f324Q = i;
        }
    }

    /* renamed from: n */
    public void m26008n(int i) {
        this.f348ao = i;
    }

    /* renamed from: o */
    public void m26006o(int i) {
        this.f349ap = i;
    }

    /* renamed from: a */
    public void m26052a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f316I = i;
        this.f317J = i2;
        if (this.f352as == 8) {
            this.f312E = 0;
            this.f313F = 0;
            return;
        }
        if (this.f310C[0] != EnumC0050a.FIXED || i7 >= (i5 = this.f312E)) {
            i5 = i7;
        }
        if (this.f310C[1] != EnumC0050a.FIXED || i8 >= (i6 = this.f313F)) {
            i6 = i8;
        }
        this.f312E = i5;
        this.f313F = i6;
        int i9 = this.f313F;
        int i10 = this.f324Q;
        if (i9 < i10) {
            this.f313F = i10;
        }
        int i11 = this.f312E;
        int i12 = this.f323P;
        if (i11 < i12) {
            this.f312E = i12;
        }
        this.f330X = true;
    }

    /* renamed from: a */
    public void m26054a(int i, int i2, int i3) {
        if (i3 == 0) {
            m26033c(i, i2);
        } else if (i3 == 1) {
            m26028d(i, i2);
        }
        this.f330X = true;
    }

    /* renamed from: c */
    public void m26033c(int i, int i2) {
        this.f316I = i;
        this.f312E = i2 - i;
        int i3 = this.f312E;
        int i4 = this.f323P;
        if (i3 < i4) {
            this.f312E = i4;
        }
    }

    /* renamed from: d */
    public void m26028d(int i, int i2) {
        this.f317J = i;
        this.f313F = i2 - i;
        int i3 = this.f313F;
        int i4 = this.f324Q;
        if (i3 < i4) {
            this.f313F = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public int m26004p(int i) {
        if (i == 0) {
            return this.f318K;
        }
        if (i == 1) {
            return this.f319L;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26025e(int i, int i2) {
        if (i2 == 0) {
            this.f318K = i;
        } else if (i2 == 1) {
            this.f319L = i;
        }
    }

    /* renamed from: q */
    public void m26002q(int i) {
        this.f322O = i;
    }

    /* renamed from: a */
    public void m26046a(Object obj) {
        this.f350aq = obj;
    }

    /* renamed from: c */
    public void m26035c(float f) {
        this.f337ad[0] = f;
    }

    /* renamed from: d */
    public void m26030d(float f) {
        this.f337ad[1] = f;
    }

    /* renamed from: r */
    public void m26000r(int i) {
        this.f332Z = i;
    }

    /* renamed from: s */
    public void m25998s(int i) {
        this.f334aa = i;
    }

    /* renamed from: a */
    public boolean mo25960a() {
        return this.f352as != 8;
    }

    /* renamed from: a */
    public void m26051a(ConstraintAnchor.EnumC0048c cVar, ConstraintWidget fVar, ConstraintAnchor.EnumC0048c cVar2, int i, int i2) {
        mo25958a(cVar).m26077a(fVar.mo25958a(cVar2), i, i2, ConstraintAnchor.EnumC0047b.STRONG, 0, true);
    }

    /* renamed from: E */
    public void m26063E() {
        ConstraintWidget k = m26015k();
        if (k == null || !(k instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m26015k()).m25981S()) {
            int size = this.f309B.size();
            for (int i = 0; i < size; i++) {
                this.f309B.get(i).m26067i();
            }
        }
    }

    /* renamed from: a */
    public ConstraintAnchor mo25958a(ConstraintAnchor.EnumC0048c cVar) {
        switch (cVar) {
            case LEFT:
                return this.f372s;
            case TOP:
                return this.f373t;
            case RIGHT:
                return this.f374u;
            case BOTTOM:
                return this.f375v;
            case BASELINE:
                return this.f376w;
            case CENTER:
                return this.f379z;
            case CENTER_X:
                return this.f377x;
            case CENTER_Y:
                return this.f378y;
            case NONE:
                return null;
            default:
                throw new AssertionError(cVar.name());
        }
    }

    /* renamed from: F */
    public EnumC0050a m26062F() {
        return this.f310C[0];
    }

    /* renamed from: G */
    public EnumC0050a m26061G() {
        return this.f310C[1];
    }

    /* renamed from: t */
    public EnumC0050a m25996t(int i) {
        if (i == 0) {
            return m26062F();
        }
        if (i == 1) {
            return m26061G();
        }
        return null;
    }

    /* renamed from: a */
    public void m26050a(EnumC0050a aVar) {
        this.f310C[0] = aVar;
        if (aVar == EnumC0050a.WRAP_CONTENT) {
            m26016j(this.f348ao);
        }
    }

    /* renamed from: b */
    public void m26040b(EnumC0050a aVar) {
        this.f310C[1] = aVar;
        if (aVar == EnumC0050a.WRAP_CONTENT) {
            m26014k(this.f349ap);
        }
    }

    /* renamed from: H */
    public boolean m26060H() {
        if (this.f372s.f281c == null || this.f372s.f281c.f281c != this.f372s) {
            return this.f374u.f281c != null && this.f374u.f281c.f281c == this.f374u;
        }
        return true;
    }

    /* renamed from: I */
    public boolean m26059I() {
        if (this.f373t.f281c == null || this.f373t.f281c.f281c != this.f373t) {
            return this.f375v.f281c != null && this.f375v.f281c.f281c == this.f375v;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m26056a(int i) {
        int i2 = i * 2;
        if (this.f308A[i2].f281c != null) {
            ConstraintAnchor eVar = this.f308A[i2].f281c.f281c;
            ConstraintAnchor[] eVarArr = this.f308A;
            if (eVar != eVarArr[i2]) {
                int i3 = i2 + 1;
                if (eVarArr[i3].f281c != null && this.f308A[i3].f281c.f281c == this.f308A[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c5, code lost:
        if (r1 == (-1)) goto L_0x01c9;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo25957a(android.support.constraint.p012a.LinearSystem r39) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.p013a.ConstraintWidget.mo25957a(android.support.constraint.a.e):void");
    }

    /* renamed from: a */
    public void m26044a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f369p == -1) {
            if (z3 && !z4) {
                this.f369p = 0;
            } else if (!z3 && z4) {
                this.f369p = 1;
                if (this.f315H == -1) {
                    this.f370q = 1.0f / this.f370q;
                }
            }
        }
        if (this.f369p == 0 && (!this.f373t.m26066j() || !this.f375v.m26066j())) {
            this.f369p = 1;
        } else if (this.f369p == 1 && (!this.f372s.m26066j() || !this.f374u.m26066j())) {
            this.f369p = 0;
        }
        if (this.f369p == -1 && (!this.f373t.m26066j() || !this.f375v.m26066j() || !this.f372s.m26066j() || !this.f374u.m26066j())) {
            if (this.f373t.m26066j() && this.f375v.m26066j()) {
                this.f369p = 0;
            } else if (this.f372s.m26066j() && this.f374u.m26066j()) {
                this.f370q = 1.0f / this.f370q;
                this.f369p = 1;
            }
        }
        if (this.f369p == -1) {
            if (z && !z2) {
                this.f369p = 0;
            } else if (!z && z2) {
                this.f370q = 1.0f / this.f370q;
                this.f369p = 1;
            }
        }
        if (this.f369p == -1) {
            if (this.f361h > 0 && this.f364k == 0) {
                this.f369p = 0;
            } else if (this.f361h == 0 && this.f364k > 0) {
                this.f370q = 1.0f / this.f370q;
                this.f369p = 1;
            }
        }
        if (this.f369p == -1 && z && z2) {
            this.f370q = 1.0f / this.f370q;
            this.f369p = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0368 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m26047a(android.support.constraint.p012a.LinearSystem r29, boolean r30, android.support.constraint.p012a.SolverVariable r31, android.support.constraint.p012a.SolverVariable r32, android.support.constraint.p012a.p013a.ConstraintWidget.EnumC0050a r33, boolean r34, android.support.constraint.p012a.p013a.ConstraintAnchor r35, android.support.constraint.p012a.p013a.ConstraintAnchor r36, int r37, int r38, int r39, int r40, float r41, boolean r42, boolean r43, int r44, int r45, int r46, float r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.p013a.ConstraintWidget.m26047a(android.support.constraint.a.e, boolean, android.support.constraint.a.h, android.support.constraint.a.h, android.support.constraint.a.a.f$a, boolean, android.support.constraint.a.a.e, android.support.constraint.a.a.e, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    /* renamed from: c */
    public void mo25955c(LinearSystem eVar) {
        int b = eVar.m25870b(this.f372s);
        int b2 = eVar.m25870b(this.f373t);
        int b3 = eVar.m25870b(this.f374u);
        int b4 = eVar.m25870b(this.f375v);
        int i = b4 - b2;
        if (b3 - b < 0 || i < 0 || b == Integer.MIN_VALUE || b == Integer.MAX_VALUE || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE) {
            b4 = 0;
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        m26052a(b, b2, b3, b4);
    }
}
