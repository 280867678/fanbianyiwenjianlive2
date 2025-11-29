package p007b.p012b.p013a.p020d;

import java.nio.charset.Charset;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p015b.AbstractC0623j;
import p007b.p012b.p013a.p015b.AbstractFutureC0615d;

/* renamed from: b.b.a.d.g */
public class C0691g implements AbstractC0685a<String> {

    /* renamed from: a */
    public Charset f307a;

    /* access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ String m322a(String str, C0707n nVar) {
        Charset charset = this.f307a;
        if (charset == null && str != null) {
            charset = Charset.forName(str);
        }
        return nVar.mo11450b(charset);
    }

    /* renamed from: a */
    public AbstractFutureC0615d<String> mo11423a(AbstractC0710p pVar) {
        return new C0689e().mo11421a(pVar).mo11281a(new AbstractC0623j(pVar.mo11417e()) {
            /* class p007b.p012b.p013a.p020d.$$Lambda$g$toLr5wg76WXHBeuKKvrztkw6sBQ */
            private final /* synthetic */ String f$1;

            {
                this.f$1 = r2;
            }

            @Override // p007b.p012b.p013a.p015b.AbstractC0623j
            /* renamed from: a */
            public final Object mo11305a(Object obj) {
                return C0691g.this.m322a(this.f$1, (C0707n) obj);
            }
        });
    }
}
