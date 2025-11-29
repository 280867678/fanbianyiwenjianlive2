package p067e.p273q.p276c.p277b;

import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: e.q.c.b.b */
/* loaded from: classes.dex */
public abstract class PopupAnimator {

    /* renamed from: a */
    public View f17220a;

    /* renamed from: b */
    public PopupAnimation f17221b;

    public PopupAnimator() {
    }

    /* renamed from: a */
    public abstract void mo4881a();

    /* renamed from: b */
    public abstract void mo4880b();

    /* renamed from: c */
    public abstract void mo4879c();

    public PopupAnimator(View view) {
        this(view, null);
    }

    public PopupAnimator(View view, PopupAnimation popupAnimation) {
        this.f17220a = view;
        this.f17221b = popupAnimation;
    }
}
