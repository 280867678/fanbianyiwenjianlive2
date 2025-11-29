package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.et */
/* loaded from: classes.dex */
public final class C3209et extends AbstractC3144cp<String> implements AbstractC3208es, RandomAccess {

    /* renamed from: a */
    private static final C3209et f20140a;

    /* renamed from: b */
    private static final AbstractC3208es f20141b;

    /* renamed from: c */
    private final List<Object> f20142c;

    public C3209et() {
        this(10);
    }

    public C3209et(int i) {
        this(new ArrayList(i));
    }

    private C3209et(ArrayList<Object> arrayList) {
        this.f20142c = arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20142c.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        m18117o_();
        if (collection instanceof AbstractC3208es) {
            collection = ((AbstractC3208es) collection).mo17655n_();
        }
        boolean addAll = this.f20142c.addAll(i, collection);
        this.modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m18117o_();
        this.f20142c.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: a */
    public final void mo17658a(zzdu zzduVar) {
        m18117o_();
        this.f20142c.add(zzduVar);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: b */
    public final Object mo17657b(int i) {
        return this.f20142c.get(i);
    }

    /* renamed from: a */
    private static String m17936a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzdu) {
            return ((zzdu) obj).zzb();
        }
        return C3195ef.m17953b((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: n_ */
    public final List<?> mo17655n_() {
        return Collections.unmodifiableList(this.f20142c);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: c */
    public final AbstractC3208es mo17656c() {
        return mo17937a() ? new C3268gy(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        m18117o_();
        return m17936a(this.f20142c.set(i, (String) obj));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        m18117o_();
        Object remove = this.f20142c.remove(i);
        this.modCount++;
        return m17936a(remove);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo17937a() {
        return super.mo17937a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        m18117o_();
        this.f20142c.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3201el mo17831a(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.f20142c);
            return new C3209et(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.f20142c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzdu) {
            zzdu zzduVar = (zzdu) obj;
            String zzb = zzduVar.zzb();
            if (zzduVar.zzc()) {
                this.f20142c.set(i, zzb);
            }
            return zzb;
        }
        byte[] bArr = (byte[]) obj;
        String b = C3195ef.m17953b(bArr);
        if (C3195ef.m17954a(bArr)) {
            this.f20142c.set(i, b);
        }
        return b;
    }

    static {
        C3209et etVar = new C3209et();
        f20140a = etVar;
        etVar.mo17944b();
        f20141b = f20140a;
    }
}
