package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class SlidingWindowKt$windowedSequence$$inlined$Sequence$1 implements Sequence<List<? extends T>> {
    public final /* synthetic */ Sequence $this_windowedSequence$inlined;

    /* renamed from: a */
    public final /* synthetic */ int f40331a;

    /* renamed from: b */
    public final /* synthetic */ int f40332b;

    /* renamed from: c */
    public final /* synthetic */ boolean f40333c;

    /* renamed from: d */
    public final /* synthetic */ boolean f40334d;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<List<? extends T>> iterator() {
        return SlidingWindowKt.m4137a(this.$this_windowedSequence$inlined.iterator(), this.f40331a, this.f40332b, this.f40333c, this.f40334d);
    }
}
