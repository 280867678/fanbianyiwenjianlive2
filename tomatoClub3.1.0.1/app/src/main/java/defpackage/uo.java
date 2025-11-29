package defpackage;

import android.text.SpannableStringBuilder;

/* compiled from: Line.java */
/* renamed from: uo  reason: default package */
/* loaded from: classes2.dex */
public class uo {
    private uo a;
    private uo b;
    private uo c;
    private uo d;
    private String e;
    private CharSequence f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;

    public uo(String str) {
        this.e = str;
        this.h = 1;
        this.g = 0;
    }

    private void t() {
        uo uoVar = this.d;
        if (uoVar != null) {
            uoVar.t();
        }
        uo uoVar2 = this.a;
        if (uoVar2 != null) {
            uoVar2.b = null;
        }
        this.a = null;
        uo uoVar3 = this.b;
        if (uoVar3 != null) {
            uoVar3.a = null;
        }
        this.b = null;
    }

    private void u() {
        uo uoVar = this.d;
        if (uoVar != null) {
            uoVar.u();
        }
        uo uoVar2 = this.a;
        if (uoVar2 != null) {
            uoVar2.b = this.b;
        }
        uo uoVar3 = this.b;
        if (uoVar3 != null) {
            uoVar3.a = this.a;
        }
        this.b = null;
        this.a = null;
    }

    public void a(CharSequence charSequence) {
        this.f = charSequence;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(int i) {
        this.k = i;
    }

    public void d(int i) {
        this.j = i;
    }

    public uo e() {
        return this;
    }

    public void e(int i) {
        this.g = i;
    }

    public int f() {
        return this.i;
    }

    public int g() {
        return this.h;
    }

    public int h() {
        return this.k;
    }

    public int i() {
        return this.j;
    }

    public String j() {
        return this.e;
    }

    public CharSequence k() {
        return this.f;
    }

    public int l() {
        return this.g;
    }

    public uo m() {
        return this.b;
    }

    public uo n() {
        return this.c;
    }

    public uo o() {
        return this.a;
    }

    public void p() {
        if (this.c == null) {
            u();
        } else {
            t();
        }
    }

    public uo q() {
        uo uoVar = this.b;
        if (uoVar != null) {
            uoVar.p();
        }
        return this;
    }

    public uo r() {
        uo uoVar = this.a;
        if (uoVar != null) {
            uoVar.p();
        }
        return this;
    }

    public void s() {
        if (this.c != null) {
            t();
            this.c.d = null;
        }
        this.c = null;
    }

    public String toString() {
        return this.e;
    }

    public void a(int i) {
        this.i = i;
    }

    public void b(int i) {
        this.h = i;
    }

    public uo c() {
        return this.d;
    }

    public uo d() {
        uo uoVar = this.c;
        uo d = uoVar != null ? uoVar.d() : null;
        uo uoVar2 = new uo(this);
        if (d == null) {
            uoVar2.b = this.b;
            uo uoVar3 = this.b;
            if (uoVar3 != null) {
                uoVar3.a = uoVar2;
            }
            uoVar2.a = this;
            this.b = uoVar2;
        } else {
            d.b(uoVar2);
        }
        return uoVar2;
    }

    public uo a(uo uoVar) {
        c(uoVar);
        return uoVar;
    }

    public void b(uo uoVar) {
        uo uoVar2 = this.d;
        if (uoVar2 != null) {
            uoVar2.c = null;
        }
        this.d = uoVar;
        uo uoVar3 = uoVar.c;
        if (uoVar3 != null) {
            uoVar3.d = null;
        }
        uoVar.c = this;
        a();
        b();
    }

    public uo c(uo uoVar) {
        if (uoVar == null) {
            this.b = null;
        } else {
            uo uoVar2 = uoVar.b;
            if (uoVar2 != null) {
                uoVar2.a = null;
            }
            uoVar.b = this.b;
            uo uoVar3 = this.b;
            if (uoVar3 != null) {
                uoVar3.a = uoVar;
            }
            uo uoVar4 = uoVar.a;
            if (uoVar4 != null) {
                uoVar4.b = null;
            }
            uoVar.a = this;
            this.b = uoVar;
            uo uoVar5 = this.d;
            if (uoVar5 != null) {
                uoVar5.c(uoVar.d);
            }
        }
        return uoVar;
    }

    public void a() {
        uo uoVar = this.d;
        if (uoVar != null && this.b != null) {
            uo uoVar2 = uoVar.b;
            if (uoVar2 != null) {
                uoVar2.a = null;
            }
            this.d.b = this.b.d;
            uo uoVar3 = this.b.d;
            if (uoVar3 != null) {
                uo uoVar4 = uoVar3.a;
                if (uoVar4 != null) {
                    uoVar4.b = null;
                }
                this.b.d.a = this.d;
            }
            this.d.a();
        }
    }

    private uo(uo uoVar) {
        this.e = uoVar.e;
        this.h = uoVar.h;
        this.i = uoVar.i;
        CharSequence charSequence = uoVar.f;
        if (charSequence != null) {
            this.f = new SpannableStringBuilder(charSequence);
        }
        this.g = uoVar.g;
    }

    public void b() {
        uo uoVar = this.d;
        if (uoVar != null && this.a != null) {
            uo uoVar2 = uoVar.a;
            if (uoVar2 != null) {
                uoVar2.b = null;
            }
            this.d.a = this.a.d;
            uo uoVar3 = this.a.d;
            if (uoVar3 != null) {
                uo uoVar4 = uoVar3.b;
                if (uoVar4 != null) {
                    uoVar4.a = null;
                }
                this.a.d.b = this.d;
            }
            this.d.b();
        }
    }

    public uo a(String str) {
        uo uoVar = new uo(str);
        b(uoVar);
        return uoVar;
    }
}
