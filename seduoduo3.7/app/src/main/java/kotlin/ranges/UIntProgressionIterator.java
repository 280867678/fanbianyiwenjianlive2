package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.UInt;
import kotlin.UnsignedUtils;
import kotlin.collections.UIntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: UIntRange.kt */
/* loaded from: classes.dex */
public final class UIntProgressionIterator extends UIntIterator {

    /* renamed from: a */
    public final int f40661a;

    /* renamed from: b */
    public boolean f40662b;

    /* renamed from: c */
    public final int f40663c;

    /* renamed from: d */
    public int f40664d;

    public UIntProgressionIterator(int i, int i2, int i3) {
        this.f40661a = i2;
        boolean z = true;
        if (i3 <= 0 ? UnsignedUtils.m4323a(i, i2) < 0 : UnsignedUtils.m4323a(i, i2) > 0) {
            z = false;
        }
        this.f40662b = z;
        UInt.m4379c(i3);
        this.f40663c = i3;
        this.f40664d = !this.f40662b ? this.f40661a : i;
    }

    @Override // kotlin.collections.UIntIterator
    /* renamed from: c */
    public int mo3838c() {
        int i = this.f40664d;
        if (i != this.f40661a) {
            int i2 = this.f40663c + i;
            UInt.m4379c(i2);
            this.f40664d = i2;
        } else if (this.f40662b) {
            this.f40662b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40662b;
    }

    public /* synthetic */ UIntProgressionIterator(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }
}
