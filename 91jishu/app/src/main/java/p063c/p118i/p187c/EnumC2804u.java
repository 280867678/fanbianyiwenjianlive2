package p063c.p118i.p187c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.i.c.u */
/* loaded from: classes.dex */
public abstract class EnumC2804u extends Enum<EnumC2804u> {
    private static final /* synthetic */ EnumC2804u[] $VALUES;
    public static final EnumC2804u DEFAULT;
    public static final EnumC2804u STRING;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.i.c.u$a */
    /* loaded from: classes.dex */
    static class C2805a extends EnumC2804u {
        C2805a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p187c.EnumC2804u
        public AbstractC2795l serialize(Long l) {
            return new C2800q(l);
        }
    }

    static {
        C2805a c2805a = new C2805a("DEFAULT", 0);
        DEFAULT = c2805a;
        EnumC2804u enumC2804u = new EnumC2804u("STRING", 1) { // from class: c.i.c.u.b
            @Override // p063c.p118i.p187c.EnumC2804u
            public AbstractC2795l serialize(Long l) {
                return new C2800q(String.valueOf(l));
            }
        };
        STRING = enumC2804u;
        $VALUES = new EnumC2804u[]{c2805a, enumC2804u};
    }

    private EnumC2804u(String str, int i) {
    }

    /* synthetic */ EnumC2804u(String str, int i, C2805a c2805a) {
        this(str, i);
    }

    public static EnumC2804u valueOf(String str) {
        return (EnumC2804u) Enum.valueOf(EnumC2804u.class, str);
    }

    public static EnumC2804u[] values() {
        return (EnumC2804u[]) $VALUES.clone();
    }

    public abstract AbstractC2795l serialize(Long l);
}
