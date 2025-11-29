package a.t;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* loaded from: classes.dex */
public class u implements v {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroupOverlay f1460a;

    public u(ViewGroup viewGroup) {
        this.f1460a = viewGroup.getOverlay();
    }

    @Override // a.t.v
    public void a(View view) {
        this.f1460a.add(view);
    }

    @Override // a.t.v
    public void b(View view) {
        this.f1460a.remove(view);
    }
}
