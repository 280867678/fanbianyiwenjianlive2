package p063c.p118i.p187c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.i.c.u */
/* loaded from: classes.dex */
public abstract class EnumC2786u extends Enum<EnumC2786u> {
    private static final /* synthetic */ EnumC2786u[] $VALUES;
    public static final EnumC2786u DEFAULT;
    public static final EnumC2786u STRING;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.i.c.u$a */
    /* loaded from: classes.dex */
    static class C2787a extends EnumC2786u {
        C2787a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p187c.EnumC2786u
        public AbstractC2777l serialize(Long l) {
            return new C2782q(l);
        }
    }

    static {
        C2787a c2787a = new C2787a("DEFAULT", 0);
        DEFAULT = c2787a;
        EnumC2786u enumC2786u = new EnumC2786u("STRING", 1) { // from class: c.i.c.u.b
            @Override // p063c.p118i.p187c.EnumC2786u
            public AbstractC2777l serialize(Long l) {
                return new C2782q(String.valueOf(l));
            }
        };
        STRING = enumC2786u;
        $VALUES = new EnumC2786u[]{c2787a, enumC2786u};
    }

    private EnumC2786u(String str, int i) {
    }

    /* synthetic */ EnumC2786u(String str, int i, C2787a c2787a) {
        this(str, i);
    }

    public static EnumC2786u valueOf(String str) {
        return (EnumC2786u) Enum.valueOf(EnumC2786u.class, str);
    }

    public static EnumC2786u[] values() {
        return (EnumC2786u[]) $VALUES.clone();
    }

    public abstract AbstractC2777l serialize(Long l);
}
