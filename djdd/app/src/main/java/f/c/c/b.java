package f.c.c;

import f.b.c.e;
import f.c.c.e;

/* compiled from: DefaultMtopCallback.java */
/* loaded from: classes.dex */
public class b implements e.b, e.c, e.d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f11486a = "mtopsdk.DefaultMtopCallback";

    @Override // f.c.c.e.d
    public void onDataReceived(k kVar, Object obj) {
        if (kVar != null && f.b.c.e.a(e.a.DebugEnable)) {
            String str = kVar.f11507d;
            f.b.c.e.a(f11486a, str, "[onDataReceived]" + kVar.toString());
        }
    }

    @Override // f.c.c.e.b
    public void onFinished(g gVar, Object obj) {
        if (gVar != null && gVar.a() != null && f.b.c.e.a(e.a.DebugEnable)) {
            String str = gVar.f11489b;
            f.b.c.e.a(f11486a, str, "[onFinished]" + gVar.a().toString());
        }
    }

    @Override // f.c.c.e.c
    public void onHeader(h hVar, Object obj) {
        if (hVar != null && f.b.c.e.a(e.a.DebugEnable)) {
            String str = hVar.f11492c;
            f.b.c.e.a(f11486a, str, "[onHeader]" + hVar.toString());
        }
    }
}
