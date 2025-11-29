package defpackage;

/* compiled from: LineQueue.java */
/* renamed from: vo  reason: default package */
/* loaded from: classes2.dex */
public class vo {
    private uo a;
    private uo b;
    private uo c;

    public vo(uo uoVar) {
        this.a = uoVar;
        this.b = uoVar;
        this.c = uoVar;
        while (this.c.m() != null) {
            this.c = this.c.m();
        }
    }

    public void a(uo uoVar) {
        this.c.a(uoVar);
        this.c = uoVar;
    }

    public uo b() {
        return this.b;
    }

    public boolean c() {
        return this.b == null || this.a == null || this.c == null;
    }

    public boolean d() {
        if (this.b.m() == null) {
            return false;
        }
        this.b = this.b.m();
        return true;
    }

    public uo e() {
        return this.b.m();
    }

    public uo f() {
        return this.b.o();
    }

    public uo g() {
        uo uoVar;
        uo uoVar2 = this.b;
        uo uoVar3 = this.c;
        if (uoVar2 == uoVar3) {
            uoVar = uoVar3.o();
        } else {
            uoVar = uoVar2.m();
            if (this.b == this.a) {
                this.a = uoVar;
            }
        }
        this.b.p();
        uo uoVar4 = this.b;
        this.b = uoVar;
        return uoVar4;
    }

    public void h() {
        this.b.q();
    }

    public void i() {
        if (this.a == this.b.o()) {
            this.a = this.b;
        }
        this.b.r();
    }

    public void j() {
        this.b = this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (uo uoVar = this.a; uoVar != null; uoVar = uoVar.m()) {
            sb.append(uoVar.toString());
            sb.append(",");
        }
        return "{" + sb.toString() + "}";
    }

    public vo a() {
        return new vo(this, this.b);
    }

    private vo(vo voVar, uo uoVar) {
        this.a = voVar.a;
        this.c = voVar.c;
        this.b = uoVar;
    }
}
