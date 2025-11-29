package com.lxj.xpopup.c;

import android.view.View;
import b.g.b.a.b;
import com.lxj.xpopup.enums.PopupAnimation;

/* compiled from: TranslateAnimator.java */
/* loaded from: classes2.dex */
public class g extends b {

    /* renamed from: c  reason: collision with root package name */
    private float f8072c;

    /* renamed from: d  reason: collision with root package name */
    private float f8073d;
    private int e;
    private int f;
    private float g;
    private float h;
    private boolean i = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TranslateAnimator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8074a = new int[PopupAnimation.values().length];

        static {
            try {
                f8074a[PopupAnimation.TranslateFromLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8074a[PopupAnimation.TranslateFromTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8074a[PopupAnimation.TranslateFromRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8074a[PopupAnimation.TranslateFromBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public g(View view, PopupAnimation popupAnimation) {
        super(view, popupAnimation);
    }

    private void e() {
        int i = a.f8074a[this.f8062b.ordinal()];
        if (i == 1) {
            View view = this.f8061a;
            view.setTranslationX(-view.getRight());
        } else if (i == 2) {
            View view2 = this.f8061a;
            view2.setTranslationY(-view2.getBottom());
        } else if (i == 3) {
            View view3 = this.f8061a;
            view3.setTranslationX(((View) view3.getParent()).getMeasuredWidth() - this.f8061a.getLeft());
        } else if (i == 4) {
            View view4 = this.f8061a;
            view4.setTranslationY(((View) view4.getParent()).getMeasuredHeight() - this.f8061a.getTop());
        }
    }

    @Override // com.lxj.xpopup.c.b
    public void a() {
        int i = a.f8074a[this.f8062b.ordinal()];
        if (i == 1) {
            this.f8072c -= this.f8061a.getMeasuredWidth() - this.e;
        } else if (i == 2) {
            this.f8073d -= this.f8061a.getMeasuredHeight() - this.f;
        } else if (i == 3) {
            this.f8072c += this.f8061a.getMeasuredWidth() - this.e;
        } else if (i == 4) {
            this.f8073d += this.f8061a.getMeasuredHeight() - this.f;
        }
        this.f8061a.animate().translationX(this.f8072c).translationY(this.f8073d).setInterpolator(new b()).setDuration(com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void b() {
        this.f8061a.animate().translationX(this.g).translationY(this.h).setInterpolator(new b()).setDuration(com.lxj.xpopup.b.a()).start();
    }

    @Override // com.lxj.xpopup.c.b
    public void d() {
        if (!this.i) {
            this.g = this.f8061a.getTranslationX();
            this.h = this.f8061a.getTranslationY();
            this.i = true;
        }
        e();
        this.f8072c = this.f8061a.getTranslationX();
        this.f8073d = this.f8061a.getTranslationY();
        this.e = this.f8061a.getMeasuredWidth();
        this.f = this.f8061a.getMeasuredHeight();
    }
}
