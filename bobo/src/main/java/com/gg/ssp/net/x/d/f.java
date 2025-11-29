package com.gg.ssp.net.x.d;

import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.a.i;
import java.lang.reflect.Type;

/* access modifiers changed from: package-private */
/* compiled from: HttpManagerImpl */
public class f<T> implements i<T> {
    final /* synthetic */ e a;
    private final Class<T> b;

    @Override // com.gg.ssp.net.x.a.e
    public void a(d dVar) {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(T t) {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(Throwable th) {
    }

    @Override // com.gg.ssp.net.x.a.e
    public void c() {
    }

    public f(e eVar, Class<T> cls) {
        this.a = eVar;
        this.b = cls;
    }

    @Override // com.gg.ssp.net.x.a.i
    public Type d() {
        return this.b;
    }
}
