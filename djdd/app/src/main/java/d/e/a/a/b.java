package d.e.a.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: MessageID.java */
/* loaded from: classes.dex */
public abstract class b extends Enum<b> {
    public static final b OBSERVER_ID_RESERVE = new a("OBSERVER_ID_RESERVE", 0);
    public static final b OBSERVER_PLAYER = new b("OBSERVER_PLAYER", 1) { // from class: d.e.a.a.b.b
        @Override // d.e.a.a.b
        public Class<? extends d.e.a.a.a> a() {
            return d.e.a.c.b.class;
        }
    };
    public static final b OBSERVER_DOWNLOAD = new b("OBSERVER_DOWNLOAD", 2) { // from class: d.e.a.a.b.c
        @Override // d.e.a.a.b
        public Class<? extends d.e.a.a.a> a() {
            return d.e.a.c.a.class;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ b[] f7761a = {OBSERVER_ID_RESERVE, OBSERVER_PLAYER, OBSERVER_DOWNLOAD};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: MessageID.java */
    /* loaded from: classes.dex */
    static class a extends b {
        a(String str, int i2) {
            super(str, i2, null);
        }

        @Override // d.e.a.a.b
        public Class<? extends d.e.a.a.a> a() {
            return null;
        }
    }

    private b(String str, int i2) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f7761a.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Class<? extends d.e.a.a.a> a();

    /* synthetic */ b(String str, int i2, a aVar) {
        this(str, i2);
    }
}
