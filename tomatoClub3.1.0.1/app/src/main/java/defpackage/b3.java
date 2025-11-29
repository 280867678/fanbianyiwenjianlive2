package defpackage;

/* compiled from: MeanCalculator.java */
/* renamed from: b3  reason: default package */
/* loaded from: classes.dex */
public class b3 {
    private float a;
    private int b;

    public void a(float f) {
        this.a += f;
        this.b++;
        int i = this.b;
        if (i == Integer.MAX_VALUE) {
            this.a /= 2.0f;
            this.b = i / 2;
        }
    }
}
