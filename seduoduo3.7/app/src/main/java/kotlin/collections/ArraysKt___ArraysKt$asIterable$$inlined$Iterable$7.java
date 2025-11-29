package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$7 implements Iterable<Double>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ double[] f40284a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Double> iterator() {
        return ArrayIteratorsKt.m3955a(this.f40284a);
    }
}
