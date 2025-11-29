package tencent.p468oa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: tencent.oa.x */
/* loaded from: classes.dex */
public abstract class LongSerializationPolicy extends Enum<LongSerializationPolicy> {

    /* renamed from: a */
    public static final LongSerializationPolicy f16364a;

    /* renamed from: b */
    public static final LongSerializationPolicy f16365b;

    /* renamed from: c */
    public static final /* synthetic */ LongSerializationPolicy[] f16366c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: LongSerializationPolicy.java */
    /* renamed from: tencent.oa.x$a */
    /* loaded from: classes.dex */
    public final class C4100a extends LongSerializationPolicy {
        public C4100a(String str, int i) {
            super(str, i, null);
        }
    }

    static {
        C4100a aVar = new C4100a("DEFAULT", 0);
        f16364a = aVar;
        LongSerializationPolicy bVar = new LongSerializationPolicy("STRING", 1) { // from class: tencent.oa.x.b
        };
        f16365b = bVar;
        f16366c = new LongSerializationPolicy[]{aVar, bVar};
    }

    public LongSerializationPolicy(String str, int i, C4100a aVar) {
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) f16366c.clone();
    }
}
