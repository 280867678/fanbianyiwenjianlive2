package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$5 implements Iterable<Long>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ long[] f40282a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Long> iterator() {
        return ArrayIteratorsKt.m3952a(this.f40282a);
    }
}
