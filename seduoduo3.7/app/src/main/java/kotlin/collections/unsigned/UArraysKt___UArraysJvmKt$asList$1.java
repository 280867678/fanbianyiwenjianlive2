package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.collections.AbstractList;
import kotlin.collections._Arrays;

/* compiled from: _UArraysJvm.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysJvmKt$asList$1 extends AbstractList<UInt> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ int[] f40381b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return UIntArray.m4375a(this.f40381b);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UInt) {
            return m4051d(((UInt) obj).m4384a());
        }
        return false;
    }

    /* renamed from: d */
    public boolean m4051d(int i) {
        return UIntArray.m4374a(this.f40381b, i);
    }

    /* renamed from: e */
    public int m4050e(int i) {
        return UIntArray.m4370b(this.f40381b, i);
    }

    /* renamed from: f */
    public int m4049f(int i) {
        return _Arrays.m4231b(this.f40381b, i);
    }

    /* renamed from: g */
    public int m4048g(int i) {
        return _Arrays.m4223c(this.f40381b, i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return UInt.m4383a(m4050e(i));
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof UInt) {
            return m4049f(((UInt) obj).m4384a());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return UIntArray.m4369c(this.f40381b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof UInt) {
            return m4048g(((UInt) obj).m4384a());
        }
        return -1;
    }
}
