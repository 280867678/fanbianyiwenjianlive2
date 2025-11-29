package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.et */
/* loaded from: classes.dex */
public final class C3572et extends AbstractC3507cp<String> implements AbstractC3571es, RandomAccess {

    /* renamed from: a */
    private static final C3572et f22166a;

    /* renamed from: b */
    private static final AbstractC3571es f22167b;

    /* renamed from: c */
    private final List<Object> f22168c;

    public C3572et() {
        this(10);
    }

    public C3572et(int i) {
        this(new ArrayList(i));
    }

    private C3572et(ArrayList<Object> arrayList) {
        this.f22168c = arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22168c.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        m20702n_();
        if (collection instanceof AbstractC3571es) {
            collection = ((AbstractC3571es) collection).mo20240m_();
        }
        boolean addAll = this.f22168c.addAll(i, collection);
        this.modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m20702n_();
        this.f22168c.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: a */
    public final void mo20243a(zzdu zzduVar) {
        m20702n_();
        this.f22168c.add(zzduVar);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: b */
    public final Object mo20242b(int i) {
        return this.f22168c.get(i);
    }

    /* renamed from: a */
    private static String m20521a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzdu) {
            return ((zzdu) obj).zzb();
        }
        return C3558ef.m20538b((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: m_ */
    public final List<?> mo20240m_() {
        return Collections.unmodifiableList(this.f22168c);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: c */
    public final AbstractC3571es mo20241c() {
        return mo20522a() ? new C3631gy(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        m20702n_();
        return m20521a(this.f22168c.set(i, (String) obj));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        m20702n_();
        Object remove = this.f22168c.remove(i);
        this.modCount++;
        return m20521a(remove);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo20522a() {
        return super.mo20522a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        m20702n_();
        this.f22168c.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3564el mo20416a(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.f22168c);
            return new C3572et(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.f22168c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzdu) {
            zzdu zzduVar = (zzdu) obj;
            String zzb = zzduVar.zzb();
            if (zzduVar.zzc()) {
                this.f22168c.set(i, zzb);
            }
            return zzb;
        }
        byte[] bArr = (byte[]) obj;
        String b = C3558ef.m20538b(bArr);
        if (C3558ef.m20539a(bArr)) {
            this.f22168c.set(i, b);
        }
        return b;
    }

    static {
        C3572et etVar = new C3572et();
        f22166a = etVar;
        etVar.mo20529b();
        f22167b = f22166a;
    }
}
