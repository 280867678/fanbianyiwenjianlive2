package com.lxj.xpopup.c;

import android.view.View;
import b.g.b.a.b;
import com.lxj.xpopup.e.c;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: TranslateAlphaAnimator.java */
/* loaded from: classes2.dex */
public class f extends b {

    /* renamed from: c  reason: collision with root package name */
    private float f8069c;

    /* renamed from: d  reason: collision with root package name */
    private float f8070d;
    private float e;
    private float f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TranslateAlphaAnimator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8071a = new int[PopupAnimation.values().length];

        static {
            try {
                f8071a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8071a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8071a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8071a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public f(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    private void e() {
        int b2 = c.b(this.f8061a.getContext()) / 2;
        int measuredWidth = this.f8061a.getMeasuredWidth() / 2;
        int a2 = c.a(this.f8061a.getContext()) / 2;
        int measuredHeight = this.f8061a.getMeasuredHeight() / 2;
        int i = a.f8071a[this.f8062b.ordinal()];
        if (i == 1) {
            View view = this.f8061a;
            view.setTranslationX(-view.getMeasuredWidth());
        } else if (i == 2) {
            View view2 = this.f8061a;
            view2.setTranslationY(-view2.getMeasuredHeight());
        } else if (i == 3) {
            View view3 = this.f8061a;
            view3.setTranslationX(view3.getMeasuredWidth());
        } else if (i == 4) {
            View view4 = this.f8061a;
            view4.setTranslationY(view4.getMeasuredHeight());
        }
    }

    @Override // com.lxj.xpopup.c.b
    public void a() {
        this.f8061a.animate().translationX(this.f8069c).translationY(this.f8070d).alpha(0.0f).setInterpolator(new b()).setDuration(com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void b() {
        this.f8061a.animate().translationX(this.e).translationY(this.f).alpha(1.0f).setInterpolator(new b()).setDuration(com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void d() {
        this.e = this.f8061a.getTranslationX();
        this.f = this.f8061a.getTranslationY();
        this.f8061a.setAlpha(0.0f);
        e();
        this.f8069c = this.f8061a.getTranslationX();
        this.f8070d = this.f8061a.getTranslationY();
    }
}
