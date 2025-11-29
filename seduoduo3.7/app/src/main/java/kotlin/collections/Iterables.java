package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 */
/* loaded from: classes.dex */
public final class Iterables implements Iterable<T>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ Object[] f40278a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return ArrayIteratorKt.m3958a(this.f40278a);
    }
}
