package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.c.d;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public abstract class AttachPopupView extends BasePopupView {
    public boolean F0;
    boolean G0;
    protected int C0 = 0;
    protected int D0 = 0;
    protected int H0 = 6;
    float I0 = 0.0f;
    float J0 = 0.0f;
    float K0 = com.lxj.xpopup.e.c.a(getContext());
    float L0 = 0.0f;
    protected PartShadowContainer E0 = (PartShadowContainer) findViewById(R.id.attachPopupContainer);

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView = AttachPopupView.this;
            float f = attachPopupView.G0 ? attachPopupView.o0.j.x : attachPopupView.L0;
            AttachPopupView attachPopupView2 = AttachPopupView.this;
            boolean z = attachPopupView2.G0;
            int i = attachPopupView2.D0;
            if (!z) {
                i = -i;
            }
            attachPopupView.I0 = f + i;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            if (attachPopupView3.o0.v) {
                if (attachPopupView3.G0) {
                    attachPopupView3.I0 -= attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                } else {
                    attachPopupView3.I0 += attachPopupView3.getPopupContentView().getMeasuredWidth() / 2.0f;
                }
            }
            if (AttachPopupView.this.v()) {
                AttachPopupView attachPopupView4 = AttachPopupView.this;
                attachPopupView4.J0 = (attachPopupView4.o0.j.y - attachPopupView4.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.C0;
            } else {
                AttachPopupView attachPopupView5 = AttachPopupView.this;
                attachPopupView5.J0 = attachPopupView5.o0.j.y + attachPopupView5.C0;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.I0);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.J0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        final /* synthetic */ Rect o0;

        c(Rect rect) {
            this.o0 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttachPopupView attachPopupView;
            AttachPopupView attachPopupView2;
            AttachPopupView attachPopupView3 = AttachPopupView.this;
            float f = attachPopupView3.G0 ? this.o0.left : attachPopupView3.L0;
            AttachPopupView attachPopupView4 = AttachPopupView.this;
            boolean z = attachPopupView4.G0;
            int i = attachPopupView4.D0;
            if (!z) {
                i = -i;
            }
            attachPopupView3.I0 = f + i;
            AttachPopupView attachPopupView5 = AttachPopupView.this;
            if (attachPopupView5.o0.v) {
                if (attachPopupView5.G0) {
                    attachPopupView5.I0 += (this.o0.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                } else {
                    attachPopupView5.I0 -= (this.o0.width() - AttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                }
            }
            if (AttachPopupView.this.v()) {
                AttachPopupView.this.J0 = (this.o0.top - attachPopupView2.getPopupContentView().getMeasuredHeight()) - AttachPopupView.this.C0;
            } else {
                AttachPopupView.this.J0 = this.o0.bottom + attachPopupView.C0;
            }
            AttachPopupView.this.getPopupContentView().setTranslationX(AttachPopupView.this.I0);
            AttachPopupView.this.getPopupContentView().setTranslationY(AttachPopupView.this.J0);
        }
    }

    public AttachPopupView(@NonNull Context context) {
        super(context);
        this.E0.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.E0, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public com.lxj.xpopup.c.b getPopupAnimator() {
        if (v()) {
            if (this.G0) {
                return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftBottom);
            }
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightBottom);
        } else if (this.G0) {
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
        } else {
            return new d(getPopupContentView(), PopupAnimation.ScrollAlphaFromRightTop);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable getPopupBackground() {
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        if (this.o0.a() == null && this.o0.j == null) {
            throw new IllegalArgumentException("atView() or touchPoint must not be null for AttachPopupView ！");
        }
        int i = this.o0.t;
        if (i == 0) {
            i = com.lxj.xpopup.e.c.a(getContext(), 4.0f);
        }
        this.C0 = i;
        int i2 = this.o0.s;
        if (i2 == 0) {
            i2 = com.lxj.xpopup.e.c.a(getContext(), 0.0f);
        }
        this.D0 = i2;
        this.E0.setTranslationX(this.o0.s);
        this.E0.setTranslationY(this.o0.t);
        if (!this.o0.e.booleanValue()) {
            if (Build.VERSION.SDK_INT >= 21) {
                if (getPopupBackground() == null) {
                    this.E0.setBackgroundColor(-1);
                } else {
                    this.E0.setBackgroundDrawable(getPopupBackground());
                }
                this.E0.setElevation(com.lxj.xpopup.e.c.a(getContext(), 10.0f));
            } else if (getPopupImplView().getBackground() == null) {
                int i3 = this.D0;
                int i4 = this.H0;
                this.D0 = i3 - i4;
                this.C0 -= i4;
                this.E0.setBackgroundResource(R.drawable._xpopup_shadow);
            } else {
                this.E0.setBackgroundDrawable(getPopupBackground());
            }
        }
        com.lxj.xpopup.e.c.a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new a());
    }

    protected void u() {
        com.lxj.xpopup.core.a aVar = this.o0;
        PointF pointF = aVar.j;
        boolean z = true;
        if (pointF != null) {
            this.L0 = Math.max(pointF.x - getPopupContentView().getMeasuredWidth(), 0.0f);
            if (this.o0.j.y + ((float) getPopupContentView().getMeasuredHeight()) > this.K0) {
                this.F0 = this.o0.j.y > ((float) (com.lxj.xpopup.e.c.a(getContext()) / 2));
            } else {
                this.F0 = false;
            }
            if (this.o0.j.x >= com.lxj.xpopup.e.c.b(getContext()) / 2) {
                z = false;
            }
            this.G0 = z;
            if (v()) {
                if (getPopupContentView().getMeasuredHeight() > this.o0.j.y) {
                    ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
                    layoutParams.height = (int) (this.o0.j.y - com.lxj.xpopup.e.c.b());
                    getPopupContentView().setLayoutParams(layoutParams);
                }
            } else if (getPopupContentView().getMeasuredHeight() + this.o0.j.y > com.lxj.xpopup.e.c.a(getContext())) {
                ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
                layoutParams2.height = (int) (com.lxj.xpopup.e.c.a(getContext()) - this.o0.j.y);
                getPopupContentView().setLayoutParams(layoutParams2);
            }
            getPopupContentView().post(new b());
            return;
        }
        int[] iArr = new int[2];
        aVar.a().getLocationOnScreen(iArr);
        Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + this.o0.a().getMeasuredWidth(), iArr[1] + this.o0.a().getMeasuredHeight());
        this.L0 = Math.max(rect.right - getPopupContentView().getMeasuredWidth(), 0);
        int i = (rect.left + rect.right) / 2;
        if (((float) (rect.bottom + getPopupContentView().getMeasuredHeight())) > this.K0) {
            this.F0 = (rect.top + rect.bottom) / 2 > com.lxj.xpopup.e.c.a(getContext()) / 2;
        } else {
            this.F0 = false;
        }
        if (i >= com.lxj.xpopup.e.c.b(getContext()) / 2) {
            z = false;
        }
        this.G0 = z;
        if (v()) {
            if (getPopupContentView().getMeasuredHeight() > rect.top) {
                ViewGroup.LayoutParams layoutParams3 = getPopupContentView().getLayoutParams();
                layoutParams3.height = rect.top - com.lxj.xpopup.e.c.b();
                getPopupContentView().setLayoutParams(layoutParams3);
            }
        } else if (getPopupContentView().getMeasuredHeight() + rect.bottom > com.lxj.xpopup.e.c.a(getContext())) {
            ViewGroup.LayoutParams layoutParams4 = getPopupContentView().getLayoutParams();
            layoutParams4.height = com.lxj.xpopup.e.c.a(getContext()) - rect.bottom;
            getPopupContentView().setLayoutParams(layoutParams4);
        }
        getPopupContentView().post(new c(rect));
    }

    protected boolean v() {
        return (this.F0 || this.o0.q == PopupPosition.Top) && this.o0.q != PopupPosition.Bottom;
    }
}
