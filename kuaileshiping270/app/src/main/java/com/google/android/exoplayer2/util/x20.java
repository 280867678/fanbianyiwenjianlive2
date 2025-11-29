package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes5.dex */
public final class x20 {
    public static final int OooO00o = OooO0Oo(Throwable.class, -1);
    public static final ReentrantReadWriteLock OooO0O0 = new ReentrantReadWriteLock();
    public static final WeakHashMap<Class<? extends Throwable>, AbstractC2015wv<Throwable, Throwable>> OooO0OO = new WeakHashMap<>();

    /* loaded from: classes5.dex */
    public static final class OooO<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C1335du.OooO00o(Integer.valueOf(((Constructor) t2).getParameterTypes().length), Integer.valueOf(((Constructor) t).getParameterTypes().length));
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(Constructor constructor) {
            super(1);
            this.OooO0Oo = constructor;
        }

        /* renamed from: OooO0O0 */
        public final Throwable invoke(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                newInstance = this.OooO0Oo.newInstance(th.getMessage(), th);
            } catch (Throwable th2) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th2);
                C1831rs.OooO00o(obj);
            }
            if (newInstance != null) {
                obj = (Throwable) newInstance;
                C1831rs.OooO00o(obj);
                if (C1831rs.OooO0OO(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Constructor constructor) {
            super(1);
            this.OooO0Oo = constructor;
        }

        /* renamed from: OooO0O0 */
        public final Throwable invoke(Throwable th) {
            Object obj;
            Object newInstance;
            try {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                newInstance = this.OooO0Oo.newInstance(th);
            } catch (Throwable th2) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th2);
                C1831rs.OooO00o(obj);
            }
            if (newInstance != null) {
                obj = (Throwable) newInstance;
                C1831rs.OooO00o(obj);
                if (C1831rs.OooO0OO(obj)) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(Constructor constructor) {
            super(1);
            this.OooO0Oo = constructor;
        }

        /* renamed from: OooO0O0 */
        public final Throwable invoke(Throwable th) {
            Throwable th2;
            Object newInstance;
            try {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                newInstance = this.OooO0Oo.newInstance(th.getMessage());
            } catch (Throwable th3) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                Object OooO00o = C1868ss.OooO00o(th3);
                C1831rs.OooO00o(OooO00o);
                th2 = OooO00o;
            }
            if (newInstance != null) {
                Throwable th4 = (Throwable) newInstance;
                th4.initCause(th);
                C1831rs.OooO00o(th4);
                th2 = th4;
                boolean OooO0OO = C1831rs.OooO0OO(th2);
                Object obj = th2;
                if (OooO0OO) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC2015wv<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(Constructor constructor) {
            super(1);
            this.OooO0Oo = constructor;
        }

        /* renamed from: OooO0O0 */
        public final Throwable invoke(Throwable th) {
            Throwable th2;
            Object newInstance;
            try {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                newInstance = this.OooO0Oo.newInstance(new Object[0]);
            } catch (Throwable th3) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                Object OooO00o = C1868ss.OooO00o(th3);
                C1831rs.OooO00o(OooO00o);
                th2 = OooO00o;
            }
            if (newInstance != null) {
                Throwable th4 = (Throwable) newInstance;
                th4.initCause(th);
                C1831rs.OooO00o(th4);
                th2 = th4;
                boolean OooO0OO = C1831rs.OooO0OO(th2);
                Object obj = th2;
                if (OooO0OO) {
                    obj = null;
                }
                return (Throwable) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC2015wv {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(1);
        }

        /* renamed from: OooO0O0 */
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooOO0O extends AbstractC1943uw implements AbstractC2015wv {
        public static final OooOO0O OooO0Oo = new OooOO0O();

        public OooOO0O() {
            super(1);
        }

        /* renamed from: OooO0O0 */
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    public static final AbstractC2015wv<Throwable, Throwable> OooO00o(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new OooO0o(constructor);
        }
        if (length == 1) {
            Class<?> cls = parameterTypes[0];
            if (C1907tw.OooO00o(cls, Throwable.class)) {
                return new OooO0O0(constructor);
            }
            if (C1907tw.OooO00o(cls, String.class)) {
                return new OooO0OO(constructor);
            }
        } else if (length == 2 && C1907tw.OooO00o(parameterTypes[0], String.class) && C1907tw.OooO00o(parameterTypes[1], Throwable.class)) {
            return new OooO00o(constructor);
        }
        return null;
    }

    public static final int OooO0O0(Class<?> cls, int i) {
        do {
            int i2 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    public static /* synthetic */ int OooO0OO(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return OooO0O0(cls, i);
    }

    public static final int OooO0Oo(Class<?> cls, int i) {
        Object obj;
        C1548jv.OooO0OO(cls);
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = Integer.valueOf(OooO0OO(cls, 0, 1, null));
            C1831rs.OooO00o(obj);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(th);
            C1831rs.OooO00o(obj);
        }
        obj = Integer.valueOf(i);
        if (C1831rs.OooO0OO(obj)) {
        }
        return ((Number) obj).intValue();
    }

    public static final <E extends Throwable> E OooO0o0(E e) {
        Object obj;
        ReentrantReadWriteLock.ReadLock readLock;
        int readHoldCount;
        ReentrantReadWriteLock.WriteLock writeLock;
        Object obj2 = null;
        if (e instanceof AbstractC1802qz) {
            try {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                obj = ((AbstractC1802qz) e).OooO00o();
                C1831rs.OooO00o(obj);
            } catch (Throwable th) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th);
                C1831rs.OooO00o(obj);
            }
            if (!C1831rs.OooO0OO(obj)) {
                obj2 = obj;
            }
            return (E) obj2;
        }
        ReentrantReadWriteLock.ReadLock readLock2 = OooO0O0.readLock();
        readLock2.lock();
        try {
            AbstractC2015wv<Throwable, Throwable> wvVar = OooO0OO.get(e.getClass());
            if (wvVar != null) {
                return (E) wvVar.invoke(e);
            }
            int i = 0;
            if (OooO00o != OooO0Oo(e.getClass(), 0)) {
                ReentrantReadWriteLock reentrantReadWriteLock = OooO0O0;
                readLock = reentrantReadWriteLock.readLock();
                readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    readLock.unlock();
                }
                writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    OooO0OO.put(e.getClass(), OooOO0.OooO0Oo);
                    C2122zs zsVar = C2122zs.OooO00o;
                    return null;
                } finally {
                    while (i < readHoldCount) {
                        readLock.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            } else {
                Iterator it = C1406ft.OooOO0(e.getClass().getConstructors(), new OooO()).iterator();
                AbstractC2015wv<Throwable, Throwable> wvVar2 = null;
                while (it.hasNext() && (wvVar2 = OooO00o((Constructor) it.next())) == null) {
                }
                ReentrantReadWriteLock reentrantReadWriteLock2 = OooO0O0;
                readLock = reentrantReadWriteLock2.readLock();
                readHoldCount = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    readLock.unlock();
                }
                writeLock = reentrantReadWriteLock2.writeLock();
                writeLock.lock();
                try {
                    OooO0OO.put(e.getClass(), wvVar2 != null ? wvVar2 : OooOO0O.OooO0Oo);
                    C2122zs zsVar2 = C2122zs.OooO00o;
                    while (i < readHoldCount) {
                        readLock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    if (wvVar2 != null) {
                        return (E) wvVar2.invoke(e);
                    }
                    return null;
                } finally {
                    while (i < readHoldCount) {
                        readLock.lock();
                        i++;
                    }
                    writeLock.unlock();
                }
            }
        } finally {
            readLock2.unlock();
        }
    }
}
