package com.kwad.sdk.utils;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes6.dex */
public final class bb {
    private View d;
    public Point c = new Point();

    /* renamed from: a  reason: collision with root package name */
    public Rect f3734a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public Rect f3735b = new Rect();

    public bb(View view) {
        this.d = view;
    }

    public final boolean a() {
        boolean globalVisibleRect = this.d.getGlobalVisibleRect(this.f3734a, this.c);
        if (this.c.x == 0 && this.c.y == 0 && this.f3734a.height() == this.d.getHeight() && this.f3735b.height() != 0 && Math.abs(this.f3734a.top - this.f3735b.top) > this.d.getHeight() / 2) {
            this.f3734a.set(this.f3735b);
        }
        this.f3735b.set(this.f3734a);
        return globalVisibleRect;
    }
}
