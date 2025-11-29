package p426f.p444y;

import java.util.Random;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.y.b */
/* loaded from: classes2.dex */
public final class C7617b extends AbstractC7616a {

    /* renamed from: c */
    private final C7618a f29965c = new C7618a();

    /* renamed from: f.y.b$a */
    /* loaded from: classes2.dex */
    public static final class C7618a extends ThreadLocal<Random> {
        C7618a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p426f.p444y.AbstractC7616a
    /* renamed from: f */
    public Random mo1938f() {
        Random random = this.f29965c.get();
        C7603l.m1981d(random, "implStorage.get()");
        return random;
    }
}
