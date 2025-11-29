package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p046c.C2249f;
import java.util.Iterator;

/* renamed from: com.a.a.d.cd */
/* loaded from: classes2.dex */
public class C2316cd<T> extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final Iterator<? extends T> f4341a;

    /* renamed from: b */
    private final AbstractC2103bf<? super T> f4342b;

    public C2316cd(Iterator<? extends T> it2, AbstractC2103bf<? super T> bfVar) {
        this.f4341a = it2;
        this.f4342b = bfVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4341a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        return this.f4342b.mo68002a((T) this.f4341a.next());
    }
}
