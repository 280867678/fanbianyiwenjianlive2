package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.f8 */
/* loaded from: classes.dex */
public final class C3750f8 extends AbstractC3853m6 implements RandomAccess, AbstractC3765g8 {

    /* renamed from: c */
    public static final C3750f8 f15650c;

    /* renamed from: b */
    public final List f15651b;

    static {
        C3750f8 f8Var = new C3750f8(10);
        f15650c = f8Var;
        f8Var.f15883a = false;
    }

    public C3750f8() {
        this(10);
    }

    /* renamed from: h */
    public static String m6190h(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC4018x6) {
            AbstractC4018x6 x6Var = (AbstractC4018x6) obj;
            return x6Var.mo5563h() == 0 ? "" : x6Var.mo5560l(C3675a8.f15512a);
        }
        Charset charset = C3675a8.f15512a;
        return new String((byte[]) obj, C3675a8.f15512a);
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: a */
    public final AbstractC3765g8 mo5451a() {
        return this.f15883a ? new C4049z9(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        m5855f();
        this.f15651b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m5855f();
        if (collection instanceof AbstractC3765g8) {
            collection = ((AbstractC3765g8) collection).mo5450b();
        }
        boolean addAll = this.f15651b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: b */
    public final List mo5450b() {
        return Collections.unmodifiableList(this.f15651b);
    }

    @Override // tencent.p465o7.AbstractC4047z7
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC4047z7 mo5463c(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.f15651b);
            return new C3750f8(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m5855f();
        this.f15651b.clear();
        ((AbstractList) this).modCount++;
    }

    /* renamed from: g */
    public final String get(int i) {
        Object obj = this.f15651b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC4018x6) {
            AbstractC4018x6 x6Var = (AbstractC4018x6) obj;
            String l = x6Var.mo5563h() == 0 ? "" : x6Var.mo5560l(C3675a8.f15512a);
            if (x6Var.mo5558o()) {
                this.f15651b.set(i, l);
            }
            return l;
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = C3675a8.f15512a;
        String str = new String(bArr, C3675a8.f15512a);
        if (C3812ja.f15741a.m6189a(bArr, 0, bArr.length)) {
            this.f15651b.set(i, str);
        }
        return str;
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: n */
    public final Object mo5449n(int i) {
        return this.f15651b.get(i);
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m5855f();
        Object remove = this.f15651b.remove(i);
        ((AbstractList) this).modCount++;
        return m6190h(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        m5855f();
        return m6190h(this.f15651b.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15651b.size();
    }

    @Override // tencent.p465o7.AbstractC3765g8
    /* renamed from: t */
    public final void mo5448t(AbstractC4018x6 x6Var) {
        m5855f();
        this.f15651b.add(x6Var);
        ((AbstractList) this).modCount++;
    }

    public C3750f8(int i) {
        this.f15651b = new ArrayList(i);
    }

    public C3750f8(ArrayList arrayList) {
        this.f15651b = arrayList;
    }

    @Override // tencent.p465o7.AbstractC3853m6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
