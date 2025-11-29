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
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p277b.TranslateAnimator;
import p067e.p273q.p276c.p279d.OnClickOutsideListener;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public abstract class PartShadowPopupView extends AttachPopupView {

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$a */
    /* loaded from: classes.dex */
    public class View$OnLongClickListenerC1764a implements View.OnLongClickListener {
        public View$OnLongClickListenerC1764a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!PartShadowPopupView.this.f4068b.f17252c.booleanValue()) {
                return false;
            }
            PartShadowPopupView.this.mo18613c();
            return false;
        }
    }

    /* renamed from: com.lxj.xpopup.impl.PartShadowPopupView$b */
    /* loaded from: classes.dex */
    public class C1765b implements OnClickOutsideListener {
        public C1765b() {
        }

        @Override // p067e.p273q.p276c.p279d.OnClickOutsideListener
        /* renamed from: a */
        public void mo4876a() {
            if (PartShadowPopupView.this.f4068b.f17252c.booleanValue()) {
                PartShadowPopupView.this.mo18613c();
            }
        }
    }

    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupImplView(), this.f4056r ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        int i = this.f4068b.f17268s;
        if (i == 0) {
            i = XPopupUtils.m4772a(getContext(), 0.0f);
        }
        this.f4053o = i;
        int i2 = this.f4068b.f17267r;
        if (i2 == 0) {
            i2 = XPopupUtils.m4772a(getContext(), 0.0f);
        }
        this.f4054p = i2;
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4068b.f17252c.booleanValue()) {
            mo18613c();
        }
        return !this.f4068b.f17252c.booleanValue();
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: q */
    public void mo18591q() {
        if (this.f4068b.m4877a() != null) {
            this.f4070d.f17220a = getPopupContentView();
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (rotation == 0) {
                layoutParams.width = getMeasuredWidth();
            } else if (rotation == 1 || rotation == 3) {
                layoutParams.width = getMeasuredWidth() - (XPopupUtils.m4753d(getContext()) ? XPopupUtils.m4760b() : 0);
            }
            int[] iArr = new int[2];
            this.f4068b.m4877a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f4068b.m4877a().getMeasuredWidth(), iArr[1] + this.f4068b.m4877a().getMeasuredHeight());
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.f4068b.f17265p == PopupPosition.Top) && this.f4068b.f17265p != PopupPosition.Bottom) {
                layoutParams.height = rect.top;
                this.f4056r = true;
                getPopupContentView().setTranslationY(-this.f4053o);
                View childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams2.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams2.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams2);
            } else {
                layoutParams.height = getMeasuredHeight() - rect.bottom;
                if (XPopupUtils.m4753d(getContext())) {
                    layoutParams.height -= XPopupUtils.m4760b();
                }
                this.f4056r = false;
                getPopupContentView().setTranslationY(rect.bottom + this.f4053o);
                View childAt2 = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                layoutParams3.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams3.height = Math.min(childAt2.getMeasuredHeight(), getMaxHeight());
                }
                childAt2.setLayoutParams(layoutParams3);
            }
            getPopupContentView().setLayoutParams(layoutParams);
            this.f4055q.setOnLongClickListener(new View$OnLongClickListenerC1764a());
            this.f4055q.setOnClickOutsideListener(new C1765b());
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }
}
