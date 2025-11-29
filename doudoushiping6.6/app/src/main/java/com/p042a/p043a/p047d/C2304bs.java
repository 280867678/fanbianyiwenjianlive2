package com.p042a.p043a.p047d;

import com.p042a.p043a.C2375o;
import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Iterator;

/* renamed from: com.a.a.d.bs */
/* loaded from: classes2.dex */
public class C2304bs<T, R> extends AbstractC2243c<R> {

    /* renamed from: d */
    private final Iterator<? extends T> f4313d;

    /* renamed from: e */
    private final AbstractC2138m<? super T, ? extends C2375o<? extends R>> f4314e;

    /* renamed from: f */
    private Iterator<? extends R> f4315f;

    public C2304bs(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends C2375o<? extends R>> mVar) {
        this.f4313d = it2;
        this.f4314e = mVar;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        Iterator<? extends R> it2 = this.f4315f;
        if (it2 == null || !it2.hasNext()) {
            while (this.f4313d.hasNext()) {
                Iterator<? extends R> it3 = this.f4315f;
                if (it3 == null || !it3.hasNext()) {
                    C2375o<? extends R> a = this.f4314e.mo61126a(this.f4313d.next());
                    if (a != null) {
                        this.f4315f = (Iterator<? extends Object>) a.m67849c();
                    }
                }
                Iterator<? extends R> it4 = this.f4315f;
                if (it4 != null && it4.hasNext()) {
                    this.f4180a = this.f4315f.next();
                    this.f4181b = true;
                    return;
                }
            }
            this.f4181b = false;
            return;
        }
        this.f4180a = this.f4315f.next();
        this.f4181b = true;
    }
}
