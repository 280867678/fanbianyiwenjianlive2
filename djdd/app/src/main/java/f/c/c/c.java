package f.c.c;

import f.b.c.e;
import f.c.c.e;

/* compiled from: DefaultMtopListener.java */
/* loaded from: classes.dex */
public class c extends b implements e.a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f11487b = "mtopsdk.DefaultMtopListener";

    @Override // f.c.c.e.a
    public void onCached(d dVar, Object obj) {
        if (dVar != null && dVar.a() != null && f.b.c.e.a(e.a.DebugEnable)) {
            String str = dVar.f11489b;
            f.b.c.e.a(f11487b, str, "[onCached]" + dVar.a().toString());
        }
    }
}
