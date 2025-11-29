package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a*\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002\u001a1\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00072\u0014\b\u0004\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0006H\b\u001a!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00052\u0006\u0010\u0011\u001a\u0002H\u0010H\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0010\u001a\u0018\u0010\u0015\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\u0002\n\u0000\"4\u0010\u0002\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00070\u0003X\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00062\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006¨\u0006\u0018"}, d2 = {"cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "throwableFields", "", "createConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", "E", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class ExceptionsConstuctorKt {
    private static final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors = new WeakHashMap();
    private static final int throwableFields = fieldsCountOrDefault(Throwable.class, -1);

    @Nullable
    public static final <E extends Throwable> E tryCopyException(@NotNull E e) {
        E e2 = null;
        if (e instanceof CopyableThrowable) {
            Companion companion;
            try {
                companion = Result.Companion;
                e = Result.constructor-impl(((CopyableThrowable) e).createCopy());
            } catch (E e3) {
                companion = Result.Companion;
                e3 = Result.constructor-impl(ResultKt.createFailure(e3));
            }
            if (Result.isFailure-impl(e3)) {
                e3 = null;
            }
            return (Throwable) e3;
        }
        ReadLock readLock = cacheLock.readLock();
        readLock.lock();
        try {
            Function1 function1 = (Function1) exceptionCtors.get(e3.getClass());
            if (function1 != null) {
                return (Throwable) function1.invoke(e3);
            }
            int i = 0;
            ReentrantReadWriteLock reentrantReadWriteLock;
            int i2;
            WriteLock writeLock;
            if (throwableFields != fieldsCountOrDefault(e3.getClass(), 0)) {
                reentrantReadWriteLock = cacheLock;
                ReadLock readLock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (i2 = 0; i2 < readHoldCount; i2++) {
                    readLock2.unlock();
                }
                writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    exceptionCtors.put(e3.getClass(), ExceptionsConstuctorKt$tryCopyException$4$1.INSTANCE);
                    e3 = Unit.INSTANCE;
                    while (i < readHoldCount) {
                        readLock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return null;
                } catch (Throwable th) {
                    while (i < readHoldCount) {
                        readLock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            } else {
                function1 = null;
                for (Constructor createConstructor : ArraysKt___ArraysKt.sortedWith(e3.getClass().getConstructors(), new ExceptionsConstuctorKt$tryCopyException$$inlined$sortedByDescending$1())) {
                    function1 = createConstructor(createConstructor);
                    if (function1 != null) {
                        break;
                    }
                }
                reentrantReadWriteLock = cacheLock;
                ReadLock readLock3 = reentrantReadWriteLock.readLock();
                i2 = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i3 = 0; i3 < i2; i3++) {
                    readLock3.unlock();
                }
                writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    exceptionCtors.put(e3.getClass(), function1 != null ? function1 : ExceptionsConstuctorKt$tryCopyException$5$1.INSTANCE);
                    Unit unit = Unit.INSTANCE;
                    while (i < i2) {
                        readLock3.lock();
                        i++;
                    }
                    writeLock.unlock();
                    if (function1 != null) {
                        e2 = (Throwable) function1.invoke(e3);
                    }
                    return e2;
                } catch (Throwable th2) {
                    while (i < i2) {
                        readLock3.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    private static final Function1<Throwable, Throwable> createConstructor(Constructor<?> constructor) {
        Class[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$4(constructor);
        }
        if (length == 1) {
            Object obj = parameterTypes[0];
            if (Intrinsics.areEqual(obj, (Object) Throwable.class)) {
                return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$2(constructor);
            }
            if (Intrinsics.areEqual(obj, (Object) String.class)) {
                return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$3(constructor);
            }
            return null;
        } else if (length != 2) {
            return null;
        } else {
            if (Intrinsics.areEqual(parameterTypes[0], (Object) String.class) && Intrinsics.areEqual(parameterTypes[1], (Object) Throwable.class)) {
                return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$1(constructor);
            }
            return null;
        }
    }

    private static final Function1<Throwable, Throwable> safeCtor(Function1<? super Throwable, ? extends Throwable> function1) {
        return new ExceptionsConstuctorKt$safeCtor$1(function1);
    }

    private static final int fieldsCountOrDefault(@NotNull Class<?> cls, int i) {
        JvmClassMappingKt.getKotlinClass(cls);
        Companion companion;
        try {
            companion = Result.Companion;
            cls = Result.constructor-impl(Integer.valueOf(fieldsCount$default(cls, 0, 1, null)));
        } catch (Class<?> cls2) {
            companion = Result.Companion;
            cls2 = Result.constructor-impl(ResultKt.createFailure(cls2));
        }
        i = Integer.valueOf(i);
        if (Result.isFailure-impl(cls2)) {
            cls2 = i;
        }
        return ((Number) cls2).intValue();
    }

    static /* synthetic */ int fieldsCount$default(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return fieldsCount(cls, i);
    }

    private static final int fieldsCount(@NotNull Class<?> cls, int i) {
        while (true) {
            int i2 = 0;
            for (Field modifiers : cls.getDeclaredFields()) {
                if ((Modifier.isStatic(modifiers.getModifiers()) ^ 1) != 0) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
            if (cls == null) {
                return i;
            }
        }
    }
}
