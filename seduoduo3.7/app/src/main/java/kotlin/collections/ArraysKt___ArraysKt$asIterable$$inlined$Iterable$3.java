package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$3 implements Iterable<Short>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ short[] f40280a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Short> iterator() {
        return ArrayIteratorsKt.m3951a(this.f40280a);
    }
}
