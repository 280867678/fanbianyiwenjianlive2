package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004\"\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\n0\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m104d2 = {"awaitAll", "", ExifInterface.GPS_DIRECTION_TRUE, "deferreds", "", "Lkotlinx/coroutines/Deferred;", "([Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinAll", "", "jobs", "Lkotlinx/coroutines/Job;", "([Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m103k = 2, m102mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class AwaitKt {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object awaitAll(@NotNull Deferred<? extends T>[] deferredArr, @NotNull Continuation<? super List<? extends T>> continuation) {
        AwaitKt$awaitAll$1 awaitKt$awaitAll$1;
        Object coroutine_suspended;
        int i;
        List emptyList;
        if (continuation instanceof AwaitKt$awaitAll$1) {
            awaitKt$awaitAll$1 = (AwaitKt$awaitAll$1) continuation;
            int i2 = awaitKt$awaitAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awaitKt$awaitAll$1.label = i2 - Integer.MIN_VALUE;
                Object obj = awaitKt$awaitAll$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = awaitKt$awaitAll$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (deferredArr.length == 0) {
                        emptyList = CollectionsKt__CollectionsKt.emptyList();
                        return emptyList;
                    }
                    AwaitAll awaitAll = new AwaitAll(deferredArr);
                    awaitKt$awaitAll$1.L$0 = deferredArr;
                    awaitKt$awaitAll$1.label = 1;
                    obj = awaitAll.await(awaitKt$awaitAll$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    Deferred[] deferredArr2 = (Deferred[]) awaitKt$awaitAll$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (List) obj;
            }
        }
        awaitKt$awaitAll$1 = new AwaitKt$awaitAll$1(continuation);
        Object obj2 = awaitKt$awaitAll$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = awaitKt$awaitAll$1.label;
        if (i != 0) {
        }
        return (List) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object awaitAll(@NotNull Collection<? extends Deferred<? extends T>> collection, @NotNull Continuation<? super List<? extends T>> continuation) {
        AwaitKt$awaitAll$2 awaitKt$awaitAll$2;
        Object coroutine_suspended;
        int i;
        List emptyList;
        if (continuation instanceof AwaitKt$awaitAll$2) {
            awaitKt$awaitAll$2 = (AwaitKt$awaitAll$2) continuation;
            int i2 = awaitKt$awaitAll$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awaitKt$awaitAll$2.label = i2 - Integer.MIN_VALUE;
                Object obj = awaitKt$awaitAll$2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = awaitKt$awaitAll$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (collection.isEmpty()) {
                        emptyList = CollectionsKt__CollectionsKt.emptyList();
                        return emptyList;
                    }
                    Object[] array = collection.toArray(new Deferred[0]);
                    if (array != null) {
                        AwaitAll awaitAll = new AwaitAll((Deferred[]) array);
                        awaitKt$awaitAll$2.L$0 = collection;
                        awaitKt$awaitAll$2.label = 1;
                        obj = awaitAll.await(awaitKt$awaitAll$2);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                } else if (i == 1) {
                    Collection collection2 = (Collection) awaitKt$awaitAll$2.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (List) obj;
            }
        }
        awaitKt$awaitAll$2 = new AwaitKt$awaitAll$2(continuation);
        Object obj2 = awaitKt$awaitAll$2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = awaitKt$awaitAll$2.label;
        if (i != 0) {
        }
        return (List) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0070 -> B:19:0x0073). Please submit an issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object joinAll(@NotNull Job[] jobArr, @NotNull Continuation<? super Unit> continuation) {
        AwaitKt$joinAll$1 awaitKt$joinAll$1;
        Object coroutine_suspended;
        int i;
        Job[] jobArr2;
        int i2;
        Object obj;
        Job[] jobArr3;
        int i3;
        Job[] jobArr4;
        if (continuation instanceof AwaitKt$joinAll$1) {
            awaitKt$joinAll$1 = (AwaitKt$joinAll$1) continuation;
            int i4 = awaitKt$joinAll$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$1.label = i4 - Integer.MIN_VALUE;
                Object obj2 = awaitKt$joinAll$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = awaitKt$joinAll$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    jobArr3 = jobArr;
                    i3 = jobArr.length;
                    obj = coroutine_suspended;
                    jobArr2 = jobArr3;
                    jobArr4 = jobArr2;
                    i2 = 0;
                    if (i2 < i3) {
                    }
                } else if (i == 1) {
                    Job job = (Job) awaitKt$joinAll$1.L$4;
                    Job job2 = (Job) awaitKt$joinAll$1.L$3;
                    i2 = awaitKt$joinAll$1.I$1;
                    i3 = awaitKt$joinAll$1.I$0;
                    jobArr2 = (Job[]) awaitKt$joinAll$1.L$2;
                    jobArr3 = (Job[]) awaitKt$joinAll$1.L$1;
                    jobArr4 = (Job[]) awaitKt$joinAll$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    obj = coroutine_suspended;
                    i2++;
                    if (i2 < i3) {
                        Job job3 = jobArr2[i2];
                        awaitKt$joinAll$1.L$0 = jobArr4;
                        awaitKt$joinAll$1.L$1 = jobArr3;
                        awaitKt$joinAll$1.L$2 = jobArr2;
                        awaitKt$joinAll$1.I$0 = i3;
                        awaitKt$joinAll$1.I$1 = i2;
                        awaitKt$joinAll$1.L$3 = job3;
                        awaitKt$joinAll$1.L$4 = job3;
                        awaitKt$joinAll$1.label = 1;
                        if (job3.join(awaitKt$joinAll$1) == obj) {
                            return obj;
                        }
                        i2++;
                        if (i2 < i3) {
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        awaitKt$joinAll$1 = new AwaitKt$joinAll$1(continuation);
        Object obj22 = awaitKt$joinAll$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = awaitKt$joinAll$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object joinAll(@NotNull Collection<? extends Job> collection, @NotNull Continuation<? super Unit> continuation) {
        AwaitKt$joinAll$3 awaitKt$joinAll$3;
        Object coroutine_suspended;
        int i;
        Iterable iterable;
        Iterator it2;
        Object obj;
        Iterable iterable2;
        if (continuation instanceof AwaitKt$joinAll$3) {
            awaitKt$joinAll$3 = (AwaitKt$joinAll$3) continuation;
            int i2 = awaitKt$joinAll$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$3.label = i2 - Integer.MIN_VALUE;
                Object obj2 = awaitKt$joinAll$3.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = awaitKt$joinAll$3.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    obj = coroutine_suspended;
                    iterable2 = collection;
                    it2 = collection.iterator();
                    iterable = iterable2;
                } else if (i == 1) {
                    Job job = (Job) awaitKt$joinAll$3.L$4;
                    Object obj3 = awaitKt$joinAll$3.L$3;
                    it2 = (Iterator) awaitKt$joinAll$3.L$2;
                    iterable2 = (Iterable) awaitKt$joinAll$3.L$1;
                    iterable = (Collection) awaitKt$joinAll$3.L$0;
                    ResultKt.throwOnFailure(obj2);
                    obj = coroutine_suspended;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Job job2 = (Job) next;
                    awaitKt$joinAll$3.L$0 = iterable;
                    awaitKt$joinAll$3.L$1 = iterable2;
                    awaitKt$joinAll$3.L$2 = it2;
                    awaitKt$joinAll$3.L$3 = next;
                    awaitKt$joinAll$3.L$4 = job2;
                    awaitKt$joinAll$3.label = 1;
                    if (job2.join(awaitKt$joinAll$3) == obj) {
                        return obj;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        awaitKt$joinAll$3 = new AwaitKt$joinAll$3(continuation);
        Object obj22 = awaitKt$joinAll$3.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = awaitKt$joinAll$3.label;
        if (i != 0) {
        }
        while (it2.hasNext()) {
        }
        return Unit.INSTANCE;
    }
}
