package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9 implements Iterable<Character>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ char[] f40286a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Character> iterator() {
        return ArrayIteratorsKt.m3956a(this.f40286a);
    }
}
