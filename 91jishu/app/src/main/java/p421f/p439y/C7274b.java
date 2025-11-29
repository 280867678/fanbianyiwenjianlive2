package p421f.p439y;

import java.util.Random;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.y.b */
/* loaded from: classes2.dex */
public final class C7274b extends AbstractC7273a {

    /* renamed from: c */
    private final C7275a f29206c = new C7275a();

    /* renamed from: f.y.b$a */
    /* loaded from: classes2.dex */
    public static final class C7275a extends ThreadLocal<Random> {
        C7275a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p421f.p439y.AbstractC7273a
    /* renamed from: f */
    public Random mo1821f() {
        Random random = this.f29206c.get();
        C7261l.m1864d(random, "implStorage.get()");
        return random;
    }
}
