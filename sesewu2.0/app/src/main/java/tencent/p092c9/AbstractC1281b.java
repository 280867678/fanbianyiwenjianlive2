package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* compiled from: AbstractIterator.java */
/* renamed from: tencent.c9.b */
/* loaded from: classes.dex */
public abstract class AbstractC1281b<T> extends UnmodifiableIterator<T> {

    /* renamed from: a */
    public EnumC1282a f6660a = EnumC1282a.NOT_READY;
    @NullableDecl

    /* renamed from: b */
    public T f6661b;

    /* compiled from: AbstractIterator.java */
    /* renamed from: tencent.c9.b$a */
    /* loaded from: classes.dex */
    public enum EnumC1282a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final boolean hasNext() {
        T t;
        EnumC1282a aVar = this.f6660a;
        EnumC1282a aVar2 = EnumC1282a.FAILED;
        if (aVar != aVar2) {
            int ordinal = aVar.ordinal();
            if (ordinal == 0) {
                return true;
            }
            if (ordinal == 2) {
                return false;
            }
            EnumC1282a aVar3 = EnumC1282a.DONE;
            this.f6660a = aVar2;
            C1328t0 t0Var = (C1328t0) this;
            while (true) {
                if (!t0Var.f6754c.hasNext()) {
                    t0Var.f6660a = aVar3;
                    t = null;
                    break;
                }
                t = (T) t0Var.f6754c.next();
                if (t0Var.this$0.f6758b.contains(t)) {
                    break;
                }
            }
            this.f6661b = t;
            if (this.f6660a == aVar3) {
                return false;
            }
            this.f6660a = EnumC1282a.READY;
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final T next() {
        if (hasNext()) {
            this.f6660a = EnumC1282a.NOT_READY;
            T t = this.f6661b;
            this.f6661b = null;
            return t;
        }
        throw new NoSuchElementException();
    }
}
