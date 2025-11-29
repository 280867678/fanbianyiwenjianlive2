package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a9\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013H@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010\u0015\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0016H@ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\"$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b*\u0006\u0012\u0002\b\u00030\u00028FX\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"extensionReceiverParameter", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/KCallable;", "getExtensionReceiverParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "getExtensionReceiverParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "instanceParameter", "getInstanceParameter$annotations", "getInstanceParameter", "valueParameters", "", "getValueParameters$annotations", "getValueParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "callSuspend", "R", "args", "", "", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callSuspendBy", "", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findParameterByName", "name", "", "kotlin-reflection"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "KCallables")
public final class KCallables {
    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getExtensionReceiverParameter$annotations(KCallable kCallable) {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getInstanceParameter$annotations(KCallable kCallable) {
    }

    @SinceKotlin(version = "1.1")
    public static /* synthetic */ void getValueParameters$annotations(KCallable kCallable) {
    }

    @Nullable
    public static final KParameter getInstanceParameter(@NotNull KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$instanceParameter");
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        for (Object next : kCallable.getParameters()) {
            if ((((KParameter) next).getKind() == Kind.INSTANCE ? 1 : null) != null) {
                if (obj3 != null) {
                    break;
                }
                obj2 = next;
                obj3 = 1;
            }
        }
        if (obj3 != null) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    @Nullable
    public static final KParameter getExtensionReceiverParameter(@NotNull KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$extensionReceiverParameter");
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        for (Object next : kCallable.getParameters()) {
            if ((((KParameter) next).getKind() == Kind.EXTENSION_RECEIVER ? 1 : null) != null) {
                if (obj3 != null) {
                    break;
                }
                obj2 = next;
                obj3 = 1;
            }
        }
        if (obj3 != null) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    @NotNull
    public static final List<KParameter> getValueParameters(@NotNull KCallable<?> kCallable) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$valueParameters");
        kCallable = kCallable.getParameters();
        Object arrayList = new ArrayList();
        for (Object next : kCallable) {
            if ((((KParameter) next).getKind() == Kind.VALUE ? 1 : null) != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static final KParameter findParameterByName(@NotNull KCallable<?> kCallable, @NotNull String str) {
        Intrinsics.checkNotNullParameter(kCallable, "$this$findParameterByName");
        Intrinsics.checkNotNullParameter(str, "name");
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        for (Object next : kCallable.getParameters()) {
            if (Intrinsics.areEqual(((KParameter) next).getName(), (Object) str)) {
                if (obj2 != null) {
                    break;
                }
                obj2 = 1;
                obj3 = next;
            }
        }
        if (obj2 != null) {
            obj = obj3;
        }
        return (KParameter) obj;
    }

    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspend(@NotNull KCallable<? extends R> kCallable, @NotNull Object[] objArr, @NotNull Continuation<? super R> continuation) {
        Continuation continuation2;
        Continuation<? super R> coroutine_suspended;
        int i;
        if (continuation instanceof KCallables$callSuspend$1) {
            continuation2 = (KCallables$callSuspend$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    if (kCallable.isSuspend() == null) {
                        return kCallable.call(Arrays.copyOf(objArr, objArr.length));
                    }
                    if ((kCallable instanceof KFunction) == null) {
                        continuation2.L$0 = kCallable;
                        continuation2.L$1 = objArr;
                        continuation2.label = 1;
                        continuation = new SpreadBuilder(2);
                        continuation.addSpread(objArr);
                        continuation.add(continuation2);
                        continuation = kCallable.call(continuation.toArray(new Object[continuation.size()]));
                        if (continuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation2);
                        }
                        if (continuation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    continuation = new StringBuilder();
                    continuation.append("Cannot callSuspend on a property ");
                    continuation.append(kCallable);
                    continuation.append(": suspend properties are not supported yet");
                    throw new IllegalArgumentException(continuation.toString());
                } else if (i != 1) {
                    Object[] objArr2 = (Object[]) continuation2.L$1;
                    kCallable = continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (Intrinsics.areEqual(kCallable.getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) == null && kCallable.getReturnType().isMarkedNullable() == null) ? Unit.INSTANCE : continuation;
            }
        }
        continuation2 = new KCallables$callSuspend$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            if (kCallable.isSuspend() == null) {
                return kCallable.call(Arrays.copyOf(objArr, objArr.length));
            }
            if ((kCallable instanceof KFunction) == null) {
                continuation = new StringBuilder();
                continuation.append("Cannot callSuspend on a property ");
                continuation.append(kCallable);
                continuation.append(": suspend properties are not supported yet");
                throw new IllegalArgumentException(continuation.toString());
            }
            continuation2.L$0 = kCallable;
            continuation2.L$1 = objArr;
            continuation2.label = 1;
            continuation = new SpreadBuilder(2);
            continuation.addSpread(objArr);
            continuation.add(continuation2);
            continuation = kCallable.call(continuation.toArray(new Object[continuation.size()]));
            if (continuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation2);
            }
            if (continuation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Object[] objArr22 = (Object[]) continuation2.L$1;
            kCallable = continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        if (Intrinsics.areEqual(kCallable.getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) == null) {
        }
    }

    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspendBy(@NotNull KCallable<? extends R> kCallable, @NotNull Map<KParameter, ? extends Object> map, @NotNull Continuation<? super R> continuation) {
        Continuation continuation2;
        Continuation<? super R> coroutine_suspended;
        int i;
        KCallableImpl asKCallableImpl;
        if (continuation instanceof KCallables$callSuspendBy$1) {
            continuation2 = (KCallables$callSuspendBy$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    if (kCallable.isSuspend() == null) {
                        return kCallable.callBy(map);
                    }
                    if ((kCallable instanceof KFunction) == null) {
                        continuation = new ObjectRef();
                        asKCallableImpl = UtilKt.asKCallableImpl(kCallable);
                        if (asKCallableImpl == null) {
                            continuation.element = asKCallableImpl;
                            continuation2.L$0 = kCallable;
                            continuation2.L$1 = map;
                            continuation2.L$2 = continuation;
                            continuation2.label = 1;
                            continuation = ((KCallableImpl) continuation.element).callDefaultMethod$kotlin_reflection(map, continuation2);
                            if (continuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                DebugProbesKt.probeCoroutineSuspended(continuation2);
                            }
                            if (continuation == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        continuation = new StringBuilder();
                        continuation.append("This callable does not support a default call: ");
                        continuation.append(kCallable);
                        throw new KotlinReflectionInternalError(continuation.toString());
                    }
                    continuation = new StringBuilder();
                    continuation.append("Cannot callSuspendBy on a property ");
                    continuation.append(kCallable);
                    continuation.append(": suspend properties are not supported yet");
                    throw new IllegalArgumentException(continuation.toString());
                } else if (i != 1) {
                    ObjectRef objectRef = (ObjectRef) continuation2.L$2;
                    Map map2 = (Map) continuation2.L$1;
                    kCallable = continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (Intrinsics.areEqual(kCallable.getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) == null && kCallable.getReturnType().isMarkedNullable() == null) ? Unit.INSTANCE : continuation;
            }
        }
        continuation2 = new KCallables$callSuspendBy$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            if (kCallable.isSuspend() == null) {
                return kCallable.callBy(map);
            }
            if ((kCallable instanceof KFunction) == null) {
                continuation = new StringBuilder();
                continuation.append("Cannot callSuspendBy on a property ");
                continuation.append(kCallable);
                continuation.append(": suspend properties are not supported yet");
                throw new IllegalArgumentException(continuation.toString());
            }
            continuation = new ObjectRef();
            asKCallableImpl = UtilKt.asKCallableImpl(kCallable);
            if (asKCallableImpl == null) {
                continuation = new StringBuilder();
                continuation.append("This callable does not support a default call: ");
                continuation.append(kCallable);
                throw new KotlinReflectionInternalError(continuation.toString());
            }
            continuation.element = asKCallableImpl;
            continuation2.L$0 = kCallable;
            continuation2.L$1 = map;
            continuation2.L$2 = continuation;
            continuation2.label = 1;
            continuation = ((KCallableImpl) continuation.element).callDefaultMethod$kotlin_reflection(map, continuation2);
            if (continuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation2);
            }
            if (continuation == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ObjectRef objectRef2 = (ObjectRef) continuation2.L$2;
            Map map22 = (Map) continuation2.L$1;
            kCallable = continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        if (Intrinsics.areEqual(kCallable.getReturnType().getClassifier(), Reflection.getOrCreateKotlinClass(Unit.class)) == null) {
        }
    }
}
