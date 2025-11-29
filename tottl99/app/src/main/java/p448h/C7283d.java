package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.d */
/* loaded from: classes2.dex */
public final class C7283d {

    /* renamed from: d */
    private final boolean f26501d;

    /* renamed from: e */
    private final boolean f26502e;

    /* renamed from: f */
    private final int f26503f;

    /* renamed from: g */
    private final int f26504g;

    /* renamed from: h */
    private final boolean f26505h;

    /* renamed from: i */
    private final boolean f26506i;

    /* renamed from: j */
    private final boolean f26507j;

    /* renamed from: k */
    private final int f26508k;

    /* renamed from: l */
    private final int f26509l;

    /* renamed from: m */
    private final boolean f26510m;

    /* renamed from: n */
    private final boolean f26511n;

    /* renamed from: o */
    private final boolean f26512o;

    /* renamed from: p */
    private String f26513p;

    /* renamed from: c */
    public static final C7285b f26500c = new C7285b(null);

    /* renamed from: a */
    public static final C7283d f26498a = new C7284a().mo25217d().mo25215a();

    /* renamed from: b */
    public static final C7283d f26499b = new C7284a().mo25218e().mo25216c(SubsamplingScaleImageView.TILE_SIZE_AUTO, TimeUnit.SECONDS).mo25215a();

    /* renamed from: h.d$a */
    /* loaded from: classes2.dex */
    public static final class C7284a {

        /* renamed from: a */
        private boolean f26514a;

        /* renamed from: b */
        private boolean f26515b;

        /* renamed from: c */
        private int f26516c = -1;

        /* renamed from: d */
        private int f26517d = -1;

        /* renamed from: e */
        private int f26518e = -1;

        /* renamed from: f */
        private boolean f26519f;

        /* renamed from: g */
        private boolean f26520g;

        /* renamed from: h */
        private boolean f26521h;

        /* renamed from: b */
        private final int m30852b(long j) {
            return j > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO) ? SubsamplingScaleImageView.TILE_SIZE_AUTO : (int) j;
        }

        /* renamed from: a */
        public final C7283d mo25215a() {
            return new C7283d(this.f26514a, this.f26515b, this.f26516c, -1, false, false, false, this.f26517d, this.f26518e, this.f26519f, this.f26520g, this.f26521h, null, null);
        }

