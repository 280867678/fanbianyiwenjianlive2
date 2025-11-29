package com;

import android.graphics.Rect;
import android.view.View;
import arm.g;
import arm.u0;

/* compiled from: ۖۢۢۢۖۢۖۖۖۢۢۖۢۖۖۢۢۖۖۖۢۢۢۢۖۖۖۖۖۢ */
/* renamed from: com.gN */
/* loaded from: classes6.dex */
public final class RunnableC5183gN implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ComponentCallbacksC4668fJ f15419a;

    /* renamed from: b */
    public final /* synthetic */ ComponentCallbacksC4668fJ f15420b;

    /* renamed from: c */
    public final /* synthetic */ boolean f15421c;

    /* renamed from: d */
    public final /* synthetic */ C4569eW f15422d;

    /* renamed from: e */
    public final /* synthetic */ View f15423e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC7981kD f15424f;

    /* renamed from: g */
    public final /* synthetic */ Rect f15425g;

    public RunnableC5183gN(ComponentCallbacksC4668fJ fJVar, ComponentCallbacksC4668fJ fJVar2, boolean z, C4569eW eWVar, View view, AbstractC7981kD kDVar, Rect rect) {
        this.f15419a = fJVar;
        this.f15420b = fJVar2;
        this.f15421c = z;
        this.f15422d = eWVar;
        this.f15423e = view;
        this.f15424f = kDVar;
        this.f15425g = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        C7702iv.m44051a((u0) this.f15419a, (u0) this.f15420b, this.f15421c, (g<String, View>) this.f15422d, false);
        View view = this.f15423e;
        if (view != null) {
            this.f15424f.m43664a(view, this.f15425g);
        }
    }
}
