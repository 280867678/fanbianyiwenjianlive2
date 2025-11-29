package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2094b;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.cg */
/* loaded from: classes2.dex */
public class C2319cg<T, R> extends AbstractC2243c<R> {

    /* renamed from: d */
    private final Iterator<? extends T> f4347d;

    /* renamed from: e */
    private final R f4348e;

    /* renamed from: f */
    private final AbstractC2094b<? super R, ? super T, ? extends R> f4349f;

    public C2319cg(Iterator<? extends T> it2, R r, AbstractC2094b<? super R, ? super T, ? extends R> bVar) {
        this.f4347d = it2;
        this.f4348e = r;
        this.f4349f = bVar;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [R, T] */
    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        if (!this.f4182c) {
            this.f4181b = true;
            this.f4180a = this.f4348e;
            return;
        }
        this.f4181b = this.f4347d.hasNext();
        if (this.f4181b) {
            this.f4180a = this.f4349f.mo68377a((T) this.f4180a, this.f4347d.next());
        }
    }
}
