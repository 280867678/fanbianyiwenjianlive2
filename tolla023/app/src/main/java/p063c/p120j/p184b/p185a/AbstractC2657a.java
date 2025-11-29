package p063c.p120j.p184b.p185a;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.a.a */
/* loaded from: classes.dex */
abstract class AbstractC2657a<T> implements Iterator<T> {

    /* renamed from: a */
    private EnumC2659b f12008a = EnumC2659b.NOT_READY;
    @NullableDecl

    /* renamed from: b */
    private T f12009b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2658a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12010a;

        static {
            int[] iArr = new int[EnumC2659b.values().length];
            f12010a = iArr;
            try {
                iArr[EnumC2659b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12010a[EnumC2659b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2659b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: c */
    private boolean m17411c() {
        this.f12008a = EnumC2659b.FAILED;
        this.f12009b = mo17379a();
        if (this.f12008a != EnumC2659b.DONE) {
            this.f12008a = EnumC2659b.READY;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    protected abstract T mo17379a();

    /* JADX INFO: Access modifiers changed from: protected */
    @CanIgnoreReturnValue
    @NullableDecl
    /* renamed from: b */
    public final T m17412b() {
        this.f12008a = EnumC2659b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2669g.m17389m(this.f12008a != EnumC2659b.FAILED);
        int i = C2658a.f12010a[this.f12008a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            return m17411c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f12008a = EnumC2659b.NOT_READY;
            T t = this.f12009b;
            this.f12009b = null;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
