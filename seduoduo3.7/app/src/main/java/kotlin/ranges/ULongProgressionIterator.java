package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.ULong;
import kotlin.UnsignedUtils;
import kotlin.collections.ULongIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ULongRange.kt */
/* loaded from: classes.dex */
public final class ULongProgressionIterator extends ULongIterator {

    /* renamed from: a */
    public final long f40671a;

    /* renamed from: b */
    public boolean f40672b;

    /* renamed from: c */
    public final long f40673c;

    /* renamed from: d */
    public long f40674d;

    public ULongProgressionIterator(long j, long j2, long j3) {
        this.f40671a = j2;
        boolean z = true;
        if (j3 <= 0 ? UnsignedUtils.m4320a(j, j2) < 0 : UnsignedUtils.m4320a(j, j2) > 0) {
            z = false;
        }
        this.f40672b = z;
        ULong.m4359c(j3);
        this.f40673c = j3;
        this.f40674d = !this.f40672b ? this.f40671a : j;
    }

    @Override // kotlin.collections.ULongIterator
    /* renamed from: c */
    public long mo3833c() {
        long j = this.f40674d;
        if (j != this.f40671a) {
            long j2 = this.f40673c + j;
            ULong.m4359c(j2);
            this.f40674d = j2;
        } else if (this.f40672b) {
            this.f40672b = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40672b;
    }

    public /* synthetic */ ULongProgressionIterator(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }
}
