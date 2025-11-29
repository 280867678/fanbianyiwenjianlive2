package d.b.a.q.p.z;

/* compiled from: IntegerArrayAdapter.java */
/* loaded from: classes.dex */
public final class i implements a<int[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6768a = "IntegerArrayPool";

    @Override // d.b.a.q.p.z.a
    public int a() {
        return 4;
    }

    @Override // d.b.a.q.p.z.a
    public String r() {
        return f6768a;
    }

    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // d.b.a.q.p.z.a
    public int[] newArray(int i2) {
        return new int[i2];
    }
}
