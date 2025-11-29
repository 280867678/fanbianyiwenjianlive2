package kotlin.collections;

import java.util.Iterator;
import kotlin.UShort;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: UIterators.kt */
/* loaded from: classes.dex */
public abstract class UShortIterator implements Iterator<UShort>, KMarkers {
    /* renamed from: a */
    public final short m4132a() {
        return mo4131c();
    }

    /* renamed from: c */
    public abstract short mo4131c();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UShort next() {
        return UShort.m4343a(m4132a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
