package p007b.p008a.p009a.p011b;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p007b.p008a.p009a.p010a.C0576a;

/* renamed from: b.a.a.b.a */
public abstract class AbstractC0577a {

    /* renamed from: a */
    public C0580d f131a;

    /* renamed from: b */
    public Map<Class, C0583g> f132b = new HashMap();

    /* renamed from: a */
    public <T> C0583g<T> mo11204a(Context context, Class cls) {
        if (this.f132b.get(cls) == null) {
            this.f132b.put(cls, new C0583g(context, cls));
        }
        return this.f132b.get(cls);
    }

    /* renamed from: a */
    public abstract void mo11205a();

    /* renamed from: a */
    public final void mo11206a(int i) {
        C0580d.m37a(i);
    }

    /* renamed from: a */
    public final void mo11207a(Context context) {
        this.f131a = C0580d.m36a(context);
    }

    /* renamed from: a */
    public void mo11208a(C0582f fVar) {
        if (fVar == null) {
            fVar = new C0582f();
        }
        mo11210a(fVar.mo11224a());
        mo11206a(fVar.mo11225b());
        mo11207a(C0576a.m13a().mo11203b());
        mo11205a();
    }

    /* renamed from: a */
    public <T> void mo11209a(Class<T> cls) {
        this.f131a.mo11234a(cls);
    }

    /* renamed from: a */
    public final void mo11210a(String str) {
        C0580d.m38a(str);
    }
}
