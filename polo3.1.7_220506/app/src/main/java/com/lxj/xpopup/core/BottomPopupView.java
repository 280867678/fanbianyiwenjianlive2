package com.lxj.xpopup.core;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.widget.SmartDragLayout;
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class BottomPopupView extends BasePopupView {

    /* renamed from: o */
    public SmartDragLayout f4091o = (SmartDragLayout) findViewById(R$id.bottomPopupContainer);

    /* renamed from: com.lxj.xpopup.core.BottomPopupView$a */
    /* loaded from: classes.dex */
    public class C1744a implements SmartDragLayout.AbstractC1775d {
        public C1744a() {
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC1775d
        /* renamed from: a */
        public void mo18562a() {
            BottomPopupView.super.mo18611e();
        }

        @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC1775d
        public void onClose() {
            BottomPopupView.this.m18630d();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BottomPopupView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1745b implements View.OnClickListener {
        public View$OnClickListenerC1745b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomPopupView.this.mo18613c();
        }
    }

    public BottomPopupView(@NonNull Context context) {
        super(context);
        this.f4091o.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f4091o, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: b */
    public void mo18620b() {
        getPopupImplView().setTranslationX(this.f4068b.f17267r);
        getPopupImplView().setTranslationY(this.f4068b.f17268s);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: c */
    public void mo18613c() {
        if (this.f4068b.f17269t.booleanValue()) {
            PopupStatus popupStatus = this.f4072f;
            PopupStatus popupStatus2 = PopupStatus.Dismissing;
            if (popupStatus != popupStatus2) {
                this.f4072f = popupStatus2;
                this.f4091o.m18569a();
                return;
            }
            return;
        }
        super.mo18613c();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: e */
    public void mo18611e() {
        if (!this.f4068b.f17269t.booleanValue()) {
            super.mo18611e();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: f */
    public void mo18610f() {
        if (this.f4068b.f17269t.booleanValue()) {
            this.f4091o.m18569a();
        } else {
            super.mo18610f();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo18609g() {
        if (this.f4068b.f17269t.booleanValue()) {
            this.f4091o.m18564c();
        } else {
            super.mo18609g();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        if (this.f4068b.f17269t.booleanValue()) {
            return 0;
        }
        return super.getAnimationDuration();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.f4068b.f17259j;
        return i == 0 ? XPopupUtils.m4754c(getContext()) : i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (this.f4068b.f17269t.booleanValue()) {
            return null;
        }
        return super.getPopupAnimator();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_bottom_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public View getTargetSizeView() {
        return getPopupImplView();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4091o.m18565b(this.f4068b.f17269t.booleanValue());
        this.f4091o.m18567a(this.f4068b.f17252c.booleanValue());
        this.f4091o.m18563c(this.f4068b.f17254e.booleanValue());
        XPopupUtils.m4767a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
        this.f4091o.setOnCloseListener(new C1744a());
        this.f4091o.setOnClickListener(new View$OnClickListenerC1745b());
    }
}
