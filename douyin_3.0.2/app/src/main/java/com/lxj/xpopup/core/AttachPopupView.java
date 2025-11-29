package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.ScrollScaleAnimator;
import com.lxj.xpopup.p253c.XPopupUtils;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public abstract class AttachPopupView extends BasePopupView {

    /* renamed from: d */
    public boolean f25647d;

    /* renamed from: e */
    boolean f25648e;

    /* renamed from: a */
    protected int f25644a = 0;

    /* renamed from: b */
    protected int f25645b = 0;

    /* renamed from: f */
    protected int f25649f = 6;

    /* renamed from: g */
    float f25650g = 0.0f;

    /* renamed from: h */
    float f25651h = 0.0f;

    /* renamed from: i */
    float f25652i = XPopupUtils.m10676b(getContext());

    /* renamed from: j */
    float f25653j = 0.0f;

    /* renamed from: c */
    protected PartShadowContainer f25646c = (PartShadowContainer) findViewById(C4496R.C4498id.attachPopupContainer);

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable getPopupBackground() {
        return null;
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.f25646c.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25646c, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        if (this.f25667k.m10578a() == null && this.f25667k.f25792j == null) {
            throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
        }
        this.f25644a = this.f25667k.f25802t == 0 ? XPopupUtils.m10690a(getContext(), 4.0f) : this.f25667k.f25802t;
        this.f25645b = this.f25667k.f25801s == 0 ? XPopupUtils.m10690a(getContext(), 0.0f) : this.f25667k.f25801s;
        this.f25646c.setTranslationX(this.f25667k.f25801s);
        this.f25646c.setTranslationY(this.f25667k.f25802t);
        if (!this.f25667k.f25787e.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 21) {
                if (getPopupBackground() == null) {
                    this.f25646c.setBackgroundColor(-1);
                } else {
                    this.f25646c.setBackgroundDrawable(getPopupBackground());
                }
                this.f25646c.setElevation(XPopupUtils.m10690a(getContext(), 10.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i = this.f25645b;
                int i2 = this.f25649f;
                this.f25645b = i - i2;
                this.f25644a -= i2;
                this.f25646c.setBackgroundResource(C4496R.C4497drawable._xpopup_shadow);
            } else {
                this.f25646c.setBackgroundDrawable(getPopupBackground());
            }
        }
        XPopupUtils.m10684a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                AttachPopupView.this.mo10538b();
            }
        });
    }

    /* renamed from: b */
    protected void mo10538b() {
        boolean z = true;
        if (this.f25667k.f25792j != null) {
            this.f25653j = Math.max(this.f25667k.f25792j.x - getPopupContentView().getMeasuredWidth(), 0.0f);
            if (this.f25667k.f25792j.y + ((float) getPopupContentView().getMeasuredHeight()) > this.f25652i) {
                this.f25647d = this.f25667k.f25792j.y > ((float) (XPopupUtils.m10676b(getContext()) / 2));
            } else {
                this.f25647d = false;
            }
            if (this.f25667k.f25792j.x >= XPopupUtils.m10691a(getContext()) / 2) {
                z = false;
            }
            this.f25648e = z;
            if (m10672c()) {
                if (getPopupContentView().getMeasuredHeight() > this.f25667k.f25792j.y) {
                    ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.f25667k.f25792j.y - XPopupUtils.m10695a());
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (getPopupContentView().getMeasuredHeight() + this.f25667k.f25792j.y > XPopupUtils.m10676b(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = (int) (XPopupUtils.m10676b(getContext()) - this.f25667k.f25792j.y);
                getPopupContentView().setLayoutParams(layoutParams2);
            }
            getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.2
                @Override // java.lang.Runnable
                public void run() {
                    AttachPopupView attachPopupView = AttachPopupView.this;
                    attachPopupView.f25650g = (attachPopupView.f25648e ? AttachPopupView.this.f25667k.f25792j.x : AttachPopupView.this.f25653j) + (AttachPopupView.this.f25648e ? AttachPopupView.this.f25645b : -AttachPopupView.this.f25645b);
                    if (AttachPopupView.this.f25667k.f25804v) {
                        if (AttachPopupView.this.f25648e) {
                            AttachPopupView.this.f25650g -= AttachPopupView.this.getPopupContentView().getMeasuredWidth() / 2.0f;
                        } else {
                            AttachPopupView.this.f25650g += AttachPopupView.this.getPopupContentView().getMeasuredWidth() / 2.0f;
                        }
                    }
                    if (AttachPopupView.this.m10672c()) {
                        AttachPopupView attachPopupView2 = AttachPopupView.this;
                        attachPopupView2.f25651h = (attachPopupView2.f25667k.f25792j.y - AttachPopupView.this.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f25644a;
                    } else {
                        AttachPopupView attachPopupView3 = AttachPopupView.this;
                        attachPopupView3.f25651h = attachPopupView3.f25667k.f25792j.y + AttachPopupView.this.f25644a;
                    }
                    AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f25650g);
                    AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f25651h);
                }
            });
            return;
        }
        int[] iArr = new int[2];
        this.f25667k.m10578a().getLocationOnScreen(iArr);
        final Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f25667k.m10578a().getMeasuredWidth(), iArr[1] + this.f25667k.m10578a().getMeasuredHeight());
        this.f25653j = Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i = (rect.left + rect.right) / 2;
        if (((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.f25652i) {
            this.f25647d = (rect.top + rect.bottom) / 2 > XPopupUtils.m10676b(getContext()) / 2;
        } else {
            this.f25647d = false;
        }
        if (i >= XPopupUtils.m10691a(getContext()) / 2) {
            z = false;
        }
        this.f25648e = z;
        if (m10672c()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                ViewGroup.LayoutParams layoutParams3 = getPopupContentView().getLayoutParams();
                layoutParams3.height = rect.top - XPopupUtils.m10695a();
                getPopupContentView().setLayoutParams(layoutParams3);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > XPopupUtils.m10676b(getContext())) {
            ViewGroup.LayoutParams layoutParams4 = getPopupContentView().getLayoutParams();
            layoutParams4.height = XPopupUtils.m10676b(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams4);
        }
        getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.AttachPopupView.3
            @Override // java.lang.Runnable
            public void run() {
                AttachPopupView attachPopupView = AttachPopupView.this;
                attachPopupView.f25650g = (attachPopupView.f25648e ? rect.left : AttachPopupView.this.f25653j) + (AttachPopupView.this.f25648e ? AttachPopupView.this.f25645b : -AttachPopupView.this.f25645b);
                if (AttachPopupView.this.f25667k.f25804v) {
                    if (AttachPopupView.this.f25648e) {
                        AttachPopupView.this.f25650g += (rect.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    } else {
                        AttachPopupView.this.f25650g -= (rect.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                    }
                }
                if (AttachPopupView.this.m10672c()) {
                    AttachPopupView.this.f25651h = (rect.top - AttachPopupView.this.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f25644a;
                } else {
                    AttachPopupView.this.f25651h = rect.bottom + AttachPopupView.this.f25644a;
                }
                AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f25650g);
                AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f25651h);
            }
        });
    }

    /* renamed from: c */
    protected boolean m10672c() {
        return (this.f25647d || this.f25667k.f25799q == PopupPosition.Top) && this.f25667k.f25799q != PopupPosition.Bottom;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (m10672c()) {
            if (this.f25648e) {
                return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftBottom);
            }
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightBottom);
        } else if (this.f25648e) {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
        } else {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightTop);
        }
    }
}
