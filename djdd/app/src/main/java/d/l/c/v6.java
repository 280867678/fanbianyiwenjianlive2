package d.l.c;

/* loaded from: classes.dex */
public enum v6 {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);
    

    /* renamed from: e  reason: collision with root package name */
    private final int f10948e;

    v6(int i2) {
        this.f10948e = i2;
    }

    public static v6 a(int i2) {
        if (i2 == 1) {
            return INT;
        }
        if (i2 == 2) {
            return LONG;
        }
        if (i2 == 3) {
            return STRING;
        }
        if (i2 != 4) {
            return null;
        }
        return BOOLEAN;
    }
}
