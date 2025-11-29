package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.TranslateAnimator;
import com.lxj.xpopup.p276b.OnClickOutsideListener;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public abstract class PartShadowPopupView extends AttachPopupView {
    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27828a = this.f27851k.f27986t == 0 ? XPopupUtils.m13092a(getContext(), 0.0f) : this.f27851k.f27986t;
        this.f27829b = this.f27851k.f27985s == 0 ? XPopupUtils.m13092a(getContext(), 0.0f) : this.f27851k.f27985s;
        getPopupImplView().setTranslationX(this.f27851k.f27985s);
        getPopupImplView().setTranslationY(this.f27851k.f27986t);
    }

    @Override // com.lxj.xpopup.core.BasePopupView, com.lxj.xpopup.p277c.p278a.OnNavigationBarListener
    /* renamed from: a */
    public void mo12952a(boolean z) {
        super.mo12952a(z);
        if (!z) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getPopupContentView().getLayoutParams();
            layoutParams.height = XPopupUtils.m13078b(getContext());
            getPopupContentView().setLayoutParams(layoutParams);
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: b */
    protected void mo12951b() {
        if (this.f27851k.m12990a() != null) {
            this.f27853m.f27754a = getPopupContentView();
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getPopupContentView().getLayoutParams();
            if (rotation == 0) {
                marginLayoutParams.width = getMeasuredWidth();
            } else if (rotation == 1 || rotation == 3) {
                marginLayoutParams.width = getMeasuredWidth() - (XPopupUtils.m13076c(getContext()) ? XPopupUtils.m13080b() : 0);
            }
            if (this.f27851k.f27988v && getPopupImplView() != null) {
                getPopupImplView().setTranslationX((XPopupUtils.m13093a(getContext()) / 2.0f) - (getPopupContentView().getMeasuredWidth() / 2.0f));
            }
            int[] iArr = new int[2];
            this.f27851k.m12990a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f27851k.m12990a().getMeasuredWidth(), iArr[1] + this.f27851k.m12990a().getMeasuredHeight());
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.f27851k.f27983q == PopupPosition.Top) && this.f27851k.f27983q != PopupPosition.Bottom) {
                marginLayoutParams.height = rect.top;
                this.f27831d = true;
                marginLayoutParams.topMargin = -this.f27828a;
                View childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams);
            } else {
                marginLayoutParams.height = getMeasuredHeight() - rect.bottom;
                if (XPopupUtils.m13076c(getContext())) {
                    marginLayoutParams.height -= XPopupUtils.m13080b();
                }
                this.f27831d = false;
                marginLayoutParams.topMargin = rect.bottom + this.f27828a;
                View childAt2 = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                layoutParams2.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams2.height = Math.min(childAt2.getMeasuredHeight(), getMaxHeight());
                }
                childAt2.setLayoutParams(layoutParams2);
            }
            getPopupContentView().setLayoutParams(marginLayoutParams);
            this.f27830c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lxj.xpopup.impl.PartShadowPopupView.1
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (!PartShadowPopupView.this.f27851k.f27969c.booleanValue()) {
                        return false;
                    }
                    PartShadowPopupView.this.mo6285n();
                    return false;
                }
            });
            this.f27830c.setOnClickOutsideListener(new OnClickOutsideListener() { // from class: com.lxj.xpopup.impl.PartShadowPopupView.2
                @Override // com.lxj.xpopup.p276b.OnClickOutsideListener
                /* renamed from: a */
                public void mo12950a() {
                    if (PartShadowPopupView.this.f27851k.f27969c.booleanValue()) {
                        PartShadowPopupView.this.mo6285n();
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f27851k.f27969c.booleanValue()) {
            mo6285n();
        }
        return !this.f27851k.f27969c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupImplView(), this.f27831d ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }
}
