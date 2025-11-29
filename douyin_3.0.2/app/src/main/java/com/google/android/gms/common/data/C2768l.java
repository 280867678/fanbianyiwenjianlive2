package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.NoSuchElementException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.l */
/* loaded from: classes.dex */
public class C2768l<T> extends C2758c<T> {

    /* renamed from: c */
    private T f19316c;

    public C2768l(AbstractC2757b<T> bVar) {
        super(bVar);
    }

    @Override // com.google.android.gms.common.data.C2758c, java.util.Iterator
    public T next() {
        if (hasNext()) {
            this.f19305b++;
            if (this.f19305b == 0) {
                this.f19316c = this.f19304a.mo19212a(0);
                T t = this.f19316c;
                if (!(t instanceof C2762f)) {
                    String valueOf = String.valueOf(t.getClass());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
                    sb.append("DataBuffer reference of type ");
                    sb.append(valueOf);
                    sb.append(" is not movable");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                ((C2762f) this.f19316c).m19233a(this.f19305b);
            }
            return this.f19316c;
        }
        int i = this.f19305b;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Cannot advance the iterator beyond ");
        sb2.append(i);
        throw new NoSuchElementException(sb2.toString());
    }
}
