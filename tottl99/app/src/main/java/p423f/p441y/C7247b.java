package p423f.p441y;

import java.util.Random;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.y.b */
/* loaded from: classes2.dex */
public final class C7247b extends AbstractC7246a {

    /* renamed from: c */
    private final C7248a f26357c = new C7248a();

    /* renamed from: f.y.b$a */
    /* loaded from: classes2.dex */
    public static final class C7248a extends ThreadLocal<Random> {
        C7248a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p423f.p441y.AbstractC7246a
    /* renamed from: f */
    public Random mo25042f() {
        Random random = this.f26357c.get();
        C7234l.m30616d(random, "implStorage.get()");
        return random;
    }
}
