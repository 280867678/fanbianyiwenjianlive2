package d.l.c;

import d.l.a.a.a.a;

/* loaded from: classes.dex */
public class k2 implements a {

    /* renamed from: a  reason: collision with root package name */
    private a f10522a;

    /* renamed from: b  reason: collision with root package name */
    private a f10523b;

    public k2(a aVar, a aVar2) {
        this.f10522a = null;
        this.f10523b = null;
        this.f10522a = aVar;
        this.f10523b = aVar2;
    }

    @Override // d.l.a.a.a.a
    public void a(String str) {
    }

    @Override // d.l.a.a.a.a
    public void a(String str, Throwable th) {
        a aVar = this.f10522a;
        if (aVar != null) {
            aVar.a(str, th);
        }
        a aVar2 = this.f10523b;
        if (aVar2 != null) {
            aVar2.a(str, th);
        }
    }

    @Override // d.l.a.a.a.a
    public void b(String str) {
        a aVar = this.f10522a;
        if (aVar != null) {
            aVar.b(str);
        }
        a aVar2 = this.f10523b;
        if (aVar2 != null) {
            aVar2.b(str);
        }
    }
}
