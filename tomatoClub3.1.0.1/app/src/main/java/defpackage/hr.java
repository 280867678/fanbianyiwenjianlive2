package defpackage;

/* compiled from: RetryState.java */
/* renamed from: hr  reason: default package */
/* loaded from: classes2.dex */
public class hr {
    private final int a;
    private final dr b;
    private final gr c;

    public hr(dr drVar, gr grVar) {
        this(0, drVar, grVar);
    }

    public long a() {
        return this.b.a(this.a);
    }

    public hr b() {
        return new hr(this.b, this.c);
    }

    public hr c() {
        return new hr(this.a + 1, this.b, this.c);
    }

    public hr(int i, dr drVar, gr grVar) {
        this.a = i;
        this.b = drVar;
        this.c = grVar;
    }
}
