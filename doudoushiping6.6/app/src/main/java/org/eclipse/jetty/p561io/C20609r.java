package org.eclipse.jetty.p561io;

import com.xiaomi.mipush.sdk.C16737c;
import org.eclipse.jetty.p561io.Buffers;

/* renamed from: org.eclipse.jetty.io.r */
/* loaded from: classes.dex */
public class C20609r extends AbstractC20585b {

    /* renamed from: f */
    private final ThreadLocal<C20611a> f64007f = new ThreadLocal<C20611a>() { // from class: org.eclipse.jetty.io.r.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C20611a initialValue() {
            return new C20611a();
        }
    };

    public C20609r(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3) {
        super(type, i, type2, i2, type3);
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: f */
    public AbstractC20592e mo5370f() {
        C20611a aVar = this.f64007f.get();
        if (aVar.f64009a != null) {
            AbstractC20592e eVar = aVar.f64009a;
            aVar.f64009a = null;
            return eVar;
        } else if (aVar.f64011c == null || !m5488b(aVar.f64011c)) {
            return m5486d();
        } else {
            AbstractC20592e eVar2 = aVar.f64011c;
            aVar.f64011c = null;
            return eVar2;
        }
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: e */
    public AbstractC20592e mo5371e() {
        C20611a aVar = this.f64007f.get();
        if (aVar.f64010b != null) {
            AbstractC20592e eVar = aVar.f64010b;
            aVar.f64010b = null;
            return eVar;
        } else if (aVar.f64011c == null || !m5490a(aVar.f64011c)) {
            return m5487c();
        } else {
            AbstractC20592e eVar2 = aVar.f64011c;
            aVar.f64011c = null;
            return eVar2;
        }
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: b */
    public AbstractC20592e mo5373b(int i) {
        C20611a aVar = this.f64007f.get();
        if (aVar.f64011c == null || aVar.f64011c.mo5364B() != i) {
            return m5491a(i);
        }
        AbstractC20592e eVar = aVar.f64011c;
        aVar.f64011c = null;
        return eVar;
    }

    @Override // org.eclipse.jetty.p561io.Buffers
    /* renamed from: c */
    public void mo5372c(AbstractC20592e eVar) {
        eVar.mo5355g();
        if (!eVar.mo5351n() && !eVar.mo5442l()) {
            C20611a aVar = this.f64007f.get();
            if (aVar.f64010b == null && m5490a(eVar)) {
                aVar.f64010b = eVar;
            } else if (aVar.f64009a != null || !m5488b(eVar)) {
                aVar.f64011c = eVar;
            } else {
                aVar.f64009a = eVar;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20585b
    public String toString() {
        return "{{" + m5489b() + C16737c.f52602r + m5492a() + "}}";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.eclipse.jetty.io.r$a */
    /* loaded from: classes.dex */
    public static class C20611a {

        /* renamed from: a */
        AbstractC20592e f64009a;

        /* renamed from: b */
        AbstractC20592e f64010b;

        /* renamed from: c */
        AbstractC20592e f64011c;

        protected C20611a() {
        }
    }
}
