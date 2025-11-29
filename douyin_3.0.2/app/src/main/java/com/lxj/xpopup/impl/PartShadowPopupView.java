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
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.TranslateAnimator;
import com.lxj.xpopup.p252b.OnClickOutsideListener;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public abstract class PartShadowPopupView extends AttachPopupView {
    public PartShadowPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25644a = this.f25667k.f25802t == 0 ? XPopupUtils.m10690a(getContext(), 0.0f) : this.f25667k.f25802t;
        this.f25645b = this.f25667k.f25801s == 0 ? XPopupUtils.m10690a(getContext(), 0.0f) : this.f25667k.f25801s;
        getPopupImplView().setTranslationX(this.f25667k.f25801s);
        getPopupImplView().setTranslationY(this.f25667k.f25802t);
    }

    @Override // com.lxj.xpopup.core.BasePopupView, com.lxj.xpopup.p253c.p254a.OnNavigationBarListener
    /* renamed from: a */
    public void mo10539a(boolean z) {
        super.mo10539a(z);
        if (!z) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getPopupContentView().getLayoutParams();
            layoutParams.height = XPopupUtils.m10676b(getContext());
            getPopupContentView().setLayoutParams(layoutParams);
        }
    }

    @Override // com.lxj.xpopup.core.AttachPopupView
    /* renamed from: b */
    protected void mo10538b() {
        if (this.f25667k.m10578a() != null) {
            this.f25669m.f25570a = getPopupContentView();
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getPopupContentView().getLayoutParams();
            if (rotation == 0) {
                marginLayoutParams.width = getMeasuredWidth();
            } else if (rotation == 1 || rotation == 3) {
                marginLayoutParams.width = getMeasuredWidth() - (XPopupUtils.m10674c(getContext()) ? XPopupUtils.m10678b() : 0);
            }
            if (this.f25667k.f25804v && getPopupImplView() != null) {
                getPopupImplView().setTranslationX((XPopupUtils.m10691a(getContext()) / 2.0f) - (getPopupContentView().getMeasuredWidth() / 2.0f));
            }
            int[] iArr = new int[2];
            this.f25667k.m10578a().getLocationOnScreen(iArr);
            Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f25667k.m10578a().getMeasuredWidth(), iArr[1] + this.f25667k.m10578a().getMeasuredHeight());
            if ((rect.top + (rect.height() / 2) > getMeasuredHeight() / 2 || this.f25667k.f25799q == PopupPosition.Top) && this.f25667k.f25799q != PopupPosition.Bottom) {
                marginLayoutParams.height = rect.top;
                this.f25647d = true;
                marginLayoutParams.topMargin = -this.f25644a;
                View childAt = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.gravity = 80;
                if (getMaxHeight() != 0) {
                    layoutParams.height = Math.min(childAt.getMeasuredHeight(), getMaxHeight());
                }
                childAt.setLayoutParams(layoutParams);
            } else {
                marginLayoutParams.height = getMeasuredHeight() - rect.bottom;
                if (XPopupUtils.m10674c(getContext())) {
                    marginLayoutParams.height -= XPopupUtils.m10678b();
                }
                this.f25647d = false;
                marginLayoutParams.topMargin = rect.bottom + this.f25644a;
                View childAt2 = ((ViewGroup) getPopupContentView()).getChildAt(0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                layoutParams2.gravity = 48;
                if (getMaxHeight() != 0) {
                    layoutParams2.height = Math.min(childAt2.getMeasuredHeight(), getMaxHeight());
                }
                childAt2.setLayoutParams(layoutParams2);
            }
            getPopupContentView().setLayoutParams(marginLayoutParams);
            this.f25646c.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lxj.xpopup.impl.PartShadowPopupView.1
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    if (!PartShadowPopupView.this.f25667k.f25785c.booleanValue()) {
                        return false;
                    }
                    PartShadowPopupView.this.mo10588n();
                    return false;
                }
            });
            this.f25646c.setOnClickOutsideListener(new OnClickOutsideListener() { // from class: com.lxj.xpopup.impl.PartShadowPopupView.2
                @Override // com.lxj.xpopup.p252b.OnClickOutsideListener
                /* renamed from: a */
                public void mo10537a() {
                    if (PartShadowPopupView.this.f25667k.f25785c.booleanValue()) {
                        PartShadowPopupView.this.mo10588n();
                    }
                }
            });
            return;
        }
        throw new IllegalArgumentException("atView must not be null for PartShadowPopupView！");
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f25667k.f25785c.booleanValue()) {
            mo10588n();
        }
        return !this.f25667k.f25785c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        return new TranslateAnimator(getPopupImplView(), this.f25647d ? PopupAnimation.TranslateFromBottom : PopupAnimation.TranslateFromTop);
    }
}
