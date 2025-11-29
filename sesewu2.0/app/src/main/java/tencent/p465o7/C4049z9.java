package tencent.p465o7;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.z9 */
/* loaded from: classes.dex */
public final class C4049z9 extends AbstractList implements RandomAccess, AbstractC3765g8 {

    /* renamed from: a */
    public final AbstractC3765g8 f16180a;

    public C4049z9(AbstractC3765g8 g8Var) {
        this.f16180a = g8Var;
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: a */
    public final AbstractC3765g8 mo5451a() {
        return this;
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: b */
    public final List mo5450b() {
        return this.f16180a.mo5450b();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((C3750f8) this.f16180a).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C4035y9(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new C4021x9(this, i);
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: n */
    public final Object mo5449n(int i) {
        return this.f16180a.mo5449n(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16180a.size();
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: t */
    public final void mo5448t(AbstractC4018x6 x6Var) {
        throw new UnsupportedOperationException();
    }
}
