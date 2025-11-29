package defpackage;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import com.zzhoujay.markdown.style.b;
import defpackage.wo;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: TagHandlerImpl.java */
/* renamed from: cp  reason: default package */
/* loaded from: classes2.dex */
public class cp implements bp {
    private xo a;
    private wo.a b;
    private static final Matcher e = Pattern.compile("^\\s*=+\\s*$").matcher("");
    private static final Matcher f = Pattern.compile("^\\s*-+\\s*$").matcher("");
    private static final Matcher g = Pattern.compile("^\\s*#{1,6}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher h = Pattern.compile("^\\s*#\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher i = Pattern.compile("^\\s*#{2}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher j = Pattern.compile("^\\s*#{3}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher k = Pattern.compile("^\\s*#{4}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher l = Pattern.compile("^\\s*#{5}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher m = Pattern.compile("^\\s*#{6}\\s*([^#]*)(\\s*#)?").matcher("");
    private static final Matcher n = Pattern.compile("^\\s{0,3}>\\s(.*)").matcher("");
    private static final Matcher o = Pattern.compile("^\\s*[*+-]\\s+(.*)").matcher("");
    private static final Matcher p = Pattern.compile("^\\s*\\d+\\.\\s+(.*)").matcher("");

    /* renamed from: q  reason: collision with root package name */
    private static final Matcher f267q = Pattern.compile("[^*_]*(([*_])([^*_].*?)\\2)").matcher("");
    private static final Matcher r = Pattern.compile("[^*_]*(([*_])\\2([^*_].*?)\\2\\2)").matcher("");
    private static final Matcher s = Pattern.compile("[^*_]*(([*_])\\2\\2([^*_].*?)\\2\\2\\2)").matcher("");
    private static final Matcher t = Pattern.compile("[^~]*((~{2,4})([^~].*?)\\2)").matcher("");
    private static final Matcher u = Pattern.compile("[^`]*((`+)([^`].*?)\\2)").matcher("");
    private static final Matcher v = Pattern.compile(".*?(\\[\\s*(.*?)\\s*]\\(\\s*(\\S*?)(\\s+(['\"])(.*?)\\5)?\\s*?\\))").matcher("");
    private static final Matcher w = Pattern.compile(".*?(!\\[\\s*(.*?)\\s*]\\(\\s*(\\S*?)(\\s+(['\"])(.*?)\\5)?\\s*?\\))").matcher("");
    private static final Matcher x = Pattern.compile(".*?(\\[\\s*(.*?)\\s*]\\s*\\[\\s*(.*?)\\s*])").matcher("");
    private static final Matcher y = Pattern.compile("^\\s*\\[\\s*(.*?)\\s*]:\\s*(\\S+?)(\\s+(['\"])(.*?)\\4)?\\s*$").matcher("");
    private static final Matcher z = Pattern.compile(".*?(!\\[\\s*(.*?)\\s*]\\s*\\[\\s*(.*?)\\s*])").matcher("");
    private static final Matcher A = Pattern.compile("^\\s*!\\[\\s*(.*?)\\s*]:\\s*(\\S+?)(\\s+(['\"])(.*?)\\4)?\\s*$").matcher("");
    private static final Matcher B = Pattern.compile(".*?(<(\\S+@\\S+\\.\\S+)>).*?").matcher("");
    private static final Matcher C = Pattern.compile("((https|http|ftp|rtsp|mms)?://)[^\\s]+").matcher("");
    private static final Matcher D = Pattern.compile("(.*?) {2} *$").matcher("");
    private static final Matcher E = Pattern.compile("^( {4}|\\t)(.*)").matcher("");
    private static final Matcher F = Pattern.compile("^\\s*```").matcher("");
    private static final Matcher G = Pattern.compile("^\\s*$").matcher("");
    private static final Matcher H = Pattern.compile("^\\s*([-*]\\s*){3,}$").matcher("");
    private static final SparseArray<Matcher> I = new SparseArray<>();
    private HashMap<String, Pair<String, String>> d = new HashMap<>();
    private HashMap<String, Pair<String, String>> c = new HashMap<>();

    static {
        Pattern.compile("\\S*(\\s+)\\S+").matcher("");
        I.put(1, E);
        I.put(2, F);
        I.put(3, h);
        I.put(4, i);
        I.put(24, j);
        I.put(5, k);
        I.put(6, l);
        I.put(7, m);
        I.put(23, g);
        I.put(8, n);
        I.put(9, o);
        I.put(10, p);
        I.put(11, r);
        I.put(12, f267q);
        I.put(13, s);
        I.put(14, B);
        I.put(15, C);
        I.put(16, t);
        I.put(17, v);
        I.put(18, x);
        I.put(19, y);
        I.put(20, w);
        I.put(21, z);
        I.put(22, A);
        I.put(25, G);
        I.put(26, D);
        I.put(27, H);
        I.put(28, e);
        I.put(29, f);
        I.put(30, u);
    }

    public cp(xo xoVar) {
        this.a = xoVar;
    }

    private boolean a(uo uoVar, int i2) {
        CharSequence charSequence;
        SpannableStringBuilder spannableStringBuilder;
        Matcher a = a(10, (CharSequence) uoVar.j());
        boolean z2 = false;
        if (!a.find()) {
            return false;
        }
        uoVar.e(3);
        uo uoVar2 = new uo(a.group(1));
        uoVar.a(0);
        uo n2 = uoVar.n();
        vo queue = this.b.getQueue();
        uo o2 = uoVar.o();
        if (queue.b().l() == 1) {
            z2 = true;
        }
        if (z2) {
            uoVar.d(1);
            uoVar.c(3);
        }
        if (o2 != null && (o2.l() == 3 || o2.l() == 2)) {
            if (i2 > 0) {
                uoVar.a(i2);
            } else {
                String replaceAll = uoVar.j().substring(a.start(), a.start(1) - 2).replaceAll("\\t", "    ");
                if (replaceAll.length() > (o2.f() * 2) + 1) {
                    uoVar.a(o2.f() + 1);
                } else {
                    uoVar.a(replaceAll.length() / 2);
                }
            }
        }
        if (o2 != null && o2.l() == 3 && o2.f() == uoVar.f()) {
            uoVar.b(o2.g() + 1);
        } else {
            uoVar.b(1);
        }
        if (z2) {
            uoVar.a(" ");
        } else {
            uoVar.a(this.a.a(" ", uoVar.f(), uoVar.g()));
        }
        if (a(9, uoVar2)) {
            int f2 = uoVar.f() + 1;
            uoVar2.s();
            if (n2 != null) {
                uo d = n2.d();
                d.b(uoVar2);
                queue.d();
                b(uoVar2, f2);
                if (z2) {
                    while (d.n() != null) {
                        d = d.n();
                    }
                    d.a(this.a.b(uoVar2.k(), a(8, d, 1) - 1, uoVar2.f()));
                } else {
                    while (d != null && d.l() == 1) {
                        d.a(this.a.g(uoVar2.k()));
                        d = d.n();
                    }
                }
            } else {
                uoVar.c(uoVar2);
                queue.d();
                b(queue.b(), f2);
            }
            return true;
        } else if (a(10, uoVar2)) {
            int f3 = uoVar.f() + 1;
            uoVar2.s();
            if (n2 != null) {
                uo d2 = n2.d();
                d2.b(uoVar2);
                queue.d();
                a(uoVar2, f3);
                if (z2) {
                    while (d2.n() != null) {
                        d2 = d2.n();
                    }
                    d2.a(this.a.a(uoVar2.k(), a(8, d2, 1) - 1, uoVar2.f(), uoVar2.g()));
                } else {
                    while (d2 != null && d2.l() == 1) {
                        d2.a(this.a.g(uoVar2.k()));
                        d2 = d2.n();
                    }
                }
            } else {
                uoVar.c(uoVar2);
                queue.d();
                a(queue.b(), f3);
            }
            return true;
        } else {
            if (f(uoVar2)) {
                charSequence = uoVar2.k();
            } else {
                charSequence = uoVar2.j();
            }
            if (charSequence instanceof SpannableStringBuilder) {
                spannableStringBuilder = (SpannableStringBuilder) charSequence;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(charSequence);
            }
            uoVar.a(spannableStringBuilder);
            b(uoVar);
            if (!z2) {
                uoVar.a(this.a.a(uoVar.k(), uoVar.f(), uoVar.g()));
            }
            return true;
        }
    }

    private boolean b(uo uoVar, int i2) {
        CharSequence charSequence;
        SpannableStringBuilder spannableStringBuilder;
        Matcher a = a(9, (CharSequence) uoVar.j());
        boolean z2 = false;
        if (!a.find()) {
            return false;
        }
        uoVar.e(2);
        uo a2 = uoVar.a(a.group(1));
        uoVar.a(0);
        uo n2 = uoVar.n();
        vo queue = this.b.getQueue();
        uo o2 = uoVar.o();
        if (queue.b().l() == 1) {
            z2 = true;
        }
        if (z2) {
            uoVar.d(1);
            uoVar.c(2);
        }
        if (o2 != null && (o2.l() == 3 || o2.l() == 2)) {
            if (i2 > 0) {
                uoVar.a(i2);
            } else {
                String replaceAll = uoVar.j().substring(a.start(), a.start(1) - 2).replaceAll("\\t", "    ");
                if (replaceAll.length() > (o2.f() * 2) + 1) {
                    uoVar.a(o2.f() + 1);
                } else {
                    uoVar.a(replaceAll.length() / 2);
                }
            }
        }
        if (z2) {
            uoVar.a(" ");
        } else {
            uoVar.a(this.a.a(" ", uoVar.f()));
        }
        if (a(9, a2)) {
            int f2 = uoVar.f() + 1;
            a2.s();
            if (n2 != null) {
                uo d = n2.d();
                d.b(a2);
                queue.d();
                b(a2, f2);
                if (z2) {
                    while (d.n() != null) {
                        d = d.n();
                    }
                    d.a(this.a.b(a2.k(), a(8, d, 1) - 1, a2.f()));
                } else {
                    while (d != null && d.l() == 1) {
                        d.a(this.a.g(a2.k()));
                        d = d.n();
                    }
                }
            } else {
                uoVar.c(a2);
                queue.d();
                b(queue.b(), f2);
            }
            return true;
        } else if (a(10, a2)) {
            int f3 = uoVar.f() + 1;
            a2.s();
            if (n2 != null) {
                uo d2 = n2.d();
                d2.b(a2);
                queue.d();
                a(a2, f3);
                if (z2) {
                    while (d2.n() != null) {
                        d2 = d2.n();
                    }
                    d2.a(this.a.a(a2.k(), a(8, d2, 1) - 1, a2.f(), a2.g()));
                } else {
                    while (d2 != null && d2.l() == 1) {
                        d2.a(this.a.g(a2.k()));
                        d2 = d2.n();
                    }
                }
            } else {
                uoVar.c(a2);
                queue.d();
                a(queue.b(), f3);
            }
            return true;
        } else {
            if (f(a2)) {
                charSequence = a2.k();
            } else {
                charSequence = a2.j();
            }
            if (charSequence instanceof SpannableStringBuilder) {
                spannableStringBuilder = (SpannableStringBuilder) charSequence;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(charSequence);
            }
            uoVar.a(spannableStringBuilder);
            b(uoVar);
            if (!z2) {
                uoVar.a(this.a.a(uoVar.k(), uoVar.f()));
            }
            return true;
        }
    }

    @Override // defpackage.bp
    public boolean c(uo uoVar) {
        return a(uoVar, 0);
    }

    @Override // defpackage.bp
    public boolean d(uo uoVar) {
        vo queue = this.b.getQueue();
        uoVar.e();
        Matcher a = a(8, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(1);
        uo a2 = uoVar.a(a.group(1));
        uoVar.a();
        uoVar.b();
        uo f2 = queue.f();
        if (uoVar.n() == null && f2 != null && f2.l() == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
            this.a.g(spannableStringBuilder);
            while (f2.c() != null && f2.c().l() == 1) {
                f2 = f2.c();
                this.a.g(spannableStringBuilder);
            }
            f2.d();
            queue.f().a(spannableStringBuilder);
        }
        if (!d(a2) && !e(a2) && !c(a2) && !f(a2)) {
            a2.a(SpannableStringBuilder.valueOf(a2.j()));
            b(a2);
        } else if (a2.i() == 1) {
            if (uoVar.n() != null) {
                uoVar.c(a2.h());
                uoVar.a(a2.k());
                uoVar.a(a2.f());
                uoVar.b(a2.g());
                uoVar.d(1);
            } else if (a2.h() == 2) {
                uoVar.a(this.a.b(a2.k(), a(8, uoVar, 1) - 1, a2.f()));
            } else {
                uoVar.a(this.a.a(a2.k(), a(8, uoVar, 1) - 1, a2.f(), a2.g()));
            }
            return true;
        }
        uoVar.a(this.a.g(a2.k()));
        return true;
    }

    @Override // defpackage.bp
    public boolean e(uo uoVar) {
        return b(uoVar, 0);
    }

    @Override // defpackage.bp
    public boolean f(uo uoVar) {
        return t(uoVar) || s(uoVar) || r(uoVar) || q(uoVar) || p(uoVar) || o(uoVar);
    }

    @Override // defpackage.bp
    public boolean g(uo uoVar) {
        uoVar.e();
        if (!a(27, (CharSequence) uoVar.j()).matches()) {
            return false;
        }
        uoVar.e(12);
        uoVar.a(this.a.a());
        return true;
    }

    @Override // defpackage.bp
    public boolean h(uo uoVar) {
        boolean z2;
        if (a(2, uoVar)) {
            vo queue = this.b.getQueue();
            vo a = queue.a();
            while (true) {
                if (a.e() == null) {
                    z2 = false;
                    break;
                } else if (a(2, a.e())) {
                    a.d();
                    b(a);
                    a(queue);
                    z2 = true;
                    break;
                } else {
                    a.d();
                }
            }
            if (z2) {
                StringBuilder sb = new StringBuilder();
                queue.d();
                queue.i();
                while (queue.b() != a.b()) {
                    sb.append(queue.b().j());
                    sb.append('\n');
                    queue.d();
                    queue.i();
                }
                a(a);
                a.b().e(10);
                a.b().a(this.a.a(sb.toString()));
                return true;
            }
        }
        return false;
    }

    public boolean i(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(15, spannableStringBuilder);
        boolean z2 = false;
        while (a.find()) {
            String group = a.group();
            spannableStringBuilder.delete(a.start(), a.end());
            spannableStringBuilder.insert(a.start(), (CharSequence) this.a.b(group, group, ""));
            z2 = true;
        }
        return z2;
    }

    public boolean j(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(30, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        String group = a.group(3);
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.m(group));
        j(uoVar);
        return true;
    }

    public boolean k(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(16, spannableStringBuilder);
        while (a.find()) {
            if (!a(spannableStringBuilder, a.start(1), a.end(1))) {
                spannableStringBuilder.delete(a.start(1), a.end(1));
                spannableStringBuilder.insert(a.start(1), this.a.a((SpannableStringBuilder) spannableStringBuilder.subSequence(a.start(3), a.end(3))));
                k(uoVar);
                return true;
            }
        }
        return false;
    }

    public boolean l(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(11, spannableStringBuilder);
        while (a.find()) {
            if (!a(spannableStringBuilder, a.start(1), a.end(1))) {
                spannableStringBuilder.delete(a.start(1), a.end(1));
                spannableStringBuilder.insert(a.start(1), this.a.b((SpannableStringBuilder) spannableStringBuilder.subSequence(a.start(3), a.end(3))));
                l(uoVar);
                return true;
            }
        }
        return false;
    }

    public boolean m(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(13, spannableStringBuilder);
        while (a.find()) {
            if (!a(spannableStringBuilder, a.start(1), a.end(1))) {
                spannableStringBuilder.delete(a.start(1), a.end(1));
                spannableStringBuilder.insert(a.start(1), this.a.k((SpannableStringBuilder) spannableStringBuilder.subSequence(a.start(3), a.end(3))));
                m(uoVar);
                return true;
            }
        }
        return false;
    }

    public boolean n(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(14, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.l((SpannableStringBuilder) spannableStringBuilder.subSequence(a.start(2), a.end(2))));
        n(uoVar);
        return true;
    }

    public boolean o(uo uoVar) {
        Matcher a = a(3, (CharSequence) uoVar.j());
        if (a == null || !a.find()) {
            return false;
        }
        uoVar.e(4);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.e(uoVar.k()));
        return true;
    }

    public boolean p(uo uoVar) {
        Matcher a = a(4, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(5);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.c(uoVar.k()));
        return true;
    }

    public boolean q(uo uoVar) {
        Matcher a = a(24, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(6);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.h(uoVar.k()));
        return true;
    }

    public boolean r(uo uoVar) {
        Matcher a = a(5, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(7);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.f(uoVar.k()));
        return true;
    }

    public boolean s(uo uoVar) {
        Matcher a = a(6, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(8);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.j(uoVar.k()));
        return true;
    }

    public boolean t(uo uoVar) {
        Matcher a = a(7, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        uoVar.e(9);
        uoVar.a(SpannableStringBuilder.valueOf(a.group(1)));
        b(uoVar);
        uoVar.a(this.a.i(uoVar.k()));
        return true;
    }

    public boolean u(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(20, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        String group = a.group(2);
        String group2 = a.group(3);
        String group3 = a.group(6);
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.a(group, group2, group3));
        u(uoVar);
        return true;
    }

    public boolean v(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(21, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        String group = a.group(2);
        Pair<String, String> pair = this.d.get(a.group(3));
        if (pair == null) {
            return false;
        }
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.a(group, (String) pair.first, (String) pair.second));
        v(uoVar);
        return true;
    }

    public boolean w(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(12, spannableStringBuilder);
        while (a.find()) {
            if (!a(spannableStringBuilder, a.start(1), a.end(1))) {
                spannableStringBuilder.delete(a.start(1), a.end(1));
                spannableStringBuilder.insert(a.start(1), this.a.d((SpannableStringBuilder) spannableStringBuilder.subSequence(a.start(3), a.end(3))));
                w(uoVar);
                return true;
            }
        }
        return false;
    }

    public boolean x(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(17, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        String group = a.group(2);
        String group2 = a.group(3);
        String group3 = a.group(6);
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.b(group, group2, group3));
        x(uoVar);
        return true;
    }

    public boolean y(uo uoVar) {
        uoVar.e();
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) uoVar.k();
        Matcher a = a(18, spannableStringBuilder);
        if (!a.find()) {
            return false;
        }
        String group = a.group(2);
        Pair<String, String> pair = this.c.get(a.group(3));
        if (pair == null) {
            return false;
        }
        spannableStringBuilder.delete(a.start(1), a.end(1));
        spannableStringBuilder.insert(a.start(1), (CharSequence) this.a.b(group, (String) pair.first, (String) pair.second));
        y(uoVar);
        return true;
    }

    @Override // defpackage.bp
    public boolean b(String str) {
        Matcher a = a(19, (CharSequence) str);
        if (!a.find()) {
            return false;
        }
        this.c.put(a.group(1), new Pair<>(a.group(2), a.group(5)));
        return true;
    }

    @Override // defpackage.bp
    public boolean a(String str) {
        Matcher a = a(22, (CharSequence) str);
        if (!a.find()) {
            return false;
        }
        this.d.put(a.group(1), new Pair<>(a.group(2), a.group(5)));
        return true;
    }

    @Override // defpackage.bp
    public boolean b(uo uoVar) {
        return i(uoVar) || (y(uoVar) || (x(uoVar) || (v(uoVar) || (u(uoVar) || (n(uoVar) || (k(uoVar) || (w(uoVar) || (l(uoVar) || (m(uoVar) || j(uoVar))))))))));
    }

    @Override // defpackage.bp
    public boolean a(uo uoVar) {
        Matcher a = a(1, (CharSequence) uoVar.j());
        if (!a.find()) {
            return false;
        }
        String group = a.group(2);
        vo queue = this.b.getQueue();
        StringBuilder sb = new StringBuilder(group);
        StringBuilder sb2 = new StringBuilder();
        for (uo e2 = queue.e(); e2 != null; e2 = queue.e()) {
            CharSequence b = b(1, e2, 2);
            if (b == null) {
                if (!a(25, e2)) {
                    break;
                }
                sb2.append(' ');
                sb2.append('\n');
            } else if (sb2.length() != 0) {
                sb.append((CharSequence) sb2);
                sb.append(b);
                sb2.delete(0, sb.length());
            } else {
                sb.append('\n');
                sb.append(b);
            }
            queue.h();
        }
        uoVar.e(11);
        uoVar.a(this.a.a(sb.toString()));
        return true;
    }

    public CharSequence b(int i2, uo uoVar, int i3) {
        return a(i2, (CharSequence) uoVar.j(), i3);
    }

    private void b(vo voVar) {
        while (voVar.f() != null && a(25, voVar.f())) {
            voVar.i();
        }
    }

    @Override // defpackage.zo
    public boolean a(int i2, uo uoVar) {
        return uoVar != null && a(i2, uoVar.j());
    }

    @Override // defpackage.zo
    public boolean a(int i2, String str) {
        Matcher a;
        return (str == null || (a = a(i2, (CharSequence) str)) == null || !a.find()) ? false : true;
    }

    @Override // defpackage.zo
    public int a(int i2, uo uoVar, int i3) {
        if (uoVar == null) {
            return 0;
        }
        return a(i2, uoVar.j(), i3);
    }

    public int a(int i2, String str, int i3) {
        Matcher a;
        if (str == null || (a = a(i2, (CharSequence) str)) == null || !a.find()) {
            return 0;
        }
        return a(i2, a.group(i3), i3) + 1;
    }

    private boolean a(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        b[] bVarArr;
        for (b bVar : (b[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), b.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(bVar);
            int spanEnd = spannableStringBuilder.getSpanEnd(bVar);
            if (spanStart < i3 && spanEnd > i2) {
                return true;
            }
        }
        return false;
    }

    private Matcher a(int i2, CharSequence charSequence) {
        Matcher matcher = I.get(i2, null);
        if (matcher != null) {
            matcher.reset(charSequence);
        }
        return matcher;
    }

    @Override // defpackage.wo
    public void a(wo.a aVar) {
        this.b = aVar;
    }

    public CharSequence a(int i2, CharSequence charSequence, int i3) {
        Matcher a = a(i2, charSequence);
        if (a.find()) {
            return a.group(i3);
        }
        return null;
    }

    private void a(vo voVar) {
        while (voVar.e() != null && a(25, voVar.e())) {
            voVar.h();
        }
    }
}
