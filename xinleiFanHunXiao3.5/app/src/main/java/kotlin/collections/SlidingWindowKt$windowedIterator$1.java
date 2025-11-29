package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.coremedia.iso.boxes.FreeSpaceBox;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m104d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/sequences/SequenceScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 4, 0})
@DebugMetadata(m96c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m95f = "SlidingWindow.kt", m94i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, m93l = {34, 40, 49, 55, 58}, m92m = "invokeSuspend", m91n = {"$this$iterator", "bufferInitialCapacity", "gap", "buffer", FreeSpaceBox.TYPE, "e", "$this$iterator", "bufferInitialCapacity", "gap", "buffer", FreeSpaceBox.TYPE, "$this$iterator", "bufferInitialCapacity", "gap", "buffer", "e", "$this$iterator", "bufferInitialCapacity", "gap", "buffer", "$this$iterator", "bufferInitialCapacity", "gap", "buffer"}, m90s = {"L$0", "I$0", "I$1", "L$1", "I$2", "L$2", "L$0", "I$0", "I$1", "L$1", "I$2", "L$0", "I$0", "I$1", "L$1", "L$2", "L$0", "I$0", "I$1", "L$1", "L$0", "I$0", "I$1", "L$1"})
/* loaded from: classes11.dex */
public final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super List<? extends T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Iterator $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private SequenceScope f4383p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator it2, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.$size = i;
        this.$step = i2;
        this.$iterator = it2;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, completion);
        slidingWindowKt$windowedIterator$1.f4383p$ = (SequenceScope) obj;
        return slidingWindowKt$windowedIterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((SlidingWindowKt$windowedIterator$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c1 -> B:30:0x00c4). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0144 -> B:59:0x0147). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0176 -> B:72:0x0179). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1;
        SequenceScope sequenceScope;
        int i;
        int i2;
        RingBuffer ringBuffer;
        Iterator it2;
        RingBuffer ringBuffer2;
        int i3;
        int i4;
        SequenceScope sequenceScope2;
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$12;
        Object obj2;
        SequenceScope sequenceScope3;
        int i5;
        int i6;
        ArrayList arrayList;
        Iterator it3;
        int i7;
        int coerceAtMost;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            SequenceScope sequenceScope4 = this.f4383p$;
            coerceAtMost = RangesKt___RangesKt.coerceAtMost(this.$size, 1024);
            i2 = this.$step - this.$size;
            if (i2 >= 0) {
                arrayList = new ArrayList(coerceAtMost);
                i6 = 0;
                obj2 = coroutine_suspended;
                i7 = i2;
                sequenceScope3 = sequenceScope4;
                slidingWindowKt$windowedIterator$12 = this;
                i5 = coerceAtMost;
                it3 = this.$iterator;
                while (it3.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                    slidingWindowKt$windowedIterator$12.L$0 = sequenceScope3;
                    slidingWindowKt$windowedIterator$12.I$0 = i5;
                    slidingWindowKt$windowedIterator$12.I$1 = i7;
                    slidingWindowKt$windowedIterator$12.L$1 = arrayList;
                    slidingWindowKt$windowedIterator$12.I$2 = i6;
                    slidingWindowKt$windowedIterator$12.label = 2;
                    if (sequenceScope3.yield(arrayList, slidingWindowKt$windowedIterator$12) == obj2) {
                    }
                }
                return Unit.INSTANCE;
            }
            ringBuffer = new RingBuffer(coerceAtMost);
            sequenceScope = sequenceScope4;
            slidingWindowKt$windowedIterator$1 = this;
            i = coerceAtMost;
            it2 = this.$iterator;
            while (it2.hasNext()) {
            }
            if (slidingWindowKt$windowedIterator$1.$partialWindows) {
            }
            return Unit.INSTANCE;
        } else if (i8 != 1) {
            if (i8 == 2) {
                ArrayList arrayList2 = (ArrayList) this.L$1;
            } else if (i8 == 3) {
                it2 = (Iterator) this.L$3;
                ringBuffer = (RingBuffer) this.L$1;
                i2 = this.I$1;
                i = this.I$0;
                sequenceScope = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                slidingWindowKt$windowedIterator$1 = this;
                ringBuffer.removeFirst(slidingWindowKt$windowedIterator$1.$step);
                while (it2.hasNext()) {
                    Object next = it2.next();
                    ringBuffer.add((RingBuffer) next);
                    if (ringBuffer.isFull()) {
                        int size = ringBuffer.size();
                        int i9 = slidingWindowKt$windowedIterator$1.$size;
                        if (size >= i9) {
                            Object arrayList3 = slidingWindowKt$windowedIterator$1.$reuseBuffer ? ringBuffer : new ArrayList(ringBuffer);
                            slidingWindowKt$windowedIterator$1.L$0 = sequenceScope;
                            slidingWindowKt$windowedIterator$1.I$0 = i;
                            slidingWindowKt$windowedIterator$1.I$1 = i2;
                            slidingWindowKt$windowedIterator$1.L$1 = ringBuffer;
                            slidingWindowKt$windowedIterator$1.L$2 = next;
                            slidingWindowKt$windowedIterator$1.L$3 = it2;
                            slidingWindowKt$windowedIterator$1.label = 3;
                            if (sequenceScope.yield(arrayList3, slidingWindowKt$windowedIterator$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ringBuffer.removeFirst(slidingWindowKt$windowedIterator$1.$step);
                            while (it2.hasNext()) {
                            }
                        } else {
                            ringBuffer = ringBuffer.expanded(i9);
                        }
                    }
                }
                if (slidingWindowKt$windowedIterator$1.$partialWindows) {
                    ringBuffer2 = ringBuffer;
                    i3 = i2;
                    i4 = i;
                    sequenceScope2 = sequenceScope;
                    if (ringBuffer2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                    }
                }
                return Unit.INSTANCE;
            } else if (i8 == 4) {
                ringBuffer2 = (RingBuffer) this.L$1;
                i3 = this.I$1;
                i4 = this.I$0;
                sequenceScope2 = (SequenceScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                slidingWindowKt$windowedIterator$1 = this;
                ringBuffer2.removeFirst(slidingWindowKt$windowedIterator$1.$step);
                if (ringBuffer2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                    Object arrayList4 = slidingWindowKt$windowedIterator$1.$reuseBuffer ? ringBuffer2 : new ArrayList(ringBuffer2);
                    slidingWindowKt$windowedIterator$1.L$0 = sequenceScope2;
                    slidingWindowKt$windowedIterator$1.I$0 = i4;
                    slidingWindowKt$windowedIterator$1.I$1 = i3;
                    slidingWindowKt$windowedIterator$1.L$1 = ringBuffer2;
                    slidingWindowKt$windowedIterator$1.label = 4;
                    if (sequenceScope2.yield(arrayList4, slidingWindowKt$windowedIterator$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ringBuffer2.removeFirst(slidingWindowKt$windowedIterator$1.$step);
                    if (ringBuffer2.size() <= slidingWindowKt$windowedIterator$1.$step) {
                        if (!ringBuffer2.isEmpty()) {
                            slidingWindowKt$windowedIterator$1.L$0 = sequenceScope2;
                            slidingWindowKt$windowedIterator$1.I$0 = i4;
                            slidingWindowKt$windowedIterator$1.I$1 = i3;
                            slidingWindowKt$windowedIterator$1.L$1 = ringBuffer2;
                            slidingWindowKt$windowedIterator$1.label = 5;
                            if (sequenceScope2.yield(ringBuffer2, slidingWindowKt$windowedIterator$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            } else if (i8 == 5) {
                RingBuffer ringBuffer3 = (RingBuffer) this.L$1;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SequenceScope sequenceScope5 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            it3 = (Iterator) this.L$3;
            arrayList = (ArrayList) this.L$1;
            i7 = this.I$1;
            i5 = this.I$0;
            sequenceScope3 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            slidingWindowKt$windowedIterator$12 = this;
            obj2 = coroutine_suspended;
            if (!slidingWindowKt$windowedIterator$12.$reuseBuffer) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(slidingWindowKt$windowedIterator$12.$size);
            }
            i6 = i7;
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (i6 > 0) {
                    i6--;
                } else {
                    arrayList.add(next2);
                    if (arrayList.size() == slidingWindowKt$windowedIterator$12.$size) {
                        slidingWindowKt$windowedIterator$12.L$0 = sequenceScope3;
                        slidingWindowKt$windowedIterator$12.I$0 = i5;
                        slidingWindowKt$windowedIterator$12.I$1 = i7;
                        slidingWindowKt$windowedIterator$12.L$1 = arrayList;
                        slidingWindowKt$windowedIterator$12.I$2 = i6;
                        slidingWindowKt$windowedIterator$12.L$2 = next2;
                        slidingWindowKt$windowedIterator$12.L$3 = it3;
                        slidingWindowKt$windowedIterator$12.label = 1;
                        if (sequenceScope3.yield(arrayList, slidingWindowKt$windowedIterator$12) == obj2) {
                            return obj2;
                        }
                        if (!slidingWindowKt$windowedIterator$12.$reuseBuffer) {
                        }
                        i6 = i7;
                        while (it3.hasNext()) {
                        }
                    }
                }
            }
            if ((!arrayList.isEmpty()) && (slidingWindowKt$windowedIterator$12.$partialWindows || arrayList.size() == slidingWindowKt$windowedIterator$12.$size)) {
                slidingWindowKt$windowedIterator$12.L$0 = sequenceScope3;
                slidingWindowKt$windowedIterator$12.I$0 = i5;
                slidingWindowKt$windowedIterator$12.I$1 = i7;
                slidingWindowKt$windowedIterator$12.L$1 = arrayList;
                slidingWindowKt$windowedIterator$12.I$2 = i6;
                slidingWindowKt$windowedIterator$12.label = 2;
                if (sequenceScope3.yield(arrayList, slidingWindowKt$windowedIterator$12) == obj2) {
                    return obj2;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
