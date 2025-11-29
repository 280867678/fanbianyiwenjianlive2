package i.b.a.p;

import i.b.a.e;
import i.b.a.l;
import i.b.a.o;

/* compiled from: AbstractSubscriberInfo.java */
/* loaded from: classes.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Class f12669a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<? extends c> f12670b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f12671c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Class cls, Class<? extends c> cls2, boolean z) {
        this.f12669a = cls;
        this.f12670b = cls2;
        this.f12671c = z;
    }

    protected l a(String str, Class<?> cls) {
        return a(str, cls, o.POSTING, 0, false);
    }

    @Override // i.b.a.p.c
    public c b() {
        Class<? extends c> cls = this.f12670b;
        if (cls == null) {
            return null;
        }
        try {
            return (c) cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // i.b.a.p.c
    public boolean c() {
        return this.f12671c;
    }

    @Override // i.b.a.p.c
    public Class d() {
        return this.f12669a;
    }

    protected l a(String str, Class<?> cls, o oVar) {
        return a(str, cls, oVar, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public l a(String str, Class<?> cls, o oVar, int i2, boolean z) {
        try {
            return new l(this.f12669a.getDeclaredMethod(str, cls), cls, oVar, i2, z);
        } catch (NoSuchMethodException e2) {
            throw new e("Could not find subscriber method in " + this.f12669a + ". Maybe a missing ProGuard rule?", e2);
        }
    }
}
