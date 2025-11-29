package tencent.p465o7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.s */
/* loaded from: classes.dex */
public final class C3936s implements Iterator {

    /* renamed from: a */
    public int f16057a = 0;

    /* renamed from: b */
    public final /* synthetic */ C3951t f16058b;

    public C3936s(C3951t tVar) {
        this.f16058b = tVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16057a < this.f16058b.f16081a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.f16057a;
        C3951t tVar = this.f16058b;
        if (i < tVar.f16081a.length()) {
            String str = tVar.f16081a;
            this.f16057a = i + 1;
            return new C3951t(String.valueOf(str.charAt(i)));
        }
        throw new NoSuchElementException();
    }
}
