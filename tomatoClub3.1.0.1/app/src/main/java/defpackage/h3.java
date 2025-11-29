package defpackage;

/* compiled from: ScaleXY.java */
/* renamed from: h3  reason: default package */
/* loaded from: classes.dex */
public class h3 {
    private final float a;
    private final float b;

    public h3(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public float a() {
        return this.a;
    }

    public float b() {
        return this.b;
    }

    public String toString() {
        return a() + "x" + b();
    }

    public h3() {
        this(1.0f, 1.0f);
    }
}
