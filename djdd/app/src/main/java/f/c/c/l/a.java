package f.c.c.l;

import f.c.c.b;
import f.c.c.e;
import f.c.c.g;
import f.c.c.h;
import f.c.c.i;
import f.c.c.k;

/* compiled from: MtopBaseListenerProxy.java */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: b  reason: collision with root package name */
    protected i f11508b;

    /* renamed from: c  reason: collision with root package name */
    public f.c.d.i f11509c = null;

    /* renamed from: d  reason: collision with root package name */
    public Object f11510d = null;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f11511e = false;

    public a(i iVar) {
        this.f11508b = iVar;
    }

    @Override // f.c.c.b, f.c.c.e.d
    public void onDataReceived(k kVar, Object obj) {
        i iVar = this.f11508b;
        if (iVar instanceof e.d) {
            ((e.d) iVar).onDataReceived(kVar, obj);
        }
    }

    @Override // f.c.c.b, f.c.c.e.b
    public void onFinished(g gVar, Object obj) {
        f.c.d.i iVar;
        if (!(gVar == null || gVar.a() == null)) {
            this.f11509c = gVar.a();
            this.f11510d = obj;
        }
        synchronized (this) {
            try {
                notifyAll();
            } catch (Exception unused) {
                f.b.c.e.b("mtopsdk.MtopListenerProxy", "[onFinished] notify error");
            }
        }
        if (!(this.f11508b instanceof e.b)) {
            return;
        }
        if (!this.f11511e || ((iVar = this.f11509c) != null && iVar.s())) {
            ((e.b) this.f11508b).onFinished(gVar, obj);
        }
    }

    @Override // f.c.c.b, f.c.c.e.c
    public void onHeader(h hVar, Object obj) {
        i iVar = this.f11508b;
        if (iVar instanceof e.c) {
            ((e.c) iVar).onHeader(hVar, obj);
        }
    }
}