        /* renamed from: c */
        public final C7284a mo25216c(int i, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "timeUnit");
            if (i >= 0) {
                this.f26517d = m30852b(timeUnit.toSeconds(i));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i).toString());
        }

        /* renamed from: d */
        public final C7284a mo25217d() {
            this.f26514a = true;
            return this;
        }

        /* renamed from: e */
        public final C7284a mo25218e() {
            this.f26519f = true;
            return this;
        }
    }

    /* renamed from: h.d$b */
    /* loaded from: classes2.dex */
    public static final class C7285b {
        private C7285b() {
        }

        public /* synthetic */ C7285b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        private final int m30857a(String str, String str2, int i) {
            boolean m30332D;
            int length = str.length();
            while (i < length) {
                m30332D = C7096q.m30332D(str2, str.charAt(i), false, 2, null);
                if (m30332D) {
                    return i;
                }
                i++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00dd  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7283d mo25219b(C7523v c7523v) {
            boolean m30315m;
            boolean m30315m2;
            int i;
            int i2;
            CharSequence m30372r0;
            boolean z;
            int i3;
            String str;
            boolean m30315m3;
            boolean m30315m4;
            boolean m30315m5;
            boolean m30315m6;
            boolean m30315m7;
            boolean m30315m8;
            boolean m30315m9;
            boolean m30315m10;
            boolean m30315m11;
            boolean m30315m12;
            boolean m30315m13;
            boolean m30315m14;
            CharSequence m30372r02;
            int m30343O;
            C7523v c7523v2 = c7523v;
            C7234l.m30617e(c7523v2, IOptionConstant.headers);
            int size = c7523v.size();
            boolean z2 = true;
            int i4 = 0;
            boolean z3 = true;
            String str2 = null;
            boolean z4 = false;
            boolean z5 = false;
            int i5 = -1;
            int i6 = -1;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            int i7 = -1;
            int i8 = -1;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (i4 < size) {
                String mo25865c = c7523v2.mo25865c(i4);
                String mo25868f = c7523v2.mo25868f(i4);
                m30315m = C7095p.m30315m(mo25865c, "Cache-Control", z2);
                if (!m30315m) {
                    m30315m2 = C7095p.m30315m(mo25865c, "Pragma", z2);
                    if (!m30315m2) {
                        i = size;
                        i4++;
                        c7523v2 = c7523v;
                        size = i;
                    }
                } else if (str2 == null) {
                    str2 = mo25868f;
                    i2 = 0;
                    while (i2 < mo25868f.length()) {
                        int m30857a = m30857a(mo25868f, "=,;", i2);
                        String substring = mo25868f.substring(i2, m30857a);
                        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        Objects.requireNonNull(substring, "null cannot be cast to non-null type kotlin.CharSequence");
                        m30372r0 = C7096q.m30372r0(substring);
                        String obj = m30372r0.toString();
                        int i9 = size;
                        if (m30857a != mo25868f.length()) {
                            z = z3;
                            if (mo25868f.charAt(m30857a) != ',' && mo25868f.charAt(m30857a) != ';') {
                                int m30977A = C7313b.m30977A(mo25868f, m30857a + 1);
                                if (m30977A >= mo25868f.length() || mo25868f.charAt(m30977A) != '\"') {
                                    i3 = m30857a(mo25868f, ",;", m30977A);
                                    String substring2 = mo25868f.substring(m30977A, i3);
                                    C7234l.m30616d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    Objects.requireNonNull(substring2, "null cannot be cast to non-null type kotlin.CharSequence");
                                    m30372r02 = C7096q.m30372r0(substring2);
                                    str = m30372r02.toString();
                                } else {
                                    int i10 = m30977A + 1;
                                    m30343O = C7096q.m30343O(mo25868f, '\"', i10, false, 4, null);
                                    str = mo25868f.substring(i10, m30343O);
                                    C7234l.m30616d(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    i3 = m30343O + 1;
                                }
                                z2 = true;
                                m30315m3 = C7095p.m30315m("no-cache", obj, true);
                                if (!m30315m3) {
                                    z4 = true;
                                } else {
                                    m30315m4 = C7095p.m30315m("no-store", obj, true);
                                    if (m30315m4) {
                                        z5 = true;
                                    } else {
                                        m30315m5 = C7095p.m30315m("max-age", obj, true);
                                        if (m30315m5) {
                                            i5 = C7313b.m30994R(str, -1);
                                        } else {
                                            m30315m6 = C7095p.m30315m("s-maxage", obj, true);
                                            if (m30315m6) {
                                                i6 = C7313b.m30994R(str, -1);
                                            } else {
                                                m30315m7 = C7095p.m30315m("private", obj, true);
                                                if (m30315m7) {
                                                    z6 = true;
                                                } else {
                                                    m30315m8 = C7095p.m30315m("public", obj, true);
                                                    if (m30315m8) {
                                                        z7 = true;
                                                    } else {
                                                        m30315m9 = C7095p.m30315m("must-revalidate", obj, true);
                                                        if (m30315m9) {
                                                            z8 = true;
                                                        } else {
                                                            m30315m10 = C7095p.m30315m("max-stale", obj, true);
                                                            if (m30315m10) {
                                                                i7 = C7313b.m30994R(str, SubsamplingScaleImageView.TILE_SIZE_AUTO);
                                                            } else {
                                                                m30315m11 = C7095p.m30315m("min-fresh", obj, true);
                                                                if (m30315m11) {
                                                                    i8 = C7313b.m30994R(str, -1);
                                                                } else {
                                                                    m30315m12 = C7095p.m30315m("only-if-cached", obj, true);
                                                                    if (m30315m12) {
                                                                        z9 = true;
                                                                    } else {
                                                                        m30315m13 = C7095p.m30315m("no-transform", obj, true);
                                                                        if (m30315m13) {
                                                                            z10 = true;
                                                                        } else {
                                                                            m30315m14 = C7095p.m30315m("immutable", obj, true);
                                                                            if (m30315m14) {
                                                                                z11 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                                size = i9;
                                z3 = z;
                            }
                        } else {
                            z = z3;
                        }
                        i3 = m30857a + 1;
                        str = null;
                        z2 = true;
                        m30315m3 = C7095p.m30315m("no-cache", obj, true);
                        if (!m30315m3) {
                        }
                        i2 = i3;
                        size = i9;
                        z3 = z;
                    }
                    i = size;
                    i4++;
                    c7523v2 = c7523v;
                    size = i;
                }
                z3 = false;
                i2 = 0;
                while (i2 < mo25868f.length()) {
                }
                i = size;
                i4++;
                c7523v2 = c7523v;
                size = i;
            }
            return new C7283d(z4, z5, i5, i6, z6, z7, z8, i7, i8, z9, z10, z11, !z3 ? null : str2, null);
        }
    }

    private C7283d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f26501d = z;
        this.f26502e = z2;
        this.f26503f = i;
        this.f26504g = i2;
        this.f26505h = z3;
        this.f26506i = z4;
        this.f26507j = z5;
        this.f26508k = i3;
        this.f26509l = i4;
        this.f26510m = z6;
        this.f26511n = z7;
        this.f26512o = z8;
        this.f26513p = str;
    }

    public /* synthetic */ C7283d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, C7229g c7229g) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    /* renamed from: a */
    public final boolean mo25205a() {
        return this.f26505h;
    }

    /* renamed from: b */
    public final boolean mo25206b() {
        return this.f26506i;
    }

    /* renamed from: c */
    public final int mo25207c() {
        return this.f26503f;
    }

    /* renamed from: d */
    public final int mo25208d() {
        return this.f26508k;
    }

    /* renamed from: e */
    public final int mo25209e() {
        return this.f26509l;
    }

    /* renamed from: f */
    public final boolean mo25210f() {
        return this.f26507j;
    }

    /* renamed from: g */
    public final boolean mo25211g() {
        return this.f26501d;
    }

    /* renamed from: h */
    public final boolean mo25212h() {
        return this.f26502e;
    }

    /* renamed from: i */
    public final boolean mo25213i() {
        return this.f26510m;
    }

    public String toString() {
        String str = this.f26513p;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f26501d) {
                sb.append("no-cache, ");
            }
            if (this.f26502e) {
                sb.append("no-store, ");
            }
            if (this.f26503f != -1) {
                sb.append("max-age=");
                sb.append(this.f26503f);
                sb.append(", ");
            }
            if (this.f26504g != -1) {
                sb.append("s-maxage=");
                sb.append(this.f26504g);
                sb.append(", ");
            }
            if (this.f26505h) {
                sb.append("private, ");
            }
            if (this.f26506i) {
                sb.append("public, ");
            }
            if (this.f26507j) {
                sb.append("must-revalidate, ");
            }
            if (this.f26508k != -1) {
                sb.append("max-stale=");
                sb.append(this.f26508k);
                sb.append(", ");
            }
            if (this.f26509l != -1) {
                sb.append("min-fresh=");
                sb.append(this.f26509l);
                sb.append(", ");
            }
            if (this.f26510m) {
                sb.append("only-if-cached, ");
            }
            if (this.f26511n) {
                sb.append("no-transform, ");
            }
            if (this.f26512o) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                return "";
            }
            sb.delete(sb.length() - 2, sb.length());
            String sb2 = sb.toString();
            C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
            this.f26513p = sb2;
            return sb2;
        }
        return str;
    }
}
