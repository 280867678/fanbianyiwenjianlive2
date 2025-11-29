package com;

import android.graphics.Rect;
import android.transition.TransitionSet;
import android.view.View;
import arm.g;
import arm.l1;
import arm.t1;
import arm.u0;
import java.util.ArrayList;

/* compiled from: ۖۖۢۢۢۖۖۖۢۖۖۖۢۢۖۢۢۖۖۖۖۖۢۖۖۢۢۖۖۖ */
/* renamed from: com.hK */
/* loaded from: classes6.dex */
public final class RunnableC7559hK implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC7981kD f25279a;

    /* renamed from: b */
    public final /* synthetic */ C4569eW f25280b;

    /* renamed from: c */
    public final /* synthetic */ Object f25281c;

    /* renamed from: d */
    public final /* synthetic */ C7701iu f25282d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f25283e;

    /* renamed from: f */
    public final /* synthetic */ View f25284f;

    /* renamed from: g */
    public final /* synthetic */ ComponentCallbacksC4668fJ f25285g;

    /* renamed from: h */
    public final /* synthetic */ ComponentCallbacksC4668fJ f25286h;

    /* renamed from: i */
    public final /* synthetic */ boolean f25287i;

    /* renamed from: j */
    public final /* synthetic */ ArrayList f25288j;

    /* renamed from: k */
    public final /* synthetic */ Object f25289k;

    /* renamed from: l */
    public final /* synthetic */ Rect f25290l;

    public RunnableC7559hK(AbstractC7981kD kDVar, C4569eW eWVar, Object obj, C7701iu iuVar, ArrayList arrayList, View view, ComponentCallbacksC4668fJ fJVar, ComponentCallbacksC4668fJ fJVar2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f25279a = kDVar;
        this.f25280b = eWVar;
        this.f25281c = obj;
        this.f25282d = iuVar;
        this.f25283e = arrayList;
        this.f25284f = view;
        this.f25285g = fJVar;
        this.f25286h = fJVar2;
        this.f25287i = z;
        this.f25288j = arrayList2;
        this.f25289k = obj2;
        this.f25290l = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        g<String, View> a = C7702iv.m44050a((t1) this.f25279a, (g<String, String>) this.f25280b, this.f25281c, (l1.a) this.f25282d);
        if (a != null) {
            this.f25283e.addAll(a.values());
            this.f25283e.add(this.f25284f);
        }
        C7702iv.m44051a((u0) this.f25285g, (u0) this.f25286h, this.f25287i, a, false);
        Object obj = this.f25281c;
        if (obj != null) {
            AbstractC7981kD kDVar = this.f25279a;
            ArrayList<View> arrayList = this.f25288j;
            ArrayList<View> arrayList2 = this.f25283e;
            C7982kE kEVar = (C7982kE) kDVar;
            if (kEVar != null) {
                TransitionSet transitionSet = (TransitionSet) obj;
                transitionSet.getTargets().clear();
                transitionSet.getTargets().addAll(arrayList2);
                kEVar.mo43654a(transitionSet, arrayList, arrayList2);
                View a2 = C7702iv.m44053a(a, (l1.a) this.f25282d, this.f25289k, this.f25287i);
                if (a2 != null) {
                    this.f25279a.m43664a(a2, this.f25290l);
                    return;
                }
                return;
            }
            throw null;
        }
    }
}
