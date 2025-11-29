package defpackage;

/* compiled from: DoubleUtils.java */
/* renamed from: kh  reason: default package */
/* loaded from: classes.dex */
public class kh {
    private static long a;

    public static boolean a() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - a < 800) {
            return true;
        }
        a = currentTimeMillis;
        return false;
    }
}
