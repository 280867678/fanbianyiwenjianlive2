package defpackage;

/* renamed from: g7  reason: default package */
/* loaded from: classes.dex */
public class g7 implements Cloneable {
    private final m7 a;
    private final k7 b;

    public g7(k7 k7Var, m7 m7Var) {
        this.a = m7Var;
        this.b = k7Var;
    }

    public g7(m7 m7Var) {
        this(null, m7Var);
    }

    public byte[] a() {
        k7 k7Var = this.b;
        return k7Var != null ? k7Var.a() : this.a.g;
    }

    /* renamed from: b */
    public g7 clone() {
        k7 k7Var = this.b;
        return new g7(k7Var == null ? null : k7Var.clone(), this.a.clone());
    }
}
