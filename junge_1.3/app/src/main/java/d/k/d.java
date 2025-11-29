package d.k;

/* loaded from: classes.dex */
public class d {
    public static final a a(int i, int i2) {
        return new a(i, i2, -1);
    }

    public static final a b(a aVar, int i) {
        d.j.b.d.d(aVar, "$this$step");
        boolean z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        d.j.b.d.d(valueOf, "step");
        if (z) {
            int i2 = aVar.f2910b;
            int i3 = aVar.f2911c;
            if (aVar.f2912d <= 0) {
                i = -i;
            }
            return new a(i2, i3, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    public static final c c(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new c(i, i2 - 1);
        }
        c cVar = c.f2918f;
        return c.f2917e;
    }
}
