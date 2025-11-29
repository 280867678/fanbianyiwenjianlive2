package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.w */
/* loaded from: classes.dex */
public final class C2776w {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.w$a */
    /* loaded from: classes.dex */
    public static class C2777a extends AbstractC2768s0<T> {

        /* renamed from: a */
        boolean f12170a;

        /* renamed from: b */
        final /* synthetic */ Object f12171b;

        C2777a(Object obj) {
            this.f12171b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f12170a;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f12170a) {
                this.f12170a = true;
                return this.f12171b;
            }
            throw new NoSuchElementException();
        }
    }

    /* renamed from: c.j.b.b.w$b */
    /* loaded from: classes.dex */
    public static final class C2778b<T> extends AbstractC2678a<T> {

        /* renamed from: c */
        static final AbstractC2773t0<Object> f12172c = new C2778b(new Object[0], 0, 0, 0);

        /* renamed from: d */
        private final T[] f12173d;

        /* renamed from: e */
        private final int f12174e;

        C2778b(T[] tArr, int i, int i2, int i3) {
            super(i2, i3);
            this.f12173d = tArr;
            this.f12174e = i;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2678a
        /* renamed from: a */
        protected T mo17127a(int i) {
            return this.f12173d[this.f12174e + i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.w$c */
    /* loaded from: classes.dex */
    public enum EnumC2779c implements Iterator<Object> {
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
            C2723h.m17294c(false);
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: a */
    public static <T> boolean m17138a(Collection<T> collection, Iterator<? extends T> it) {
        C2669g.m17393i(collection);
        C2669g.m17393i(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    /* renamed from: b */
    public static void m17137b(Iterator<?> it) {
        C2669g.m17393i(it);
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
    public static boolean m17136c(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C2668f.m17403a(it.next(), it2.next())) {
                return false;
            }
            while (it.hasNext()) {
            }
        }
        return !it2.hasNext();
    }

    /* renamed from: d */
    public static <T> AbstractC2768s0<T> m17135d() {
        return m17134e();
    }

    /* renamed from: e */
    static <T> AbstractC2773t0<T> m17134e() {
        return (AbstractC2773t0<T>) C2778b.f12172c;
    }

    /* renamed from: f */
    public static <T> Iterator<T> m17133f() {
        return EnumC2779c.INSTANCE;
    }

    /* renamed from: g */
    public static <T> T m17132g(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    @NullableDecl
    /* renamed from: h */
    public static <T> T m17131h(Iterator<T> it) {
        if (it.hasNext()) {
            T next = it.next();
            it.remove();
            return next;
        }
        return null;
    }

    @CanIgnoreReturnValue
    /* renamed from: i */
    public static boolean m17130i(Iterator<?> it, Collection<?> collection) {
        C2669g.m17393i(collection);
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
    public static <T> AbstractC2768s0<T> m17129j(@NullableDecl T t) {
        return new C2777a(t);
    }

    /* renamed from: k */
    public static String m17128k(Iterator<?> it) {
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
