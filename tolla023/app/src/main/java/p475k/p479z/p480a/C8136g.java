package p475k.p479z.p480a;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.EnumC7246a;
import p397d.p398a.p418t.C7403a;
import p475k.AbstractC8052d;
import p475k.AbstractC8053e;

/* renamed from: k.z.a.g */
/* loaded from: classes2.dex */
final class C8136g<R> implements AbstractC8053e<R, Object> {

    /* renamed from: a */
    private final Type f31511a;
    @Nullable

    /* renamed from: b */
    private final AbstractC7257k f31512b;

    /* renamed from: c */
    private final boolean f31513c;

    /* renamed from: d */
    private final boolean f31514d;

    /* renamed from: e */
    private final boolean f31515e;

    /* renamed from: f */
    private final boolean f31516f;

    /* renamed from: g */
    private final boolean f31517g;

    /* renamed from: h */
    private final boolean f31518h;

    /* renamed from: i */
    private final boolean f31519i;

    public C8136g(Type type, @Nullable AbstractC7257k abstractC7257k, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f31511a = type;
        this.f31512b = abstractC7257k;
        this.f31513c = z;
        this.f31514d = z2;
        this.f31515e = z3;
        this.f31516f = z4;
        this.f31517g = z5;
        this.f31518h = z6;
        this.f31519i = z7;
    }

    @Override // p475k.AbstractC8053e
    /* renamed from: a */
    public Type mo244a() {
        return this.f31511a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // p475k.AbstractC8053e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo243b(AbstractC8052d<R> abstractC8052d) {
        AbstractC7252g c8126a;
        AbstractC7257k abstractC7257k;
        AbstractC7252g c8128b = this.f31513c ? new C8128b(abstractC8052d) : new C8130c(abstractC8052d);
        if (!this.f31514d) {
            if (this.f31515e) {
                c8126a = new C8126a(c8128b);
            }
            abstractC7257k = this.f31512b;
            if (abstractC7257k != null) {
                c8128b = c8128b.m2592A(abstractC7257k);
            }
            return !this.f31516f ? c8128b.m2589D(EnumC7246a.LATEST) : this.f31517g ? c8128b.m2570x() : this.f31518h ? c8128b.m2571w() : this.f31519i ? c8128b.m2578p() : C7403a.m2406m(c8128b);
        }
        c8126a = new C8134f(c8128b);
        c8128b = c8126a;
        abstractC7257k = this.f31512b;
        if (abstractC7257k != null) {
        }
        if (!this.f31516f) {
        }
    }
}
