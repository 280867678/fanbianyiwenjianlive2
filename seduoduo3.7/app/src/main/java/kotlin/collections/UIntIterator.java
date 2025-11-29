package kotlin.collections;

import java.util.Iterator;
import kotlin.UInt;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: UIterators.kt */
/* loaded from: classes.dex */
public abstract class UIntIterator implements Iterator<UInt>, KMarkers {
    /* renamed from: a */
    public final int m4134a() {
        return mo3838c();
    }

    /* renamed from: c */
    public abstract int mo3838c();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UInt next() {
        return UInt.m4383a(m4134a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
