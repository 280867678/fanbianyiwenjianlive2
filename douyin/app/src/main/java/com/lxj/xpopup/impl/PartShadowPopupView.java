package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.c.g;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.e.c;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;

/* loaded from: classes2.dex */
public abstract class PartShadowPopupView extends AttachPopupView {

    /* loaded from: classes2.dex */
    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!PartShadowPopupView.this.o0.f8083c.booleanValue()) {
                return false;
            }
            PartShadowPopupView.this.c();
            return false;
        }
    }

    /* loaded from: classes2.dex */
    class b implements com.lxj.xpopup.d.b {
        b() {
        }

        @Override // com.lxj.xpopup.d.b
        public void a() {
            if (PartShadowPopupView.this.o0.f8083c.booleanValue()) {
                PartShadowPopupView.this.c();
            }
        }
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BasePopupView, com.lxj.xpopup.e.d.c
    public void b(boolean z) {
        super.b(z);
        if (!z) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getPopupContentView().getLayoutParams();
            layoutParams.height = c.a(getContext());
            getPopupContentView().setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public com.lxj.xpopup.c.b getPopupAnimator() {
        return new g(getPopupImplView(), this.F0 ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        int i = this.o0.t;
        if (i == 0) {
            i = c.a(getContext(), 0.0f);
        }
        this.C0 = i;
        int i2 = this.o0.s;
        if (i2 == 0) {
            i2 = c.a(getContext(), 0.0f);
        }
        this.D0 = i2;
        getPopupImplView().setTranslationX(this.o0.s);
        getPopupImplView().setTranslationY(this.o0.t);
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.o0.f8083c.booleanValue()) {
            c();
        }
        return !this.o0.f8083c.booleanValue();
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    protected void u() {
        if (this.o0.a() != null) {
            this.q0.f8061a = getPopupContentView();
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getPopupContentView().getLayoutParams();
            if (rotation == 0) {
                marginLayoutParams.width = getMeasuredWidth();
            } else if (rotation == 1 || rotation == 3) {
                marginLayoutParams.width = getMeasuredWidth() - (c.c(getContext()) ? c.a() : 0);
            }
            if (this.o0.v && getPopupImplView() != null) {
                getPopupImplView().setTranslationX((c.b(getContext()) / 2.0f) - (getPopupContentView().getMeasuredWidth() / 2.0f));
            }
            int[] iArr = new int[2];
            this.o0.a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.o0.a().getMeasuredWidth(), iArr[1] + this.o0.a().getMeasuredHeight());
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.o0.q == PopupPosition.Top) && this.o0.q != PopupPosition.Bottom) {
                marginLayoutParams.height = rect.top;
                this.F0 = true;
                marginLayoutParams.topMargin = -this.C0;
                View childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams);
            } else {
                marginLayoutParams.height = getMeasuredHeight() - rect.bottom;
                if (c.c(getContext())) {
                    marginLayoutParams.height -= c.a();
                }
                this.F0 = false;
                marginLayoutParams.topMargin = rect.bottom + this.C0;
                View childAt2 = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                layoutParams2.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams2.height = Math.min(childAt2.getMeasuredHeight(), getMaxHeight());
                }
                childAt2.setLayoutParams(layoutParams2);
            }
            getPopupContentView().setLayoutParams(marginLayoutParams);
            this.E0.setOnLongClickListener(new a());
            this.E0.setOnClickOutsideListener(new b());
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }
}
