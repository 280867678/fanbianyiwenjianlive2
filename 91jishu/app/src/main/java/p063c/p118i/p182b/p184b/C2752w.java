package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.w */
/* loaded from: classes.dex */
public final class C2752w {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.w$a */
    /* loaded from: classes.dex */
    public static class C2753a extends AbstractC2744s0<T> {

        /* renamed from: a */
        boolean f12142a;

        /* renamed from: b */
        final /* synthetic */ Object f12143b;

        C2753a(Object obj) {
            this.f12143b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f12142a;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f12142a) {
                this.f12142a = true;
                return this.f12143b;
            }
            throw new NoSuchElementException();
        }
    }

    /* renamed from: c.i.b.b.w$b */
    /* loaded from: classes.dex */
    public static final class C2754b<T> extends AbstractC2654a<T> {

        /* renamed from: c */
        static final AbstractC2749t0<Object> f12144c = new C2754b(new Object[0], 0, 0, 0);

        /* renamed from: d */
        private final T[] f12145d;

        /* renamed from: e */
        private final int f12146e;

        C2754b(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f12145d = tArr;
            this.f12146e = i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2654a
        /* renamed from: a */
        protected T mo16120a(int i) {
            return this.f12145d[this.f12146e + i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.w$c */
    /* loaded from: classes.dex */
    public enum EnumC2755c implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C2699h.m16287c(false);
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: a */
    public static <T> boolean m16131a(Collection<T> collection, Iterator<? extends T> it) {
        C2645g.m16386i(collection);
        C2645g.m16386i(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    /* renamed from: b */
    public static void m16130b(Iterator<?> it) {
        C2645g.m16386i(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:3:0x0006  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m16129c(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C2644f.m16396a(it.next(), it2.next())) {
                return false;
            }
            while (it.hasNext()) {
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: d */
    public static <T> AbstractC2744s0<T> m16128d() {
        return m16127e();
    }

    /* renamed from: e */
    static <T> AbstractC2749t0<T> m16127e() {
        return (AbstractC2749t0<T>) C2754b.f12144c;
    }

    /* renamed from: f */
    public static <T> Iterator<T> m16126f() {
        return EnumC2755c.INSTANCE;
    }

    /* renamed from: g */
    public static <T> T m16125g(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @NullableDecl
    /* renamed from: h */
    public static <T> T m16124h(Iterator<T> it) {
        if (it.hasNext()) {
            T next = it.next();
            it.remove();
            return next;
        }
        return null;
    }

    @CanIgnoreReturnValue
    /* renamed from: i */
    public static boolean m16123i(Iterator<?> it, Collection<?> collection) {
        C2645g.m16386i(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: j */
    public static <T> AbstractC2744s0<T> m16122j(@NullableDecl T t) {
        return new C2753a(t);
    }

    /* renamed from: k */
    public static String m16121k(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            z = false;
            sb.append(it.next());
        }
        sb.append(']');
        return sb.toString();
    }
}
