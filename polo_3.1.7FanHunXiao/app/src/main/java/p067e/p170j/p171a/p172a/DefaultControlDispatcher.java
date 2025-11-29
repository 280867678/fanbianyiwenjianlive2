package p067e.p170j.p171a.p172a;

/* renamed from: e.j.a.a.f */
/* loaded from: classes.dex */
public class DefaultControlDispatcher implements ControlDispatcher {
    @Override // p067e.p170j.p171a.p172a.ControlDispatcher
    /* renamed from: a */
    public boolean mo8804a(Player wVar, int i, long j) {
        wVar.mo6395a(i, j);
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.ControlDispatcher
    /* renamed from: b */
    public boolean mo8802b(Player wVar, boolean z) {
        wVar.mo6388c(z);
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.ControlDispatcher
    /* renamed from: a */
    public boolean mo8805a(Player wVar, int i) {
        wVar.setRepeatMode(i);
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.ControlDispatcher
    /* renamed from: a */
    public boolean mo8803a(Player wVar, boolean z) {
        wVar.mo6393a(z);
        return true;
    }
}
