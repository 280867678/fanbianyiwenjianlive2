package e.q.c.b;

import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: PopupAnimator.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public View f11523a;

    /* renamed from: b  reason: collision with root package name */
    public PopupAnimation f11524b;

    public b() {
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public b(View view) {
        this(view, null);
    }

    public b(View view, PopupAnimation popupAnimation) {
        this.f11523a = view;
        this.f11524b = popupAnimation;
    }
}
