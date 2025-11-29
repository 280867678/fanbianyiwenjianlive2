package d.l.c;

/* loaded from: classes.dex */
public final class f4 {

    /* renamed from: a  reason: collision with root package name */
    static final int f10203a = a(1, 3);

    /* renamed from: b  reason: collision with root package name */
    static final int f10204b = a(1, 4);

    /* renamed from: c  reason: collision with root package name */
    static final int f10205c = a(2, 0);

    /* renamed from: d  reason: collision with root package name */
    static final int f10206d = a(3, 2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i2) {
        return i2 & 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i2, int i3) {
        return (i2 << 3) | i3;
    }

    public static int b(int i2) {
        return i2 >>> 3;
    }
}
