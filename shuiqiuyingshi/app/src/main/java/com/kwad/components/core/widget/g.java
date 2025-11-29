package com.kwad.components.core.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes6.dex */
public final class g extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    private float f3014a;

    private g(float f) {
        this.f3014a = f;
    }

    public static void a(View view, float f) {
        boolean z;
        if (f <= 0.0f) {
            view.setOutlineProvider(null);
            z = false;
        } else {
            view.setOutlineProvider(new g(f));
            z = true;
        }
        view.setClipToOutline(z);
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f3014a);
    }
}
