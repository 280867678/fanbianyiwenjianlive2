package p472k.p476z.p477a;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.EnumC6877a;
import p393d.p394a.p414t.C7034a;
import p472k.AbstractC7659d;
import p472k.AbstractC7660e;

/* renamed from: k.z.a.g */
/* loaded from: classes2.dex */
final class C7743g<R> implements AbstractC7660e<R, Object> {

    /* renamed from: a */
    private final Type f27790a;
    @Nullable

    /* renamed from: b */
    private final AbstractC6888k f27791b;

    /* renamed from: c */
    private final boolean f27792c;

    /* renamed from: d */
    private final boolean f27793d;

    /* renamed from: e */
    private final boolean f27794e;

    /* renamed from: f */
    private final boolean f27795f;

    /* renamed from: g */
    private final boolean f27796g;

    /* renamed from: h */
    private final boolean f27797h;

    /* renamed from: i */
    private final boolean f27798i;

    public C7743g(Type type, @Nullable AbstractC6888k abstractC6888k, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f27790a = type;
        this.f27791b = abstractC6888k;
        this.f27792c = z;
        this.f27793d = z2;
        this.f27794e = z3;
        this.f27795f = z4;
        this.f27796g = z5;
        this.f27797h = z6;
        this.f27798i = z7;
    }

    @Override // p472k.AbstractC7660e
    /* renamed from: a */
    public Type mo26288a() {
        return this.f27790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // p472k.AbstractC7660e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo26289b(AbstractC7659d<R> abstractC7659d) {
        AbstractC6883g c7733a;
        AbstractC6888k abstractC6888k;
        AbstractC6883g c7735b = this.f27792c ? new C7735b(abstractC7659d) : new C7737c(abstractC7659d);
        if (!this.f27793d) {
            if (this.f27794e) {
                c7733a = new C7733a(c7735b);
            }
            abstractC6888k = this.f27791b;
            if (abstractC6888k != null) {
                c7735b = c7735b.mo24594A(abstractC6888k);
            }
            return !this.f27795f ? c7735b.mo24597D(EnumC6877a.LATEST) : this.f27796g ? c7735b.mo24611x() : this.f27797h ? c7735b.mo24610w() : this.f27798i ? c7735b.mo24603p() : C7034a.m30176m(c7735b);
        }
        c7733a = new C7741f(c7735b);
        c7735b = c7733a;
        abstractC6888k = this.f27791b;
        if (abstractC6888k != null) {
        }
        if (!this.f27795f) {
        }
    }
}
