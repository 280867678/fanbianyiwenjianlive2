package p007b.p012b.p013a.p016c.p017a;

import com.koushikdutta.async.http.Multimap;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p014a.AbstractC0603a;

/* renamed from: b.b.a.c.a.m */
class C0640m implements AbstractC0603a {

    /* renamed from: a */
    public final /* synthetic */ C0707n f209a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0603a f210b;

    /* renamed from: c */
    public final /* synthetic */ C0641n f211c;

    public C0640m(C0641n nVar, C0707n nVar2, AbstractC0603a aVar) {
        this.f211c = nVar;
        this.f209a = nVar2;
        this.f210b = aVar;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        if (exc == null) {
            try {
                this.f211c.f212a = Multimap.m1973d(this.f209a.mo11461k());
                this.f210b.mo11271a(null);
            } catch (Exception e) {
                this.f210b.mo11271a(e);
            }
        } else {
            throw exc;
        }
    }
}
