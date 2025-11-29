package tencent.p465o7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.r */
/* loaded from: classes.dex */
public final class C3921r implements Iterator {

    /* renamed from: a */
    public int f16039a = 0;

    /* renamed from: b */
    public final /* synthetic */ C3951t f16040b;

    public C3921r(C3951t tVar) {
        this.f16040b = tVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16039a < this.f16040b.f16081a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.f16039a;
        if (i < this.f16040b.f16081a.length()) {
            this.f16039a = i + 1;
            return new C3951t(String.valueOf(i));
        }
        throw new NoSuchElementException();
    }
}
