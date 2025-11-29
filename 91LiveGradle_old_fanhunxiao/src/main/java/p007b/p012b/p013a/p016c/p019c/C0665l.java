package p007b.p012b.p013a.p016c.p019c;

import com.koushikdutta.async.http.Protocol;
import java.io.IOException;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0718w;
import p007b.p012b.p013a.p014a.AbstractC0606c;
import p007b.p012b.p013a.p016c.C0679d;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.c.l */
public class C0665l implements C0718w.AbstractC0719a {

    /* renamed from: a */
    public final /* synthetic */ AbstractC0666m f255a;

    public C0665l(AbstractC0666m mVar) {
        this.f255a = mVar;
    }

    @Override // p007b.p012b.p013a.C0718w.AbstractC0719a
    /* renamed from: a */
    public void mo11316a(String str) {
        if (this.f255a.f256h == null) {
            this.f255a.f256h = str;
            if (!this.f255a.f256h.contains("HTTP/")) {
                this.f255a.mo11380n();
                this.f255a.f258j.mo11373a(new AbstractC0606c.C0607a());
                this.f255a.mo11341b((AbstractC0666m) new IOException("data/header received was not not http"));
            }
        } else if (!"\r".equals(str)) {
            this.f255a.f257i.mo11328a(str);
        } else {
            AbstractC0666m mVar = this.f255a;
            AbstractC0710p a = C0679d.m287a(mVar.f258j, Protocol.HTTP_1_1, mVar.f257i, true);
            AbstractC0666m mVar2 = this.f255a;
            mVar2.f262o = mVar2.mo11355a(mVar2.f257i);
            AbstractC0666m mVar3 = this.f255a;
            if (mVar3.f262o == null) {
                mVar3.f262o = C0679d.m286a(a, mVar3.f259l, this.f255a.f257i);
                AbstractC0666m mVar4 = this.f255a;
                if (mVar4.f262o == null) {
                    mVar4.f262o = mVar4.mo11356b(mVar4.f257i);
                    AbstractC0666m mVar5 = this.f255a;
                    if (mVar5.f262o == null) {
                        mVar5.f262o = new C0678u(mVar5.f257i.mo11333b("Content-Type"));
                    }
                }
            }
            AbstractC0666m mVar6 = this.f255a;
            mVar6.f262o.mo11313a(a, mVar6.f259l);
            this.f255a.mo11358m();
        }
    }
}
