package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.ScrollScaleAnimator;
import com.lxj.xpopup.p277c.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public abstract class AttachPopupView extends BasePopupView {

    /* renamed from: d */
    public boolean f27831d;

    /* renamed from: e */
    boolean f27832e;

    /* renamed from: a */
    protected int f27828a = 0;

    /* renamed from: b */
    protected int f27829b = 0;

    /* renamed from: f */
    protected int f27833f = 6;

    /* renamed from: g */
    float f27834g = 0.0f;

    /* renamed from: h */
    float f27835h = 0.0f;

    /* renamed from: i */
    float f27836i = XPopupUtils.m13078b(getContext());

    /* renamed from: j */
    float f27837j = 0.0f;

    /* renamed from: c */
    protected PartShadowContainer f27830c = (PartShadowContainer) findViewById(C4885R.C4887id.attachPopupContainer);

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable getPopupBackground() {
        return null;
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.f27830c.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27830c, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        if (this.f27851k.m12990a() == null && this.f27851k.f27976j == null) {
            throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
        }
        this.f27828a = this.f27851k.f27986t == 0 ? XPopupUtils.m13092a(getContext(), 4.0f) : this.f27851k.f27986t;
        this.f27829b = this.f27851k.f27985s == 0 ? XPopupUtils.m13092a(getContext(), 0.0f) : this.f27851k.f27985s;
        this.f27830c.setTranslationX(this.f27851k.f27985s);
        this.f27830c.setTranslationY(this.f27851k.f27986t);
        if (!this.f27851k.f27971e.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 21) {
                if (getPopupBackground() == null) {
                    this.f27830c.setBackgroundColor(-1);
                } else {
                    this.f27830c.setBackgroundDrawable(getPopupBackground());
                }
                this.f27830c.setElevation(XPopupUtils.m13092a(getContext(), 10.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i = this.f27829b;
                int i2 = this.f27833f;
                this.f27829b = i - i2;
                this.f27828a -= i2;
                this.f27830c.setBackgroundResource(C4885R.C4886drawable._xpopup_shadow);
            } else {
                this.f27830c.setBackgroundDrawable(getPopupBackground());
            }
        }
        XPopupUtils.m13086a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                AttachPopupView.this.mo12951b();
            }
        });
    }

    /* renamed from: b */
    protected void mo12951b() {
        boolean z = true;
        if (this.f27851k.f27976j != null) {
            this.f27837j = Math.max(this.f27851k.f27976j.x - getPopupContentView().getMeasuredWidth(), 0.0f);
            if (this.f27851k.f27976j.y + ((float) getPopupContentView().getMeasuredHeight()) > this.f27836i) {
                this.f27831d = this.f27851k.f27976j.y > ((float) (XPopupUtils.m13078b(getContext()) / 2));
            } else {
                this.f27831d = false;
            }
            if (this.f27851k.f27976j.x >= XPopupUtils.m13093a(getContext()) / 2) {
                z = false;
            }
            this.f27832e = z;
            if (m13074c()) {
                if (getPopupContentView().getMeasuredHeight() > this.f27851k.f27976j.y) {
                    ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.f27851k.f27976j.y - XPopupUtils.m13097a());
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (getPopupContentView().getMeasuredHeight() + this.f27851k.f27976j.y > XPopupUtils.m13078b(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = (int) (XPopupUtils.m13078b(getContext()) - this.f27851k.f27976j.y);
                getPopupContentView().setLayoutParams(layoutParams2);
            }
            getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.2
                @Override // java.lang.Runnable
                public void run() {
                    AttachPopupView attachPopupView = AttachPopupView.this;
                    attachPopupView.f27834g = (attachPopupView.f27832e ? AttachPopupView.this.f27851k.f27976j.x : AttachPopupView.this.f27837j) + (AttachPopupView.this.f27832e ? AttachPopupView.this.f27829b : -AttachPopupView.this.f27829b);
                    if (AttachPopupView.this.f27851k.f27988v) {
                        if (AttachPopupView.this.f27832e) {
                            AttachPopupView.this.f27834g -= AttachPopupView.this.getPopupContentView().getMeasuredWidth() / 2.0f;
                        } else {
                            AttachPopupView.this.f27834g += AttachPopupView.this.getPopupContentView().getMeasuredWidth() / 2.0f;
                        }
                    }
                    if (AttachPopupView.this.m13074c()) {
                        AttachPopupView attachPopupView2 = AttachPopupView.this;
                        attachPopupView2.f27835h = (attachPopupView2.f27851k.f27976j.y - AttachPopupView.this.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f27828a;
                    } else {
                        AttachPopupView attachPopupView3 = AttachPopupView.this;
                        attachPopupView3.f27835h = attachPopupView3.f27851k.f27976j.y + AttachPopupView.this.f27828a;
                    }
                    AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f27834g);
                    AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f27835h);
                }
            });
            return;
        }
        int[] iArr = new int[2];
        this.f27851k.m12990a().getLocationOnScreen(iArr);
        final Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f27851k.m12990a().getMeasuredWidth(), iArr[1] + this.f27851k.m12990a().getMeasuredHeight());
        this.f27837j = Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i = (rect.left + rect.right) / 2;
        if (((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.f27836i) {
            this.f27831d = (rect.top + rect.bottom) / 2 > XPopupUtils.m13078b(getContext()) / 2;
        } else {
            this.f27831d = false;
        }
        if (i >= XPopupUtils.m13093a(getContext()) / 2) {
            z = false;
        }
        this.f27832e = z;
        if (m13074c()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                ViewGroup.LayoutParams layoutParams3 = getPopupContentView().getLayoutParams();
                layoutParams3.height = rect.top - XPopupUtils.m13097a();
                getPopupContentView().setLayoutParams(layoutParams3);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > XPopupUtils.m13078b(getContext())) {
            ViewGroup.LayoutParams layoutParams4 = getPopupContentView().getLayoutParams();
            layoutParams4.height = XPopupUtils.m13078b(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams4);
        }
        getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.3
            @Override // java.lang.Runnable
            public void run() {
                AttachPopupView attachPopupView = AttachPopupView.this;
                attachPopupView.f27834g = (attachPopupView.f27832e ? rect.left : AttachPopupView.this.f27837j) + (AttachPopupView.this.f27832e ? AttachPopupView.this.f27829b : -AttachPopupView.this.f27829b);
                if (AttachPopupView.this.f27851k.f27988v) {
                    if (AttachPopupView.this.f27832e) {
                        AttachPopupView.this.f27834g += (rect.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    } else {
                        AttachPopupView.this.f27834g -= (rect.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    }
                }
                if (AttachPopupView.this.m13074c()) {
                    AttachPopupView.this.f27835h = (rect.top - AttachPopupView.this.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f27828a;
                } else {
                    AttachPopupView.this.f27835h = rect.bottom + AttachPopupView.this.f27828a;
                }
                AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f27834g);
                AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f27835h);
            }
        });
    }

    /* renamed from: c */
    protected boolean m13074c() {
        return (this.f27831d || this.f27851k.f27983q == PopupPosition.Top) && this.f27851k.f27983q != PopupPosition.Bottom;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (m13074c()) {
            if (this.f27832e) {
                return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftBottom);
            }
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightBottom);
        } else if (this.f27832e) {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
        } else {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightTop);
        }
    }
}
