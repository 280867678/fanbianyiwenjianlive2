package p063c.p118i.p182b.p183a;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.a.a */
/* loaded from: classes.dex */
abstract class AbstractC2633a<T> implements Iterator<T> {

    /* renamed from: a */
    private EnumC2635b f11980a = EnumC2635b.NOT_READY;
    @NullableDecl

    /* renamed from: b */
    private T f11981b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2634a {

        /* renamed from: a */
        static final /* synthetic */ int[] f11982a;

        static {
            int[] iArr = new int[EnumC2635b.values().length];
            f11982a = iArr;
            try {
                iArr[EnumC2635b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11982a[EnumC2635b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2635b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: c */
    private boolean m16404c() {
        this.f11980a = EnumC2635b.FAILED;
        this.f11981b = mo16372a();
        if (this.f11980a != EnumC2635b.DONE) {
            this.f11980a = EnumC2635b.READY;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    protected abstract T mo16372a();

    /* JADX INFO: Access modifiers changed from: protected */
    @CanIgnoreReturnValue
    @NullableDecl
    /* renamed from: b */
    public final T m16405b() {
        this.f11980a = EnumC2635b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2645g.m16382m(this.f11980a != EnumC2635b.FAILED);
        int i = C2634a.f11982a[this.f11980a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            return m16404c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f11980a = EnumC2635b.NOT_READY;
            T t = this.f11981b;
            this.f11981b = null;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
