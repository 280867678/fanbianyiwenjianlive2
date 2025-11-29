package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.collections.AbstractList;
import kotlin.collections._Arrays;

/* compiled from: _UArraysJvm.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysJvmKt$asList$2 extends AbstractList<ULong> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ long[] f40382b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return ULongArray.m4354a(this.f40382b);
    }

    /* renamed from: b */
    public int m4046b(long j) {
        return _Arrays.m4230b(this.f40382b, j);
    }

    /* renamed from: c */
    public int m4045c(long j) {
        return _Arrays.m4222c(this.f40382b, j);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ULong) {
            return m4047a(((ULong) obj).m4364a());
        }
        return false;
    }

    /* renamed from: d */
    public long m4044d(int i) {
        return ULongArray.m4353a(this.f40382b, i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return ULong.m4363a(m4044d(i));
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ULong) {
            return m4046b(((ULong) obj).m4364a());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return ULongArray.m4348c(this.f40382b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ULong) {
            return m4045c(((ULong) obj).m4364a());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4047a(long j) {
        return ULongArray.m4352a(this.f40382b, j);
    }
}
