package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.collections.AbstractList;
import kotlin.collections._Arrays;

/* compiled from: _UArraysJvm.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysJvmKt$asList$4 extends AbstractList<UShort> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ short[] f40384b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return UShortArray.m4334a(this.f40384b);
    }

    /* renamed from: b */
    public int m4038b(short s) {
        return _Arrays.m4227b(this.f40384b, s);
    }

    /* renamed from: c */
    public int m4037c(short s) {
        return _Arrays.m4220c(this.f40384b, s);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UShort) {
            return m4039a(((UShort) obj).m4344a());
        }
        return false;
    }

    /* renamed from: d */
    public short m4036d(int i) {
        return UShortArray.m4333a(this.f40384b, i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return UShort.m4343a(m4036d(i));
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof UShort) {
            return m4038b(((UShort) obj).m4344a());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return UShortArray.m4328c(this.f40384b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof UShort) {
            return m4037c(((UShort) obj).m4344a());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4039a(short s) {
        return UShortArray.m4330a(this.f40384b, s);
    }
}
