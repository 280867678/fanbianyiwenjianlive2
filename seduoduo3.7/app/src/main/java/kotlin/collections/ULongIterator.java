package kotlin.collections;

import java.util.Iterator;
import kotlin.ULong;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: UIterators.kt */
/* loaded from: classes.dex */
public abstract class ULongIterator implements Iterator<ULong>, KMarkers {
    /* renamed from: a */
    public final long m4133a() {
        return mo3833c();
    }

    /* renamed from: c */
    public abstract long mo3833c();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ ULong next() {
        return ULong.m4363a(m4133a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
