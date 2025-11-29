package com;

import android.graphics.Rect;
import android.transition.Transition;

/* compiled from: ۖۖۢۢۢۖۢۖۢۖۖۖۢۖۖۢۖۢۖۢۖۢۢۢۖۢۖۢۢۢ */
/* renamed from: com.lt */
/* loaded from: classes6.dex */
public class C8076lt extends Transition.EpicenterCallback {

    /* renamed from: a */
    public final /* synthetic */ Rect f26286a;

    public C8076lt(C7982kE kEVar, Rect rect) {
        this.f26286a = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public Rect onGetEpicenter(Transition transition) {
        Rect rect = this.f26286a;
        if (rect == null || rect.isEmpty()) {
            return null;
        }
        return this.f26286a;
    }
}
