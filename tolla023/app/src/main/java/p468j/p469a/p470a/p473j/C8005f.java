package p468j.p469a.p470a.p473j;

import java.util.List;
import p468j.p469a.p470a.AbstractC7981a;

/* renamed from: j.a.a.j.f */
/* loaded from: classes2.dex */
public class C8005f<T> extends AbstractC8000c<T> {

    /* renamed from: h */
    private final C8007b<T> f31267h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j.a.a.j.f$b */
    /* loaded from: classes2.dex */
    public static final class C8007b<T2> extends AbstractC7999b<T2, C8005f<T2>> {

        /* renamed from: e */
        private final int f31268e;

        /* renamed from: f */
        private final int f31269f;

        C8007b(AbstractC7981a<T2, ?> abstractC7981a, String str, String[] strArr, int i, int i2) {
            super(abstractC7981a, str, strArr);
            this.f31268e = i;
            this.f31269f = i2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p468j.p469a.p470a.p473j.AbstractC7999b
        /* renamed from: d */
        public C8005f<T2> mo429a() {
            return new C8005f<>(this, this.f31255b, this.f31254a, (String[]) this.f31256c.clone(), this.f31268e, this.f31269f);
        }
    }

    private C8005f(C8007b<T> c8007b, AbstractC7981a<T, ?> abstractC7981a, String str, String[] strArr, int i, int i2) {
        super(abstractC7981a, str, strArr, i, i2);
        this.f31267h = c8007b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static <T2> C8005f<T2> m432c(AbstractC7981a<T2, ?> abstractC7981a, String str, Object[] objArr, int i, int i2) {
        return new C8007b(abstractC7981a, str, AbstractC7998a.m438b(objArr), i, i2).m437b();
    }

    /* renamed from: d */
    public List<T> m431d() {
        m439a();
        return this.f31250b.m471a(this.f31249a.m494g().mo114f(this.f31251c, this.f31252d));
    }

    /* renamed from: e */
    public T m430e() {
        m439a();
        return this.f31250b.m470b(this.f31249a.m494g().mo114f(this.f31251c, this.f31252d));
    }
}
