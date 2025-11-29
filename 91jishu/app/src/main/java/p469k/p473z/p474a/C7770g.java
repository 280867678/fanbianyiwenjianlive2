package p469k.p473z.p474a;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.EnumC6904a;
import p392d.p393a.p413t.C7061a;
import p469k.AbstractC7686d;
import p469k.AbstractC7687e;

/* renamed from: k.z.a.g */
/* loaded from: classes2.dex */
final class C7770g<R> implements AbstractC7687e<R, Object> {

    /* renamed from: a */
    private final Type f30639a;
    @Nullable

    /* renamed from: b */
    private final AbstractC6915k f30640b;

    /* renamed from: c */
    private final boolean f30641c;

    /* renamed from: d */
    private final boolean f30642d;

    /* renamed from: e */
    private final boolean f30643e;

    /* renamed from: f */
    private final boolean f30644f;

    /* renamed from: g */
    private final boolean f30645g;

    /* renamed from: h */
    private final boolean f30646h;

    /* renamed from: i */
    private final boolean f30647i;

    public C7770g(Type type, @Nullable AbstractC6915k abstractC6915k, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f30639a = type;
        this.f30640b = abstractC6915k;
        this.f30641c = z;
        this.f30642d = z2;
        this.f30643e = z3;
        this.f30644f = z4;
        this.f30645g = z5;
        this.f30646h = z6;
        this.f30647i = z7;
    }

    @Override // p469k.AbstractC7687e
    /* renamed from: a */
    public Type mo212a() {
        return this.f30639a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // p469k.AbstractC7687e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo211b(AbstractC7686d<R> abstractC7686d) {
        AbstractC6910g c7760a;
        AbstractC6915k abstractC6915k;
        AbstractC6910g c7762b = this.f30641c ? new C7762b(abstractC7686d) : new C7764c(abstractC7686d);
        if (!this.f30642d) {
            if (this.f30643e) {
                c7760a = new C7760a(c7762b);
            }
            abstractC6915k = this.f30640b;
            if (abstractC6915k != null) {
                c7762b = c7762b.m2463A(abstractC6915k);
            }
            return !this.f30644f ? c7762b.m2460D(EnumC6904a.LATEST) : this.f30645g ? c7762b.m2441x() : this.f30646h ? c7762b.m2442w() : this.f30647i ? c7762b.m2449p() : C7061a.m2277m(c7762b);
        }
        c7760a = new C7768f(c7762b);
        c7762b = c7760a;
        abstractC6915k = this.f30640b;
        if (abstractC6915k != null) {
        }
        if (!this.f30644f) {
        }
    }
}
