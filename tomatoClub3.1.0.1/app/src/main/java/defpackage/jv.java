package defpackage;

/* compiled from: Duration.java */
/* renamed from: jv  reason: default package */
/* loaded from: classes2.dex */
public class jv implements Cloneable {
    private long a;
    private float b = 1.0f;
    public long c;

    public jv(long j) {
        this.a = j;
        this.c = j;
    }

    public void a(long j) {
        this.a = j;
        this.c = ((float) this.a) * this.b;
    }

    public void a(float f) {
        if (this.b != f) {
            this.b = f;
            this.c = ((float) this.a) * f;
        }
    }
}
