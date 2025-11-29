package com;

import android.transition.Transition;
import android.view.View;
import arm.t1;
import arm.u0;
import java.util.ArrayList;

/* compiled from: ۢۢۖۢۢۖۖۢۖۖۖۢۖۢۖۢۢۖۖۖۖۖۖۖۢۖۖۖۖۖ */
/* renamed from: com.gg */
/* loaded from: classes6.dex */
public final class RunnableC5836gg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Object f16868a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC7981kD f16869b;

    /* renamed from: c */
    public final /* synthetic */ View f16870c;

    /* renamed from: d */
    public final /* synthetic */ ComponentCallbacksC4668fJ f16871d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f16872e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f16873f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f16874g;

    /* renamed from: h */
    public final /* synthetic */ Object f16875h;

    public RunnableC5836gg(Object obj, AbstractC7981kD kDVar, View view, ComponentCallbacksC4668fJ fJVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f16868a = obj;
        this.f16869b = kDVar;
        this.f16870c = view;
        this.f16871d = fJVar;
        this.f16872e = arrayList;
        this.f16873f = arrayList2;
        this.f16874g = arrayList3;
        this.f16875h = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f16868a;
        if (obj != null) {
            AbstractC7981kD kDVar = this.f16869b;
            View view = this.f16870c;
            if (((C7982kE) kDVar) != null) {
                if (obj != null) {
                    ((Transition) obj).removeTarget(view);
                }
                this.f16873f.addAll(C7702iv.m44047a((t1) this.f16869b, this.f16868a, (u0) this.f16871d, (ArrayList<View>) this.f16872e, this.f16870c));
            } else {
                throw null;
            }
        }
        if (this.f16874g != null) {
            if (this.f16875h != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f16870c);
                this.f16869b.mo43654a(this.f16875h, this.f16874g, arrayList);
            }
            this.f16874g.clear();
            this.f16874g.add(this.f16870c);
        }
    }
}
