package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.ByteIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayByteIterator extends ByteIterator {

    /* renamed from: a */
    public int f40529a;

    /* renamed from: b */
    public final byte[] f40530b;

    public ArrayByteIterator(@NotNull byte[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40530b = array;
    }

    @Override // kotlin.collections.ByteIterator
    /* renamed from: a */
    public byte mo3960a() {
        try {
            byte[] bArr = this.f40530b;
            int i = this.f40529a;
            this.f40529a = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40529a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40529a < this.f40530b.length;
    }
}
