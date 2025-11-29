package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.p7 */
/* loaded from: classes.dex */
public final class C3899p7 implements AbstractC3975u8 {

    /* renamed from: a */
    public static final C3899p7 f16008a = new C3899p7();

    @Override // tencent.p465o7.AbstractC3975u8
    /* renamed from: a */
    public final AbstractC3960t8 mo5660a(Class cls) {
        if (AbstractC3974u7.class.isAssignableFrom(cls)) {
            try {
                return (AbstractC3960t8) AbstractC3974u7.m5666l(cls.asSubclass(AbstractC3974u7.class)).mo5488r(3, null, null);
            } catch (Exception e) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    @Override // tencent.p465o7.AbstractC3975u8
    /* renamed from: b */
    public final boolean mo5659b(Class cls) {
        return AbstractC3974u7.class.isAssignableFrom(cls);
    }
}
