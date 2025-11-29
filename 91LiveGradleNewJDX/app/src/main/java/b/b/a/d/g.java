package b.b.a.d;

import b.b.a.b.d;
import b.b.a.b.j;
import b.b.a.n;
import b.b.a.p;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public class g implements a<String> {

    /* renamed from: a  reason: collision with root package name */
    public Charset f102a;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String a(String str, n nVar) {
        Charset charset = this.f102a;
        if (charset == null && str != null) {
            charset = Charset.forName(str);
        }
        return nVar.b(charset);
    }

    public d<String> a(p pVar) {
        final String e = pVar.e();
        return new e().a(pVar).a(new j() { // from class: b.b.a.d.-$$Lambda$g$toLr5wg76WXHBeuKKvrztkw6sBQ
            @Override // b.b.a.b.j
            public final Object a(Object obj) {
                String a2;
                a2 = g.this.a(e, (n) obj);
                return a2;
            }
        });
    }
}
