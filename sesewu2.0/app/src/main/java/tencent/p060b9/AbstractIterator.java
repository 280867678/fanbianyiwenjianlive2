package tencent.p060b9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p060b9.C1050i;

/* renamed from: tencent.b9.a */
/* loaded from: classes.dex */
public abstract class AbstractIterator<T> implements Iterator<T> {

    /* renamed from: a */
    public EnumC1043a f5964a = EnumC1043a.NOT_READY;
    @NullableDecl

    /* renamed from: b */
    public T f5965b;

    /* compiled from: AbstractIterator.java */
    /* renamed from: tencent.b9.a$a */
    /* loaded from: classes.dex */
    public enum EnumC1043a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        T t;
        int a;
        EnumC1043a aVar = this.f5964a;
        EnumC1043a aVar2 = EnumC1043a.FAILED;
        if (aVar != aVar2) {
            int ordinal = aVar.ordinal();
            if (ordinal == 0) {
                return true;
            }
            if (ordinal != 2) {
                EnumC1043a aVar3 = EnumC1043a.DONE;
                this.f5964a = aVar2;
                C1050i.AbstractC1051a aVar4 = (C1050i.AbstractC1051a) this;
                int i = aVar4.f5987f;
                while (true) {
                    int i2 = aVar4.f5987f;
                    if (i2 == -1) {
                        aVar4.f5964a = aVar3;
                        t = null;
                        break;
                    }
                    Splitter gVar = (Splitter) aVar4;
                    a = gVar.this$0.f5980a.mo9708a(gVar.f5984c, i2);
                    if (a == -1) {
                        a = aVar4.f5984c.length();
                        aVar4.f5987f = -1;
                    } else {
                        aVar4.f5987f = a + 1;
                    }
                    int i3 = aVar4.f5987f;
                    if (i3 == i) {
                        int i4 = i3 + 1;
                        aVar4.f5987f = i4;
                        if (i4 > aVar4.f5984c.length()) {
                            aVar4.f5987f = -1;
                        }
                    } else {
                        while (i < a && aVar4.f5985d.mo9707b(aVar4.f5984c.charAt(i))) {
                            i++;
                        }
                        while (a > i) {
                            int i5 = a - 1;
                            if (!aVar4.f5985d.mo9707b(aVar4.f5984c.charAt(i5))) {
                                break;
                            }
                            a = i5;
                        }
                        if (!aVar4.f5986e || i != a) {
                            break;
                        }
                        i = aVar4.f5987f;
                    }
                }
                int i6 = aVar4.f5988g;
                if (i6 == 1) {
                    a = aVar4.f5984c.length();
                    aVar4.f5987f = -1;
                    while (a > i) {
                        int i7 = a - 1;
                        if (!aVar4.f5985d.mo9707b(aVar4.f5984c.charAt(i7))) {
                            break;
                        }
                        a = i7;
                    }
                } else {
                    aVar4.f5988g = i6 - 1;
                }
                t = (T) aVar4.f5984c.subSequence(i, a).toString();
                this.f5965b = t;
                if (this.f5964a != aVar3) {
                    this.f5964a = EnumC1043a.READY;
                    return true;
                }
            }
            return false;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f5964a = EnumC1043a.NOT_READY;
            T t = this.f5965b;
            this.f5965b = null;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
