package kotlin.collections;

import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* compiled from: _ArraysJvm.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysJvmKt$asList$8 extends AbstractList<Character> implements RandomAccess {

    /* renamed from: b */
    public final /* synthetic */ char[] f40277b;

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40277b.length;
    }

    /* renamed from: b */
    public int m4246b(char c) {
        return _Arrays.m4232b(this.f40277b, c);
    }

    /* renamed from: c */
    public int m4245c(char c) {
        return _Arrays.m4224c(this.f40277b, c);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Character) {
            return m4247a(((Character) obj).charValue());
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Character) {
            return m4246b(((Character) obj).charValue());
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f40277b.length == 0;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Character) {
            return m4245c(((Character) obj).charValue());
        }
        return -1;
    }

    /* renamed from: a */
    public boolean m4247a(char c) {
        return _Arrays.m4242a(this.f40277b, c);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public Character get(int i) {
        return Character.valueOf(this.f40277b[i]);
    }
}
