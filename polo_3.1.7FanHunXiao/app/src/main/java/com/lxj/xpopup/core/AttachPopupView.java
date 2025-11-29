package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.lxj.xpopup.R$drawable;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PartShadowContainer;
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p277b.ScrollScaleAnimator;
import p067e.p273q.p276c.p278c.PopupInfo;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public abstract class AttachPopupView extends BasePopupView {

    /* renamed from: o */
    public int f4053o;

    /* renamed from: p */
    public int f4054p;

    /* renamed from: q */
    public PartShadowContainer f4055q;

    /* renamed from: r */
    public boolean f4056r;

    /* renamed from: s */
    public boolean f4057s;

    /* renamed from: t */
    public int f4058t;

    /* renamed from: u */
    public float f4059u;

    /* renamed from: v */
    public float f4060v;

    /* renamed from: w */
    public float f4061w;

    /* renamed from: x */
    public float f4062x;

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$a */
    /* loaded from: classes.dex */
    public class RunnableC1732a implements Runnable {
        public RunnableC1732a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.mo18591q();
        }
    }

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$b */
    /* loaded from: classes.dex */
    public class RunnableC1733b implements Runnable {
        public RunnableC1733b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView = AttachPopupView.this;
            float f = attachPopupView.f4057s ? attachPopupView.f4068b.f17258i.x : attachPopupView.f4062x;
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            boolean z = attachPopupView2.f4057s;
            int i = attachPopupView2.f4054p;
            if (!z) {
                i = -i;
            }
            attachPopupView.f4059u = f + i;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            if (attachPopupView3.f4068b.f17270u) {
                if (attachPopupView3.f4057s) {
                    attachPopupView3.f4059u -= attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                } else {
                    attachPopupView3.f4059u += attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                }
            }
            if (AttachPopupView.this.m18631r()) {
                AttachPopupView attachPopupView4 = AttachPopupView.this;
                attachPopupView4.f4060v = (attachPopupView4.f4068b.f17258i.y - attachPopupView4.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f4053o;
            } else {
                AttachPopupView attachPopupView5 = AttachPopupView.this;
                attachPopupView5.f4060v = attachPopupView5.f4068b.f17258i.y + attachPopupView5.f4053o;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f4059u);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f4060v);
        }
    }

    /* renamed from: com.lxj.xpopup.core.AttachPopupView$c */
    /* loaded from: classes.dex */
    public class RunnableC1734c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Rect f4065b;

        public RunnableC1734c(Rect rect) {
            this.f4065b = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView;
            AttachPopupView attachPopupView2;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            float f = attachPopupView3.f4057s ? this.f4065b.left : attachPopupView3.f4062x;
            AttachPopupView attachPopupView4 = AttachPopupView.this;
            boolean z = attachPopupView4.f4057s;
            int i = attachPopupView4.f4054p;
            if (!z) {
                i = -i;
            }
            attachPopupView3.f4059u = f + i;
            AttachPopupView attachPopupView5 = AttachPopupView.this;
            if (attachPopupView5.f4068b.f17270u) {
                if (attachPopupView5.f4057s) {
                    attachPopupView5.f4059u += (this.f4065b.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                } else {
                    attachPopupView5.f4059u -= (this.f4065b.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                }
            }
            if (AttachPopupView.this.m18631r()) {
                AttachPopupView.this.f4060v = (this.f4065b.top - attachPopupView2.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.f4053o;
            } else {
                AttachPopupView.this.f4060v = this.f4065b.bottom + attachPopupView.f4053o;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.f4059u);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.f4060v);
        }
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.f4053o = 0;
        this.f4054p = 0;
        this.f4058t = 6;
        this.f4059u = 0.0f;
        this.f4060v = 0.0f;
        this.f4061w = XPopupUtils.m4759b(getContext());
        this.f4062x = 0.0f;
        this.f4055q = (PartShadowContainer) findViewById(R$id.attachPopupContainer);
        this.f4055q.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f4055q, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (m18631r()) {
            if (this.f4057s) {
                return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftBottom);
            }
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightBottom);
        } else if (this.f4057s) {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
        } else {
            return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightTop);
        }
    }

    public Drawable getPopupBackground() {
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        if (this.f4068b.m4877a() == null && this.f4068b.f17258i == null) {
            throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
        }
        int i = this.f4068b.f17268s;
        if (i == 0) {
            i = XPopupUtils.m4772a(getContext(), 4.0f);
        }
        this.f4053o = i;
        int i2 = this.f4068b.f17267r;
        if (i2 == 0) {
            i2 = XPopupUtils.m4772a(getContext(), 0.0f);
        }
        this.f4054p = i2;
        if (!this.f4068b.f17254e.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 21) {
                if (getPopupBackground() == null) {
                    this.f4055q.setBackgroundColor(-1);
                } else {
                    this.f4055q.setBackgroundDrawable(getPopupBackground());
                }
                this.f4055q.setElevation(XPopupUtils.m4772a(getContext(), 10.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i3 = this.f4054p;
                int i4 = this.f4058t;
                this.f4054p = i3 - i4;
                this.f4053o -= i4;
                this.f4055q.setBackgroundResource(R$drawable._xpopup_shadow);
            } else {
                this.f4055q.setBackgroundDrawable(getPopupBackground());
            }
        }
        XPopupUtils.m4766a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new RunnableC1732a());
    }

    /* renamed from: q */
    public void mo18591q() {
        PopupInfo aVar = this.f4068b;
        PointF pointF = aVar.f17258i;
        boolean z = true;
        if (pointF != null) {
            this.f4062x = Math.max(pointF.x - getPopupContentView().getMeasuredWidth(), 0.0f);
            if (this.f4068b.f17258i.y + ((float) getPopupContentView().getMeasuredHeight()) > this.f4061w) {
                this.f4056r = this.f4068b.f17258i.y > ((float) (XPopupUtils.m4759b(getContext()) / 2));
            } else {
                this.f4056r = false;
            }
            if (this.f4068b.f17258i.x >= XPopupUtils.m4754c(getContext()) / 2) {
                z = false;
            }
            this.f4057s = z;
            if (m18631r()) {
                if (getPopupContentView().getMeasuredHeight() > this.f4068b.f17258i.y) {
                    ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.f4068b.f17258i.y - XPopupUtils.m4755c());
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (getPopupContentView().getMeasuredHeight() + this.f4068b.f17258i.y > XPopupUtils.m4759b(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = (int) (XPopupUtils.m4759b(getContext()) - this.f4068b.f17258i.y);
                getPopupContentView().setLayoutParams(layoutParams2);
            }
            getPopupContentView().post(new RunnableC1733b());
            return;
        }
        int[] iArr = new int[2];
        aVar.m4877a().getLocationOnScreen(iArr);
        Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.f4068b.m4877a().getMeasuredWidth(), iArr[1] + this.f4068b.m4877a().getMeasuredHeight());
        this.f4062x = Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i = (rect.left + rect.right) / 2;
        if (((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.f4061w) {
            this.f4056r = (rect.top + rect.bottom) / 2 > XPopupUtils.m4759b(getContext()) / 2;
        } else {
            this.f4056r = false;
        }
        if (i >= XPopupUtils.m4754c(getContext()) / 2) {
            z = false;
        }
        this.f4057s = z;
        if (m18631r()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                ViewGroup.LayoutParams layoutParams3 = getPopupContentView().getLayoutParams();
                layoutParams3.height = rect.top - XPopupUtils.m4755c();
                getPopupContentView().setLayoutParams(layoutParams3);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > XPopupUtils.m4759b(getContext())) {
            ViewGroup.LayoutParams layoutParams4 = getPopupContentView().getLayoutParams();
            layoutParams4.height = XPopupUtils.m4759b(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams4);
        }
        getPopupContentView().post(new RunnableC1734c(rect));
    }

    /* renamed from: r */
    public boolean m18631r() {
        return (this.f4056r || this.f4068b.f17265p == PopupPosition.Top) && this.f4068b.f17265p != PopupPosition.Bottom;
    }

    public AttachPopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4053o = 0;
        this.f4054p = 0;
        this.f4058t = 6;
        this.f4059u = 0.0f;
        this.f4060v = 0.0f;
        this.f4061w = XPopupUtils.m4759b(getContext());
        this.f4062x = 0.0f;
    }

    public AttachPopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4053o = 0;
        this.f4054p = 0;
        this.f4058t = 6;
        this.f4059u = 0.0f;
        this.f4060v = 0.0f;
        this.f4061w = XPopupUtils.m4759b(getContext());
        this.f4062x = 0.0f;
    }
}
