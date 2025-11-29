package p007b.p012b.p013a;

import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* renamed from: b.b.a.q */
public abstract class AbstractC0711q implements AbstractC0710p {

    /* renamed from: a */
    public boolean f341a;

    /* renamed from: b */
    public AbstractC0603a f342b;

    /* renamed from: c */
    public AbstractC0606c f343c;

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: a */
    public final void mo11408a(AbstractC0603a aVar) {
        this.f342b = aVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: a */
    public void mo11373a(AbstractC0606c cVar) {
        this.f343c = cVar;
    }

    /* renamed from: b */
    public void mo11341b(Exception exc) {
        if (!this.f341a) {
            this.f341a = true;
            if (mo11472j() != null) {
                mo11472j().mo11271a(exc);
            }
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0710p
    /* renamed from: g */
    public AbstractC0606c mo11377g() {
        return this.f343c;
    }

    /* renamed from: j */
    public final AbstractC0603a mo11472j() {
        return this.f342b;
    }
}
