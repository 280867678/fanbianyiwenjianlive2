package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import e.q.c.b.g;
import e.q.c.f.c;

/* loaded from: classes.dex */
public abstract class PartShadowPopupView extends AttachPopupView {

    /* loaded from: classes.dex */
    public class a implements View.OnLongClickListener {
        public a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!PartShadowPopupView.this.f2849b.f11555c.booleanValue()) {
                return false;
            }
            PartShadowPopupView.this.c();
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class b implements e.q.c.d.b {
        public b() {
        }

        @Override // e.q.c.d.b
        public void a() {
            if (PartShadowPopupView.this.f2849b.f11555c.booleanValue()) {
                PartShadowPopupView.this.c();
            }
        }
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public e.q.c.b.b getPopupAnimator() {
        return new g(getPopupImplView(), this.r ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void k() {
        super.k();
        int i2 = this.f2849b.s;
        if (i2 == 0) {
            i2 = c.a(getContext(), 0.0f);
        }
        this.o = i2;
        int i3 = this.f2849b.r;
        if (i3 == 0) {
            i3 = c.a(getContext(), 0.0f);
        }
        this.p = i3;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f2849b.f11555c.booleanValue()) {
            c();
        }
        return !this.f2849b.f11555c.booleanValue();
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    public void q() {
        if (this.f2849b.a() != null) {
            this.f2851d.f11523a = getPopupContentView();
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (rotation == 0) {
                layoutParams.width = getMeasuredWidth();
            } else if (rotation == 1 || rotation == 3) {
                layoutParams.width = getMeasuredWidth() - (c.d(getContext()) ? c.b() : 0);
            }
            int[] iArr = new int[2];
            this.f2849b.a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f2849b.a().getMeasuredWidth(), iArr[1] + this.f2849b.a().getMeasuredHeight());
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.f2849b.p == PopupPosition.Top) && this.f2849b.p != PopupPosition.Bottom) {
                layoutParams.height = rect.top;
                this.r = true;
                getPopupContentView().setTranslationY(-this.o);
                View childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams2.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams2.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams2);
            } else {
                layoutParams.height = getMeasuredHeight() - rect.bottom;
                if (c.d(getContext())) {
                    layoutParams.height -= c.b();
                }
                this.r = false;
                getPopupContentView().setTranslationY(rect.bottom + this.o);
                View childAt2 = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                layoutParams3.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams3.height = Math.min(childAt2.getMeasuredHeight(), getMaxHeight());
                }
                childAt2.setLayoutParams(layoutParams3);
            }
            getPopupContentView().setLayoutParams(layoutParams);
            this.q.setOnLongClickListener(new a());
            this.q.setOnClickOutsideListener(new b());
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }
}
