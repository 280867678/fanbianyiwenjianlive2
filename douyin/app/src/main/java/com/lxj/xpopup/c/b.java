package com.lxj.xpopup.c;

import android.view.View;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: PopupAnimator.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public View f8061a;

    /* renamed from: b  reason: collision with root package name */
    public PopupAnimation f8062b;

    public b() {
    }

    public abstract void a();

    public abstract void b();

    public int c() {
        return com.lxj.xpopup.b.a();
    }

    public abstract void d();

    public b(View view) {
        this(view, null);
    }

    public b(View view, PopupAnimation popupAnimation) {
        this.f8061a = view;
        this.f8062b = popupAnimation;
    }
}
