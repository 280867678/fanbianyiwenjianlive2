package kotlin.collections;

import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* compiled from: _ArraysJvm.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysJvmKt$asList$2 extends AbstractList<Short> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ short[] f40271b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40271b.length;
    }

    /* renamed from: b */
    public int m4264b(short s) {
        return _Arrays.m4227b(this.f40271b, s);
    }

    /* renamed from: c */
    public int m4263c(short s) {
        return _Arrays.m4220c(this.f40271b, s);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Short) {
            return m4265a(((Number) obj).shortValue());
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Short) {
            return m4264b(((Number) obj).shortValue());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f40271b.length == 0;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Short) {
            return m4263c(((Number) obj).shortValue());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4265a(short s) {
        return _Arrays.m4235a(this.f40271b, s);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public Short get(int i) {
        return Short.valueOf(this.f40271b[i]);
    }
}
