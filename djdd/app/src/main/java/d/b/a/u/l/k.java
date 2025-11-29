package d.b.a.u.l;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import d.b.a.u.l.f;

/* compiled from: ViewTransition.java */
/* loaded from: classes.dex */
public class k<R> implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    private final a f7248a;

    /* compiled from: ViewTransition.java */
    /* loaded from: classes.dex */
    interface a {
        Animation a(Context context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(a aVar) {
        this.f7248a = aVar;
    }

    @Override // d.b.a.u.l.f
    public boolean a(R r, f.a aVar) {
        View view = aVar.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.f7248a.a(view.getContext()));
        return false;
    }
}
