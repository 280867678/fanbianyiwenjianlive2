package b.a.a.b;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public d f25a;

    /* renamed from: b  reason: collision with root package name */
    public Map<Class, g> f26b = new HashMap();

    public <T> g<T> a(Context context, Class cls) {
        if (this.f26b.get(cls) == null) {
            this.f26b.put(cls, new g(context, cls));
        }
        return this.f26b.get(cls);
    }

    public abstract void a();

    public final void a(int i) {
        d.a(i);
    }

    public final void a(Context context) {
        this.f25a = d.a(context);
    }

    public void a(f fVar) {
        if (fVar == null) {
            fVar = new f();
        }
        a(fVar.a());
        a(fVar.b());
        a(b.a.a.a.a.a().b());
        a();
    }

    public <T> void a(Class<T> cls) {
        this.f25a.a(cls);
    }

    public final void a(String str) {
        d.a(str);
    }
}
