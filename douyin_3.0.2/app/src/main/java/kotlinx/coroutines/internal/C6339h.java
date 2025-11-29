package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmClassMapping;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CopyableThrowable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ExceptionsConstuctor.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a*\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0002\u001a1\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00072\u0014\b\u0004\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0006H\u0082\b\u001a!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00052\u0006\u0010\u0011\u001a\u0002H\u0010H\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0082\u0010\u001a\u0018\u0010\u0015\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"4\u0010\u0002\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006j\u0002`\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00062\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0006¨\u0006\u0018"}, m3936d2 = {"cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "throwableFields", "", "createConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", ExifInterface.f4742eg, "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.h */
/* loaded from: classes2.dex */
public final class C6339h {

    /* renamed from: a */
    private static final int f32545a = m2373a(Throwable.class, -1);

    /* renamed from: b */
    private static final ReentrantReadWriteLock f32546b = new ReentrantReadWriteLock();

    /* renamed from: c */
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> f32547c = new WeakHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4742eg, "", "it", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.h$b */
    /* loaded from: classes2.dex */
    public static final class C6341b extends Lambda implements Function1 {

        /* renamed from: a */
        public static final C6341b f32548a = new C6341b();

        C6341b() {
            super(1);
        }

        @Nullable
        /* renamed from: a */
        public final Void invoke(@NotNull Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExceptionsConstuctor.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4742eg, "", "it", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.h$c */
    /* loaded from: classes2.dex */
    public static final class C6342c extends Lambda implements Function1 {

        /* renamed from: a */
        public static final C6342c f32549a = new C6342c();

        C6342c() {
            super(1);
        }

        @Nullable
        /* renamed from: a */
        public final Void invoke(@NotNull Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <E extends Throwable> E m2371a(@NotNull E exception) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (exception instanceof CopyableThrowable) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m39008constructorimpl(((CopyableThrowable) exception).createCopy());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m39008constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m39014isFailureimpl(obj)) {
                obj = null;
            }
            return (E) ((Throwable) obj);
        }
        ReentrantReadWriteLock.ReadLock readLock = f32546b.readLock();
        readLock.lock();
        try {
            Function1<Throwable, Throwable> function1 = f32547c.get(exception.getClass());
            if (function1 != null) {
                return (E) function1.invoke(exception);
            }
            int i = 0;
            if (f32545a != m2373a(exception.getClass(), 0)) {
                ReentrantReadWriteLock reentrantReadWriteLock = f32546b;
                ReentrantReadWriteLock.ReadLock readLock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    readLock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    f32547c.put(exception.getClass(), C6341b.f32548a);
                    Unit unit = Unit.INSTANCE;
                    return null;
                } finally {
                    while (i < readHoldCount) {
                        readLock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            } else {
                Function1<Throwable, Throwable> function12 = null;
                Constructor<?>[] constructors = exception.getClass().getConstructors();
                Intrinsics.checkExpressionValueIsNotNull(constructors, "exception.javaClass.constructors");
                for (Constructor constructor : ArraysKt.sortedWith(constructors, new C6340a())) {
                    Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                    function12 = m2370a(constructor);
                    if (function12 != null) {
                        break;
                    }
                }
                ReentrantReadWriteLock reentrantReadWriteLock2 = f32546b;
                ReentrantReadWriteLock.ReadLock readLock3 = reentrantReadWriteLock2.readLock();
                int readHoldCount2 = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
                for (int i3 = 0; i3 < readHoldCount2; i3++) {
                    readLock3.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                writeLock2.lock();
                try {
                    f32547c.put(exception.getClass(), function12 != null ? function12 : C6342c.f32549a);
                    Unit unit2 = Unit.INSTANCE;
                    while (i < readHoldCount2) {
                        readLock3.lock();
                        i++;
                    }
                    writeLock2.unlock();
                    if (function12 != null) {
                        return (E) function12.invoke(exception);
                    }
                    return null;
                } finally {
                    while (i < readHoldCount2) {
                        readLock3.lock();
                        i++;
                    }
                    writeLock2.unlock();
                }
            }
        } finally {
            readLock.unlock();
        }
    }

    /* renamed from: a */
    private static final Function1<Throwable, Throwable> m2370a(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        switch (parameterTypes.length) {
            case 0:
                return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$4(constructor);
            case 1:
                Class<?> cls = parameterTypes[0];
                if (Intrinsics.areEqual(cls, Throwable.class)) {
                    return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$2(constructor);
                }
                if (Intrinsics.areEqual(cls, String.class)) {
                    return new ExceptionsConstuctorKt$createConstructor$$inlined$safeCtor$3(constructor);
                }
                return null;
            case 2:
                if (!Intrinsics.areEqual(parameterTypes[0], String.class) || !Intrinsics.areEqual(parameterTypes[1], Throwable.class)) {
                    return null;
                }
                return new ExceptionsConstuctor(constructor);
            default:
                return null;
        }
    }

    /* renamed from: a */
    private static final Function1<Throwable, Throwable> m2369a(Function1<? super Throwable, ? extends Throwable> function1) {
        return new ExceptionsConstuctorKt$safeCtor$1(function1);
    }

    /* renamed from: a */
    private static final int m2373a(@NotNull Class<?> cls, int i) {
        Object obj;
        JvmClassMapping.getKotlinClass(cls);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m39008constructorimpl(Integer.valueOf(m2372a(cls, 0, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m39008constructorimpl(ResultKt.createFailure(th));
        }
        obj = Integer.valueOf(i);
        if (Result.m39014isFailureimpl(obj)) {
        }
        return ((Number) obj).intValue();
    }

    /* renamed from: a */
    static /* synthetic */ int m2372a(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return m2368b(cls, i);
    }

    /* renamed from: b */
    private static final int m2368b(@NotNull Class<?> cls, int i) {
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkExpressionValueIsNotNull(declaredFields, "declaredFields");
            int i2 = 0;
            for (Field it : declaredFields) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (!Modifier.isStatic(it.getModifiers())) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.h$a */
    /* loaded from: classes2.dex */
    public static final class C6340a<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Constructor it = (Constructor) t2;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            Constructor it2 = (Constructor) t;
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            return ComparisonsKt.compareValues(Integer.valueOf(it.getParameterTypes().length), Integer.valueOf(it2.getParameterTypes().length));
        }
    }
}
