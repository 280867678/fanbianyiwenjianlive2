package com.lxj.xpopup.p275a;

import android.view.View;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;

/* renamed from: com.lxj.xpopup.a.b */
/* loaded from: classes2.dex */
public abstract class PopupAnimator {

    /* renamed from: a */
    public View f27754a;

    /* renamed from: b */
    public PopupAnimation f27755b;

    /* renamed from: a */
    public abstract void mo13192a();

    /* renamed from: b */
    public abstract void mo13191b();

    /* renamed from: c */
    public abstract void mo13190c();

    public PopupAnimator() {
    }

    public PopupAnimator(View view) {
        this(view, null);
    }

    public PopupAnimator(View view, PopupAnimation popupAnimation) {
        this.f27754a = view;
        this.f27755b = popupAnimation;
    }

    /* renamed from: d */
    public int m13205d() {
        return XPopup.m13184c();
    }
}
