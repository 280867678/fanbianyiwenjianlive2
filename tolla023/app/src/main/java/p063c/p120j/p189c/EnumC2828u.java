package p063c.p120j.p189c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.j.c.u */
/* loaded from: classes.dex */
public abstract class EnumC2828u extends Enum<EnumC2828u> {
    private static final /* synthetic */ EnumC2828u[] $VALUES;
    public static final EnumC2828u DEFAULT;
    public static final EnumC2828u STRING;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.j.c.u$a */
    /* loaded from: classes.dex */
    static class C2829a extends EnumC2828u {
        C2829a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p120j.p189c.EnumC2828u
        public AbstractC2819l serialize(Long l) {
            return new C2824q(l);
        }
    }

    static {
        C2829a c2829a = new C2829a("DEFAULT", 0);
        DEFAULT = c2829a;
        EnumC2828u enumC2828u = new EnumC2828u("STRING", 1) { // from class: c.j.c.u.b
            @Override // p063c.p120j.p189c.EnumC2828u
            public AbstractC2819l serialize(Long l) {
                return new C2824q(String.valueOf(l));
            }
        };
        STRING = enumC2828u;
        $VALUES = new EnumC2828u[]{c2829a, enumC2828u};
    }

    private EnumC2828u(String str, int i) {
    }

    /* synthetic */ EnumC2828u(String str, int i, C2829a c2829a) {
        this(str, i);
    }

    public static EnumC2828u valueOf(String str) {
        return (EnumC2828u) Enum.valueOf(EnumC2828u.class, str);
    }

    public static EnumC2828u[] values() {
        return (EnumC2828u[]) $VALUES.clone();
    }

    public abstract AbstractC2819l serialize(Long l);
}
