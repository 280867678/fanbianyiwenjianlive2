package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzio extends zzgg<String> implements zzin, RandomAccess {

    /* renamed from: b */
    public static final zzio f20695b;

    /* renamed from: c */
    public static final zzin f20696c;

    /* renamed from: d */
    public final List<Object> f20697d;

    static {
        zzio zzioVar = new zzio();
        f20695b = zzioVar;
        zzioVar.mo23526c();
        f20696c = f20695b;
    }

    public zzio() {
        this(10);
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: a */
    public final void mo23230a(zzgm zzgmVar) {
        m23809a();
        this.f20697d.add(zzgmVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        m23809a();
        this.f20697d.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: b */
    public final Object mo23228b(int i) {
        return this.f20697d.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m23809a();
        this.f20697d.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: d */
    public final zzin mo23227d() {
        return mo23527b() ? new zzks(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.f20697d.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzgm) {
            zzgm zzgmVar = (zzgm) obj;
            String l = zzgmVar.m23777l();
            if (zzgmVar.mo23765e()) {
                this.f20697d.set(i, l);
            }
            return l;
        }
        byte[] bArr = (byte[]) obj;
        String b = zzhx.m23538b(bArr);
        if (zzhx.m23539a(bArr)) {
            this.f20697d.set(i, b);
        }
        return b;
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: l */
    public final List<?> mo23226l() {
        return Collections.unmodifiableList(this.f20697d);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        m23809a();
        Object remove = this.f20697d.remove(i);
        ((AbstractList) this).modCount++;
        return m23510b(remove);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        m23809a();
        return m23510b(this.f20697d.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20697d.size();
    }

    public zzio(int i) {
        this(new ArrayList(i));
    }

    /* renamed from: b */
    public static String m23510b(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzgm) {
            return ((zzgm) obj).m23777l();
        }
        return zzhx.m23538b((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        m23809a();
        if (collection instanceof zzin) {
            collection = ((zzin) collection).mo23226l();
        }
        boolean addAll = this.f20697d.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public zzio(ArrayList<Object> arrayList) {
        this.f20697d = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    /* renamed from: a */
    public final /* synthetic */ zzid mo23404a(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.f20697d);
            return new zzio(arrayList);
        }
        throw new IllegalArgumentException();
    }
}
