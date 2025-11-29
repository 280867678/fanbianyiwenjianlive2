package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004\"\b\u0012\u0004\u0012\u0002H\u00020\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\fH@ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\n0\fH@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"awaitAll", "", "T", "deferreds", "", "Lkotlinx/coroutines/Deferred;", "([Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinAll", "", "jobs", "Lkotlinx/coroutines/Job;", "([Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class AwaitKt {
    @Nullable
    public static final <T> Object awaitAll(@NotNull Deferred<? extends T>[] deferredArr, @NotNull Continuation<? super List<? extends T>> continuation) {
        Continuation continuation2;
        Continuation<? super List<? extends T>> coroutine_suspended;
        int i;
        if (continuation instanceof AwaitKt$awaitAll$1) {
            continuation2 = (AwaitKt$awaitAll$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    if ((deferredArr.length != null ? true : null) == null) {
                        deferredArr = CollectionsKt__CollectionsKt.emptyList();
                        return deferredArr;
                    }
                    continuation = new AwaitAll(deferredArr);
                    continuation2.L$0 = deferredArr;
                    continuation2.label = 1;
                    continuation = continuation.await(continuation2);
                    if (continuation == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 1) {
                    Deferred[] deferredArr2 = (Deferred[]) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferredArr = (List) continuation;
                return deferredArr;
            }
        }
        continuation2 = new AwaitKt$awaitAll$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            if (deferredArr.length != null) {
            }
            if ((deferredArr.length != null ? true : null) == null) {
                continuation = new AwaitAll(deferredArr);
                continuation2.L$0 = deferredArr;
                continuation2.label = 1;
                continuation = continuation.await(continuation2);
                if (continuation == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            deferredArr = CollectionsKt__CollectionsKt.emptyList();
            return deferredArr;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Deferred[] deferredArr22 = (Deferred[]) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        deferredArr = (List) continuation;
        return deferredArr;
    }

    @Nullable
    public static final <T> Object awaitAll(@NotNull Collection<? extends Deferred<? extends T>> collection, @NotNull Continuation<? super List<? extends T>> continuation) {
        Continuation continuation2;
        Continuation<? super List<? extends T>> coroutine_suspended;
        int i;
        if (continuation instanceof AwaitKt$awaitAll$2) {
            continuation2 = (AwaitKt$awaitAll$2) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    if (collection.isEmpty() == null) {
                        collection = CollectionsKt__CollectionsKt.emptyList();
                        return collection;
                    }
                    continuation = collection.toArray(new Deferred[null]);
                    if (continuation == null) {
                        AwaitAll awaitAll = new AwaitAll((Deferred[]) continuation);
                        continuation2.L$0 = collection;
                        continuation2.label = 1;
                        continuation = awaitAll.await(continuation2);
                        if (continuation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                } else if (i != 1) {
                    collection = continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (List) continuation;
                return collection;
            }
        }
        continuation2 = new AwaitKt$awaitAll$2(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            if (collection.isEmpty() == null) {
                continuation = collection.toArray(new Deferred[null]);
                if (continuation == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                AwaitAll awaitAll2 = new AwaitAll((Deferred[]) continuation);
                continuation2.L$0 = collection;
                continuation2.label = 1;
                continuation = awaitAll2.await(continuation2);
                if (continuation == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            collection = CollectionsKt__CollectionsKt.emptyList();
            return collection;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            collection = continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        collection = (List) continuation;
        return collection;
    }

    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object joinAll(@org.jetbrains.annotations.NotNull kotlinx.coroutines.Job[] r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r8 instanceof kotlinx.coroutines.AwaitKt$joinAll$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r8;
        r0 = (kotlinx.coroutines.AwaitKt$joinAll$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.AwaitKt$joinAll$1;
        r0.<init>(r8);
    L_0x0018:
        r8 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x004d;
    L_0x0023:
        if (r2 != r3) goto L_0x0045;
    L_0x0025:
        r7 = r0.L$4;
        r7 = (kotlinx.coroutines.Job) r7;
        r7 = r0.L$3;
        r7 = (kotlinx.coroutines.Job) r7;
        r7 = r0.I$1;
        r2 = r0.I$0;
        r4 = r0.L$2;
        r4 = (kotlinx.coroutines.Job[]) r4;
        r5 = r0.L$1;
        r5 = (kotlinx.coroutines.Job[]) r5;
        r6 = r0.L$0;
        r6 = (kotlinx.coroutines.Job[]) r6;
        kotlin.ResultKt.throwOnFailure(r8);
        r8 = r4;
        r4 = r5;
        r5 = r1;
        r1 = r6;
        goto L_0x0073;
    L_0x0045:
        r7 = new java.lang.IllegalStateException;
        r8 = "call to 'resume' before 'invoke' with coroutine";
        r7.<init>(r8);
        throw r7;
    L_0x004d:
        kotlin.ResultKt.throwOnFailure(r8);
        r8 = r7.length;
        r2 = 0;
        r4 = r7;
        r2 = r8;
        r5 = r1;
        r8 = r4;
        r1 = r8;
        r7 = 0;
    L_0x0058:
        if (r7 >= r2) goto L_0x0075;
    L_0x005a:
        r6 = r8[r7];
        r0.L$0 = r1;
        r0.L$1 = r4;
        r0.L$2 = r8;
        r0.I$0 = r2;
        r0.I$1 = r7;
        r0.L$3 = r6;
        r0.L$4 = r6;
        r0.label = r3;
        r6 = r6.join(r0);
        if (r6 != r5) goto L_0x0073;
    L_0x0072:
        return r5;
    L_0x0073:
        r7 = r7 + r3;
        goto L_0x0058;
    L_0x0075:
        r7 = kotlin.Unit.INSTANCE;
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.AwaitKt.joinAll(kotlinx.coroutines.Job[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final Object joinAll(@NotNull Collection<? extends Job> collection, @NotNull Continuation<? super Unit> continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        Object obj;
        if (continuation instanceof AwaitKt$joinAll$3) {
            continuation2 = (AwaitKt$joinAll$3) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    obj = coroutine_suspended;
                    coroutine_suspended = collection;
                    collection = collection.iterator();
                    continuation = coroutine_suspended;
                } else if (i != 1) {
                    Job job = (Job) continuation2.L$4;
                    collection = continuation2.L$3;
                    collection = (Iterator) continuation2.L$2;
                    Iterable iterable = (Iterable) continuation2.L$1;
                    Collection collection2 = (Collection) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    continuation = collection2;
                    Iterable iterable2 = iterable;
                    obj = coroutine_suspended;
                    coroutine_suspended = iterable2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                while (collection.hasNext()) {
                    Job job2;
                    Object next = collection.next();
                    job2 = (Job) next;
                    continuation2.L$0 = continuation;
                    continuation2.L$1 = coroutine_suspended;
                    continuation2.L$2 = collection;
                    continuation2.L$3 = next;
                    continuation2.L$4 = job2;
                    continuation2.label = 1;
                    if (job2.join(continuation2) == obj) {
                        return obj;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        continuation2 = new AwaitKt$joinAll$3(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            obj = coroutine_suspended;
            coroutine_suspended = collection;
            collection = collection.iterator();
            continuation = coroutine_suspended;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Job job3 = (Job) continuation2.L$4;
            collection = continuation2.L$3;
            collection = (Iterator) continuation2.L$2;
            Iterable iterable3 = (Iterable) continuation2.L$1;
            Collection collection22 = (Collection) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            continuation = collection22;
            Iterable iterable22 = iterable3;
            obj = coroutine_suspended;
            coroutine_suspended = iterable22;
        }
        while (collection.hasNext()) {
            Object next2 = collection.next();
            job2 = (Job) next2;
            continuation2.L$0 = continuation;
            continuation2.L$1 = coroutine_suspended;
            continuation2.L$2 = collection;
            continuation2.L$3 = next2;
            continuation2.L$4 = job2;
            continuation2.label = 1;
            if (job2.join(continuation2) == obj) {
                return obj;
            }
        }
        return Unit.INSTANCE;
    }
}
