package com.lxj.xpopup.p251a;

import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.b */
/* loaded from: classes2.dex */
public abstract class PopupAnimator {

    /* renamed from: a */
    public View f25570a;

    /* renamed from: b */
    public PopupAnimation f25571b;

    /* renamed from: a */
    public abstract void mo10790a();

    /* renamed from: b */
    public abstract void mo10789b();

    /* renamed from: c */
    public abstract void mo10788c();

    public PopupAnimator() {
    }

    public PopupAnimator(View view) {
        this(view, null);
    }

    public PopupAnimator(View view, PopupAnimation popupAnimation) {
        this.f25570a = view;
        this.f25571b = popupAnimation;
    }

    /* renamed from: d */
    public int m10803d() {
        return XPopup.m10782c();
    }
}
