package p007b.p012b.p013a.p020d;

import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p015b.C0620i;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.d.d */
public class C0688d implements AbstractC0603a {

    /* renamed from: a */
    public final /* synthetic */ C0620i f305a;

    /* renamed from: b */
    public final /* synthetic */ C0707n f306b;

    public C0688d(C0689e eVar, C0620i iVar, C0707n nVar) {
        this.f305a = iVar;
        this.f306b = nVar;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        if (exc != null) {
            this.f305a.mo11292a(exc);
            return;
        }
        try {
            this.f305a.mo11294a(this.f306b);
        } catch (Exception e) {
            this.f305a.mo11292a(e);
        }
    }
}
