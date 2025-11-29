package tencent.p465o7;

/* JADX WARN: Init of enum b can be incorrect */
/* JADX WARN: Init of enum i can be incorrect */
/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.d8 */
/* loaded from: classes.dex */
public enum EnumC3720d8 {
    VOID(Void.class, Void.class, null),
    INT(r1, Integer.class, 0),
    LONG(Long.TYPE, Long.class, 0L),
    FLOAT(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.TYPE, Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.TYPE, Boolean.class, Boolean.FALSE),
    STRING(String.class, String.class, ""),
    BYTE_STRING(AbstractC4018x6.class, AbstractC4018x6.class, AbstractC4018x6.f16140a),
    ENUM(r1, Integer.class, null),
    MESSAGE(Object.class, Object.class, null);
    
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        Class cls = Integer.TYPE;
    }

    EnumC3720d8(Class cls, Class cls2, Object obj) {
        this.zzl = cls;
        this.zzm = cls2;
        this.zzn = obj;
    }

    /* renamed from: a */
    public final Class m6299a() {
        return this.zzm;
    }
}
