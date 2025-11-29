package d.b.a.u.l;

import android.view.View;
import d.b.a.u.l.f;

/* compiled from: ViewPropertyTransition.java */
/* loaded from: classes.dex */
public class j<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    private final a f7247a;

    /* compiled from: ViewPropertyTransition.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(View view);
    }

    public j(a aVar) {
        this.f7247a = aVar;
    }

    @Override // d.b.a.u.l.f
    public boolean a(R r, f.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.f7247a.a(aVar.getView());
        return false;
    }
}
