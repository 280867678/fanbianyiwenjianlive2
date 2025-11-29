package com;

import android.util.Log;
import android.view.ViewTreeObserver;
import arm.kf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ۖۖۢۖۖۖۢۖۖۖۢۢۢۢۖۖۢۖۖۖۖۖۖۢۢۢۖۢۖۖ */
/* renamed from: com.if */
/* loaded from: classes6.dex */
public final class ViewTreeObserver$OnPreDrawListenerC7686if implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public final WeakReference<kf.a> f25612a;

    public ViewTreeObserver$OnPreDrawListenerC7686if(C7687ig igVar) {
        this.f25612a = new WeakReference<>(igVar);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (Log.isLoggable("ViewTarget", 2)) {
            String str = "OnGlobalLayoutListener called attachStateListener=" + this;
        }
        C7687ig igVar = this.f25612a.get();
        if (igVar == null || igVar.f25615b.isEmpty()) {
            return true;
        }
        int c = igVar.m44080c();
        int b = igVar.m44081b();
        if (!igVar.m44083a(c, b)) {
            return true;
        }
        Iterator it2 = new ArrayList(igVar.f25615b).iterator();
        while (it2.hasNext()) {
            ((AbstractC2399aS) it2.next()).m67795a(c, b);
        }
        igVar.m44084a();
        return true;
    }
}
