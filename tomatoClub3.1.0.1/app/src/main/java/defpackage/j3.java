package defpackage;

/* compiled from: NumericWheelAdapter.java */
/* renamed from: j3  reason: default package */
/* loaded from: classes.dex */
public class j3 implements b4 {
    private int a;
    private int b;

    public j3(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.b4
    public int a() {
        return (this.b - this.a) + 1;
    }

    @Override // defpackage.b4
    public Object getItem(int i) {
        if (i < 0 || i >= a()) {
            return 0;
        }
        return Integer.valueOf(this.a + i);
    }
}
