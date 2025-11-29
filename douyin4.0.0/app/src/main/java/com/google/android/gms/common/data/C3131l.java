package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.NoSuchElementException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.l */
/* loaded from: classes.dex */
public class C3131l<T> extends C3121c<T> {

    /* renamed from: c */
    private T f21342c;

    public C3131l(AbstractC3120b<T> bVar) {
        super(bVar);
    }

    @Override // com.google.android.gms.common.data.C3121c, java.util.Iterator
    public T next() {
        if (hasNext()) {
            this.f21331b++;
            if (this.f21331b == 0) {
                this.f21342c = this.f21330a.mo21797a(0);
                T t = this.f21342c;
                if (!(t instanceof C3125f)) {
                    String valueOf = String.valueOf(t.getClass());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
                    sb.append("DataBuffer reference of type ");
                    sb.append(valueOf);
                    sb.append(" is not movable");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                ((C3125f) this.f21342c).m21818a(this.f21331b);
            }
            return this.f21342c;
        }
        int i = this.f21331b;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Cannot advance the iterator beyond ");
        sb2.append(i);
        throw new NoSuchElementException(sb2.toString());
    }
}
