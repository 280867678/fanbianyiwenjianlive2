package com;

import android.graphics.Rect;
import android.transition.Transition;

/* compiled from: ۢۢۢۢۢۢۖۖۢۢۖۖۢۢۢۖۖۖۢۖۢۢۖۖۢۖۢۖۖۖ */
/* renamed from: com.jj */
/* loaded from: classes6.dex */
public class C7960jj extends Transition.EpicenterCallback {

    /* renamed from: a */
    public final /* synthetic */ Rect f26017a;

    public C7960jj(C7982kE kEVar, Rect rect) {
        this.f26017a = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public Rect onGetEpicenter(Transition transition) {
        return this.f26017a;
    }
}
