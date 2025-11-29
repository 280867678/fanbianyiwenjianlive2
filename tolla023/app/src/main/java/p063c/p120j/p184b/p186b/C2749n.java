package p063c.p120j.p184b.p186b;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.b.n */
/* loaded from: classes.dex */
final class C2749n {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17228a(int i, double d) {
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max > ((int) (d * highestOneBit))) {
            int i2 = highestOneBit << 1;
            if (i2 <= 0) {
                return 1073741824;
            }
            return i2;
        }
        return highestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17227b(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m17226c(@NullableDecl Object obj) {
        return m17227b(obj == null ? 0 : obj.hashCode());
    }
}
