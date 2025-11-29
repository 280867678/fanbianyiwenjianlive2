package kotlin.collections.unsigned;

import java.util.RandomAccess;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.collections.AbstractList;
import kotlin.collections._Arrays;

/* compiled from: _UArraysJvm.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysJvmKt$asList$3 extends AbstractList<UByte> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ byte[] f40383b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return UByteArray.m4394a(this.f40383b);
    }

    /* renamed from: b */
    public int m4042b(byte b) {
        return _Arrays.m4233b(this.f40383b, b);
    }

    /* renamed from: c */
    public int m4041c(byte b) {
        return _Arrays.m4225c(this.f40383b, b);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UByte) {
            return m4043a(((UByte) obj).m4404a());
        }
        return false;
    }

    /* renamed from: d */
    public byte m4040d(int i) {
        return UByteArray.m4392a(this.f40383b, i);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return UByte.m4403a(m4040d(i));
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof UByte) {
            return m4042b(((UByte) obj).m4404a());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return UByteArray.m4388c(this.f40383b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof UByte) {
            return m4041c(((UByte) obj).m4404a());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4043a(byte b) {
        return UByteArray.m4393a(this.f40383b, b);
    }
}
