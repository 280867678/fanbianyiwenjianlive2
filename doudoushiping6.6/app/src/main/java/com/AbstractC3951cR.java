package com;

import android.view.View;
import android.view.ViewTreeObserver;
import arm.cf;

/* compiled from: ۢۖۢۖۢۢۢۢۢۖۖۢۢۢۖۢۢۖۖۢۖۢۖۖۖۖۢۖۖۖ */
@Deprecated
/* renamed from: com.cR */
/* loaded from: classes6.dex */
public abstract class AbstractC3951cR<T extends View, Z> extends cf<Z> {

    /* renamed from: c */
    public static int f11631c = C8101mR.glide_custom_view_target_tag;

    /* renamed from: a */
    public final T f11632a;

    /* renamed from: b */
    public final C7687ig f11633b;

    public AbstractC3951cR(T t) {
        C11458rl.m33503a(t, "Argument must not be null");
        this.f11632a = t;
        this.f11633b = new C7687ig(t);
    }

    /* renamed from: a */
    public void m57216a(AbstractC2399aS aSVar) {
        this.f11633b.f25615b.remove(aSVar);
    }

    /* renamed from: b */
    public void m57215b(AbstractC2399aS aSVar) {
        C7687ig igVar = this.f11633b;
        int c = igVar.m44080c();
        int b = igVar.m44081b();
        if (igVar.m44083a(c, b)) {
            aSVar.m67795a(c, b);
            return;
        }
        if (!igVar.f25615b.contains(aSVar)) {
            igVar.f25615b.add(aSVar);
        }
        if (igVar.f25616c == null) {
            ViewTreeObserver viewTreeObserver = igVar.f25614a.getViewTreeObserver();
            ViewTreeObserver$OnPreDrawListenerC7686if ifVar = new ViewTreeObserver$OnPreDrawListenerC7686if(igVar);
            igVar.f25616c = ifVar;
            viewTreeObserver.addOnPreDrawListener(ifVar);
        }
    }

    /* renamed from: c */
    public AbstractC2398aR m57214c() {
        Object tag = this.f11632a.getTag(f11631c);
        if (tag == null) {
            return null;
        }
        if (tag instanceof AbstractC2398aR) {
            return (AbstractC2398aR) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Target for: ");
        a.append(this.f11632a);
        return a.toString();
    }

    /* renamed from: a */
    public void m57217a(AbstractC2398aR aRVar) {
        this.f11632a.setTag(f11631c, aRVar);
    }
}
