package kotlin.collections;

import java.util.Iterator;
import kotlin.UByte;
import kotlin.jvm.internal.markers.KMarkers;

/* renamed from: kotlin.collections.UByteIterator */
/* loaded from: classes.dex */
public abstract class UIterators implements Iterator<UByte>, KMarkers {
    /* renamed from: a */
    public final byte m4136a() {
        return mo4135c();
    }

    /* renamed from: c */
    public abstract byte mo4135c();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UByte next() {
        return UByte.m4403a(m4136a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
