package a.s;

import a.n.d;
import a.n.e;
import a.n.g;
import a.n.h;
import a.s.a;
import android.os.Bundle;
import androidx.savedstate.Recreator;
import java.util.Map;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final c f1369a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1370b = new a();

    public b(c cVar) {
        this.f1369a = cVar;
    }

    public void a(Bundle bundle) {
        d a2 = this.f1369a.a();
        if (((h) a2).f1153b == d.b.INITIALIZED) {
            a2.a(new Recreator(this.f1369a));
            final a aVar = this.f1370b;
            if (!aVar.f1368c) {
                if (bundle != null) {
                    aVar.f1367b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                }
                a2.a(new e() { // from class: androidx.savedstate.SavedStateRegistry$1
                    @Override // a.n.e
                    public void d(g gVar, d.a aVar2) {
                        if (aVar2 == d.a.ON_START || aVar2 == d.a.ON_STOP) {
                            a.this.getClass();
                        }
                    }
                });
                aVar.f1368c = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void b(Bundle bundle) {
        a aVar = this.f1370b;
        aVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f1367b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        a.c.a.b.b<String, a.b>.d b2 = aVar.f1366a.b();
        while (b2.hasNext()) {
            Map.Entry entry = (Map.Entry) b2.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
