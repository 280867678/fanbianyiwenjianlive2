package kotlin.collections;

import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* compiled from: _ArraysJvm.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysJvmKt$asList$1 extends AbstractList<Byte> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ byte[] f40270b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40270b.length;
    }

    /* renamed from: b */
    public int m4267b(byte b) {
        return _Arrays.m4233b(this.f40270b, b);
    }

    /* renamed from: c */
    public int m4266c(byte b) {
        return _Arrays.m4225c(this.f40270b, b);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Byte) {
            return m4268a(((Number) obj).byteValue());
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Byte) {
            return m4267b(((Number) obj).byteValue());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f40270b.length == 0;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Byte) {
            return m4266c(((Number) obj).byteValue());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4268a(byte b) {
        return _Arrays.m4244a(this.f40270b, b);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public Byte get(int i) {
        return Byte.valueOf(this.f40270b[i]);
    }
}
