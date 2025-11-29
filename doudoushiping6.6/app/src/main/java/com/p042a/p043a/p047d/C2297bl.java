package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2138m;
import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.a.a.d.bl */
/* loaded from: classes2.dex */
public class C2297bl<T, K> extends AbstractC2244d<List<T>> {

    /* renamed from: a */
    private final Iterator<? extends T> f4290a;

    /* renamed from: b */
    private final AbstractC2138m<? super T, ? extends K> f4291b;

    /* renamed from: c */
    private T f4292c;

    /* renamed from: d */
    private boolean f4293d;

    public C2297bl(Iterator<? extends T> it2, AbstractC2138m<? super T, ? extends K> mVar) {
        this.f4290a = it2;
        this.f4291b = mVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4293d || this.f4290a.hasNext();
    }

    /* renamed from: b */
    public List<T> mo68126a() {
        K a = this.f4291b.mo61126a(m68133d());
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(m68134c());
            if (!this.f4290a.hasNext()) {
                break;
            }
        } while (a.equals(this.f4291b.mo61126a(m68133d())));
        return arrayList;
    }

    /* renamed from: c */
    private T m68134c() {
        T d = m68133d();
        this.f4293d = false;
        return d;
    }

    /* renamed from: d */
    private T m68133d() {
        if (!this.f4293d) {
            this.f4292c = this.f4290a.next();
            this.f4293d = true;
        }
        return this.f4292c;
    }
}
