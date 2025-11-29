package p509g.p510f;

/* renamed from: g.f.w */
/* loaded from: classes2.dex */
public class Maps extends MapsJVM {
    /* renamed from: a */
    public static final int m397a(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return i + (i / 3);
        }
        return Integer.MAX_VALUE;
    }
}
