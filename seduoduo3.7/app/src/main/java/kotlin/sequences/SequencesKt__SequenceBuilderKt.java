package kotlin.sequences;

import java.util.Iterator;
import kotlin.Inference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsJvm;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SequenceBuilder.kt */
/* loaded from: classes.dex */
public class SequencesKt__SequenceBuilderKt {
    @NotNull
    /* renamed from: a */
    public static final <T> Iterator<T> m3776a(@Inference @NotNull Function2<? super SequenceScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.m3923c(block, "block");
        SequenceBuilder sequenceBuilderIterator = new SequenceBuilder();
        sequenceBuilderIterator.m3782a((Continuation<? super Unit>) IntrinsicsJvm.m4015a(block, sequenceBuilderIterator, sequenceBuilderIterator));
        return sequenceBuilderIterator;
    }
}
