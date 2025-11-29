package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.CharIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayCharIterator extends CharIterator {

    /* renamed from: a */
    public int f40531a;

    /* renamed from: b */
    public final char[] f40532b;

    public ArrayCharIterator(@NotNull char[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40532b = array;
    }

    @Override // kotlin.collections.CharIterator
    /* renamed from: a */
    public char mo3668a() {
        try {
            char[] cArr = this.f40532b;
            int i = this.f40531a;
            this.f40531a = i + 1;
            return cArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40531a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40531a < this.f40532b.length;
    }
}
