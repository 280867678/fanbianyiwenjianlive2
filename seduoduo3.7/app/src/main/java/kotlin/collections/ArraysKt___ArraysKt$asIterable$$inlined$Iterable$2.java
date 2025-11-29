package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$2 implements Iterable<Byte>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ byte[] f40279a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Byte> iterator() {
        return ArrayIteratorsKt.m3957a(this.f40279a);
    }
}
