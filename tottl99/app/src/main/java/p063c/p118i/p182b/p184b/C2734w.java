package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2626f;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.w */
/* loaded from: classes.dex */
public final class C2734w {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.w$a */
    /* loaded from: classes.dex */
    public static class C2735a extends AbstractC2726s0<T> {

        /* renamed from: a */
        boolean f12136a;

        /* renamed from: b */
        final /* synthetic */ Object f12137b;

        C2735a(Object obj) {
            this.f12137b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f12136a;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f12136a) {
                this.f12136a = true;
                return this.f12137b;
            }
            throw new NoSuchElementException();
        }
    }

    /* renamed from: c.i.b.b.w$b */
    /* loaded from: classes.dex */
    public static final class C2736b<T> extends AbstractC2636a<T> {

        /* renamed from: c */
        static final AbstractC2731t0<Object> f12138c = new C2736b(new Object[0], 0, 0, 0);

        /* renamed from: d */
        private final T[] f12139d;

        /* renamed from: e */
        private final int f12140e;

        C2736b(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f12139d = tArr;
            this.f12140e = i;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2636a
        /* renamed from: a */
        protected T mo9425a(int i) {
            return this.f12139d[this.f12140e + i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.w$c */
    /* loaded from: classes.dex */
    public enum EnumC2737c implements Iterator<Object> {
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
            C2681h.m13191c(false);
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: a */
    public static <T> boolean m13409a(Collection<T> collection, Iterator<? extends T> it) {
        C2627g.m13062i(collection);
        C2627g.m13062i(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    /* renamed from: b */
    public static void m13410b(Iterator<?> it) {
        C2627g.m13062i(it);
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
    public static boolean m13411c(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C2626f.m13052a(it.next(), it2.next())) {
                return false;
            }
            while (it.hasNext()) {
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: d */
    public static <T> AbstractC2726s0<T> m13412d() {
        return m13413e();
    }

    /* renamed from: e */
    static <T> AbstractC2731t0<T> m13413e() {
        return (AbstractC2731t0<T>) C2736b.f12138c;
    }

    /* renamed from: f */
    public static <T> Iterator<T> m13414f() {
        return EnumC2737c.INSTANCE;
    }

    /* renamed from: g */
    public static <T> T m13415g(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @NullableDecl
    /* renamed from: h */
    public static <T> T m13416h(Iterator<T> it) {
        if (it.hasNext()) {
            T next = it.next();
            it.remove();
            return next;
        }
        return null;
    }

    @CanIgnoreReturnValue
    /* renamed from: i */
    public static boolean m13417i(Iterator<?> it, Collection<?> collection) {
        C2627g.m13062i(collection);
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
    public static <T> AbstractC2726s0<T> m13418j(@NullableDecl T t) {
        return new C2735a(t);
    }

    /* renamed from: k */
    public static String m13419k(Iterator<?> it) {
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
