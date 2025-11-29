package p063c.p118i.p182b.p183a;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.a.a */
/* loaded from: classes.dex */
abstract class AbstractC2615a<T> implements Iterator<T> {

    /* renamed from: a */
    private EnumC2617b f11974a = EnumC2617b.NOT_READY;
    @NullableDecl

    /* renamed from: b */
    private T f11975b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2616a {

        /* renamed from: a */
        static final /* synthetic */ int[] f11976a;

        static {
            int[] iArr = new int[EnumC2617b.values().length];
            f11976a = iArr;
            try {
                iArr[EnumC2617b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11976a[EnumC2617b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC2617b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: c */
    private boolean m13039c() {
        this.f11974a = EnumC2617b.FAILED;
        this.f11975b = mo9407a();
        if (this.f11974a != EnumC2617b.DONE) {
            this.f11974a = EnumC2617b.READY;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    protected abstract T mo9407a();

    /* JADX INFO: Access modifiers changed from: protected */
    @CanIgnoreReturnValue
    @NullableDecl
    /* renamed from: b */
    public final T mo9408b() {
        this.f11974a = EnumC2617b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2627g.m13066m(this.f11974a != EnumC2617b.FAILED);
        int i = C2616a.f11976a[this.f11974a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            return m13039c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f11974a = EnumC2617b.NOT_READY;
            T t = this.f11975b;
            this.f11975b = null;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
