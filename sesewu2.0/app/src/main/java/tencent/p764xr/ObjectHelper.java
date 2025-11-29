package tencent.p764xr;

/* renamed from: tencent.xr.b */
/* loaded from: classes.dex */
public final class ObjectHelper {
    /* renamed from: a */
    public static int m1188a(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
