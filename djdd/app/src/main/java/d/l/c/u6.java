package d.l.c;

/* loaded from: classes.dex */
public enum u6 {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);
    

    /* renamed from: c  reason: collision with root package name */
    private final int f10914c;

    u6(int i2) {
        this.f10914c = i2;
    }

    public static u6 a(int i2) {
        if (i2 == 1) {
            return MISC_CONFIG;
        }
        if (i2 != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    public int a() {
        return this.f10914c;
    }
}
